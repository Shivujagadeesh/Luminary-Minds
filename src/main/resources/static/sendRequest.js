document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'studentDashboard.html';
    }

    document.getElementById("backToButtonsFromSendRequest").addEventListener("click", showButtons);

    document.getElementById("sendRequestForm").addEventListener("submit", function (e) {
        e.preventDefault();

        const requestData = {
            studentName: document.getElementById("studentName").value,
            instituteName: document.getElementById("instituteName").value,
            requestMessage: document.getElementById("requestMessage").value
        };

        console.log("Sending request data:", requestData); // Debug log

        fetch("/student/sendRequest", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(requestData)
        })
            .then(response => {
                console.log("Response status:", response.status); // Debug log

                // Check if the response is JSON
                const contentType = response.headers.get("content-type");
                if (contentType && contentType.indexOf("application/json") !== -1) {
                    return response.json().then(data => {
                        console.log("Request Data (response):", data); // Debug log
                        showNotification('Request sent successfully!', true);
                    });
                } else {
                    return response.text().then(message => {
                        console.log("Response Text:", message); // Debug log
                        showNotification(message, response.ok);
                    });
                }
            })
            .catch(error => {
                console.error("Error (fetch):", error); // Debug log
                showNotification('Error sending request: ' + error.message, false);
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

            console.log("Setting timeout to hide notification."); // Debug log
            setTimeout(() => {
                notification.style.display = 'none';
                console.log("Notification hidden."); // Debug log
            }, 3000); // Adjust duration if needed
        } else {
            console.error("Notification element not found.");
        }
    }
});
