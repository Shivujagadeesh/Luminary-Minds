/**
 * 
 */
 document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("backToDashboard").addEventListener("click", function () {
        window.location.href = 'adminDashboard.html';
    });

    document.getElementById("deleteInstituteForm").addEventListener("submit", function (e) {
        e.preventDefault();
        const instituteName = document.getElementById('instituteName').value.trim();

        if (!instituteName) {
            showNotification("Please enter an institute name.", false);
            return;
        }

        fetch('/admin/deleteInstitute', {
            method: 'DELETE',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ instituteName })
        })
        .then(response => {
            if (response.ok) {
                showNotification('Institute deleted successfully!', true);
                document.getElementById('deleteInstituteForm').reset();
            } else {
                throw new Error('Institute data not found!');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            showNotification('Failed to delete institute.', false);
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
            }, 3000);
        }
    }
});
 