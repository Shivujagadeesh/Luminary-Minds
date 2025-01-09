document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'studentDashboard.html';
    }

    document.getElementById("backToButtonsFromViewResponses").addEventListener("click", showButtons);

    document.getElementById("showViewResponsesButton").addEventListener('click', function () {
        const studentName = document.getElementById('studentName').value.trim();
        console.log("Student Name:", studentName); // Debug: Log student name

        if (!studentName) {
            console.error("Student name is required.");
            showNotification("Please enter a student name.", false);
            return;
        }

        fetch(`/student/viewResponses/${encodeURIComponent(studentName)}`)
            .then(response => {
                console.log("Response Status:", response.status); // Debug: Log response status
                if (!response.ok) {
                    console.error('Network response was not ok:', response.status);
                    showNotification('Failed to fetch responses.', false);
                    throw new Error('Network response was not ok');
                }
                return response.json();
            })
            .then(data => {
                const responsesList = document.getElementById('responsesList');
                const responsesTable = document.getElementById('responsesTable');
                const tbody = responsesTable.querySelector('tbody');
                tbody.innerHTML = '';
                console.log("Response Data:", data); // Debug: Log response data

                if (data && data.length > 0) {
                    data.forEach(response => {
                        const row = document.createElement('tr');
                        row.innerHTML = `
                            <td>${response.studentName}</td>
                            <td>${response.instituteName}</td>
                            <td>${response.responseMessage}</td>
                        `;
                        tbody.appendChild(row);
                    });
                    responsesTable.style.display = 'table';
                    showNotification('Responses fetched successfully!', true);
                } else {
                    responsesTable.style.display = 'none';
                    showNotification('No responses found.', false);
                }
            })
            .catch(error => {
                console.error('Failed to fetch responses:', error);
                showNotification('Failed to fetch responses.', false);
            });
    });

    function showNotification(message, isSuccess) {
        const notification = document.getElementById('notification');
        console.log("Notification element found:", notification !== null); // Debug log
        console.log("Showing notification:", message); // Debug log

        if (notification) {
            notification.textContent = message;
            notification.className = 'notification'; // Reset class
            notification.classList.add(isSuccess ? 'success' : 'error');
            notification.style.display = 'block';

            setTimeout(() => {
                notification.style.display = 'none';
                console.log("Notification hidden."); // Debug log
            }, 3000); // Adjust duration if needed
        } else {
            console.error("Notification element not found.");
        }
    }
});
