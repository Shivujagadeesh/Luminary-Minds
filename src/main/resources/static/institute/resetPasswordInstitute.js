document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("backToDashboard").addEventListener("click", function () {
        window.location.href = 'instituteDashboard.html';
    });

    document.getElementById("resetPasswordButton").addEventListener('click', function () {
        const instituteName = document.getElementById('instituteName').value.trim();
        const newPassword = document.getElementById('newPassword').value.trim();

        if (!instituteName || !newPassword) {
            showNotification("Please fill in all fields.", false);
            return;
        }

        const resetData = {
            instituteName: instituteName,
            newPassword: newPassword
        };

        fetch('/institute/resetPassword', {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(resetData)
        })
        .then(response => {
            if (response.ok) {
                showNotification('Password reset successful!', true);
                setTimeout(() => {
                    window.location.href = 'instituteDashboard.html';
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
        console.log("Notification element found:", notification !== null);
        console.log("Showing notification:", message);

        if (notification) {
            notification.textContent = message;
            notification.className = 'notification';
            notification.classList.add(isSuccess ? 'success' : 'error');
            notification.style.display = 'block';

            setTimeout(() => {
                notification.style.display = 'none';
                console.log("Notification hidden.");
            }, 3000); // Adjust duration if needed
        } else {
            console.error("Notification element not found.");
        }
    }
});
