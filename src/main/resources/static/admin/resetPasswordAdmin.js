/**
 * 
 */
 document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("backToDashboard").addEventListener("click", function () {
        window.location.href = 'adminDashboard.html';
    });

    document.getElementById("resetPasswordButton").addEventListener('click', function () {
        const adminId = document.getElementById('adminId').value.trim();
        const newPassword = document.getElementById('newPassword').value.trim();

        if (!adminId || !newPassword) {
            showNotification("Please fill in all fields.", false);
            return;
        }

        const resetData = {
            adminId: adminId,
            newPassword: newPassword
        };

        fetch('/admin/resetPassword', {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(resetData)
        })
        .then(response => {
            if (response.ok) {
                showNotification('Password reset successful!', true);
                setTimeout(() => {
                    window.location.href = 'adminDashboard.html';
                }, 3000); // Redirect to the dashboard after 3 seconds
            } else {
                throw new Error("Failed to reset password");
            }
        })
        .catch(error => {
            console.error('Failed to reset password:', error);
            showNotification('Failed to reset password.', false);
        });
    });

    function showNotification(message, isSuccess) {
        const notification = document.getElementById('notification');
        if (notification) {
            notification.textContent = message;
            notification.className = 'notification';
            notification.classList.add(isSuccess ? 'success' : 'error');
            notification.style.display = 'block';

            setTimeout(() => {
                notification.style.display = 'none';
            }, 3000); // Adjust duration if needed
        } else {
            console.error("Notification element not found.");
        }
    }
});
 