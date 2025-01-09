/**
 * 
 */
 document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("backToButtonsFromViewFeedback").addEventListener("click", function () {
        window.location.href = 'instituteDashboard.html';
    });

    document.getElementById("viewFeedbackButton").addEventListener("click", function () {
        fetchFeedback();
    });

    function fetchFeedback() {
        const instituteName = document.getElementById('instituteName').value.trim();
        if (!instituteName) {
            showNotification("Please enter an institute name.", false);
            return;
        }

        fetch(`/institute/viewFeedback/${encodeURIComponent(instituteName)}`)
            .then(response => response.json())
            .then(data => {
                const feedbackContainer = document.getElementById('feedbackContainer');
                feedbackContainer.innerHTML = ''; // Clear previous data

                if (data.length) {
                    data.forEach(feedback => {
                        const feedbackDiv = document.createElement('div');
                        feedbackDiv.className = 'feedback';
                        feedbackDiv.innerHTML = `
                            <p><strong>Date:</strong> ${feedback.feedbackDate}</p>
                            <p><strong>Student Name:</strong> ${feedback.studentName}</p>
                            <p><strong>Message:</strong> ${feedback.feedbackMessage}</p>
                            <hr>
                        `;
                        feedbackContainer.appendChild(feedbackDiv);
                    });
                } else {
                    feedbackContainer.innerHTML = '<p>No feedback found.</p>';
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showNotification('Failed to fetch feedback.', false);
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
 