document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'studentDashboard.html';
    }

    document.getElementById("backToButtonsFromUpdateProfile").addEventListener("click", showButtons);

    document.getElementById("updateProfileForm").addEventListener("submit", function (e) {
        e.preventDefault();

        const updatedData = {
            studentId: document.getElementById("studentId").value, // Student ID provided by the user
            name: document.getElementById("updateName").value,
            qualification: document.getElementById("updateQualification").value,
            contactNumber: document.getElementById("updateContactNumber").value,
            address: document.getElementById("updateAddress").value,
            emailId: document.getElementById("updateEmailId").value
        };

        fetch("/student/updateProfile", {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(updatedData)
        })
            .then(response => {
                if (response.ok) {
                    showNotification('Profile updated successfully!', true);
                    return response.json();
                } else {
                    throw new Error("Failed to update profile.");
                }
            })
            .then(data => {
                console.log("Updated data:", data);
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
