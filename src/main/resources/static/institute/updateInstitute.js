document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'instituteDashboard.html';
    }

    document.getElementById("backToButtonsFromUpdateInstituteProfile").addEventListener("click", showButtons);

    document.getElementById("updateInstituteProfileForm").addEventListener("submit", function (e) {
        e.preventDefault();

        const updatedInstituteData = {
            instituteName: document.getElementById("instituteName").value,
            affiliationDate: document.getElementById("affiliationDate").value,
            address: document.getElementById("address").value,
            numberOfSeats: document.getElementById("numberOfSeats").value,
            numberOfCourses: document.getElementById("numberOfCourses").value
        };

        fetch("/institute/updateProfile", {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(updatedInstituteData)
        })
        .then(response => {
            if (response.ok) {
                showNotification('Profile updated successfully!', true);
                document.getElementById('updateInstituteProfileForm').reset(); // Reset form fields
            } else {
                throw new Error("Failed to update profile.");
            }
        })
        .catch(error => {
            console.error("Error:", error);
            showNotification('Error updating profile.', false);
        });
    });

    function showNotification(message, isSuccess) {
        const notification = document.getElementById('notification');
        notification.textContent = message;
        notification.className = 'notification';
        notification.classList.add(isSuccess ? 'success' : 'error');
        notification.style.display = 'block';

        setTimeout(() => {
            notification.style.display = 'none';
        }, 3000);
    }
});
