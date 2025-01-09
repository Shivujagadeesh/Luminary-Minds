document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("backToButtonsFromViewRequests").addEventListener("click", function () {
        window.location.href = 'instituteDashboard.html';
    });

    document.getElementById("viewRequestsButton").addEventListener("click", function () {
        fetchRequests();
    });

    function fetchRequests() {
        const instituteName = document.getElementById('instituteName').value.trim();
        if (!instituteName) {
            showNotification("Please enter an institute name.", false);
            return;
        }

        fetch(`/institute/viewRequests/${encodeURIComponent(instituteName)}`)
            .then(response => response.json())
            .then(data => {
                const requestsContainer = document.getElementById('requestsContainer');
                requestsContainer.innerHTML = ''; // Clear previous data

                if (data.length) {
                    data.forEach(request => {
                        const requestDiv = document.createElement('div');
                        requestDiv.className = 'request';
                        requestDiv.innerHTML = `
                            <p><strong>Student Name:</strong> ${request[1]}</p>
                            <p><strong>Request Message:</strong> ${request[2]}</p>
                            <input type="text" placeholder="Response Message" id="response-${request[0]}">
                            <button class="button respond-button" onclick="respondRequest(${request[0]})">Respond</button>
                            <hr>
                        `;
                        requestsContainer.appendChild(requestDiv);
                    });
                } else {
                    requestsContainer.innerHTML = '<p>No requests found.</p>';
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showNotification('Failed to fetch requests.', false);
            });
    }

    window.respondRequest = function (requestId) {
        const responseMessage = document.getElementById(`response-${requestId}`).value.trim();
        if (!responseMessage) {
            showNotification("Please enter a response message.", false);
            return;
        }

        fetch(`/institute/respondRequest`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ requestId, responseMessage })
        })
        .then(response => {
            if (response.ok) {
                showNotification('Response submitted successfully', true);
                fetchRequests(); // Refresh the requests
            } else {
                showNotification('Failed to submit response', false);
            }
        })
        .catch(error => {
            console.error('Error:', error);
            showNotification('Failed to submit response.', false);
        });
    }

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
        }
    }
});
