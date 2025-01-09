document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'instituteDashboard.html';
    }

    document.getElementById("backToButtonsFromInsertFaculty").addEventListener("click", showButtons);

    document.getElementById("facultyForm").addEventListener("submit", function (e) {
        e.preventDefault();

        const facultyData = {
            instituteName: document.getElementById("instituteName").value,
            facultyName: document.getElementById("facultyName").value,
            facultyQualification: document.getElementById("facultyQualification").value,
            facultyContact: document.getElementById("facultyContact").value
        };

        fetch("/institute/insertFacultyData", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(facultyData)
        })
        .then(response => {
            if (response.ok) {
                showNotification('Faculty data inserted successfully!', true);
                document.getElementById('facultyForm').reset();
            } else {
                throw new Error("Failed to insert faculty data.");
            }
        })
        .catch(error => {
            console.error("Error:", error);
            showNotification('Error inserting faculty data.', false);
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
