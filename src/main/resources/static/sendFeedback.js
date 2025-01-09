document.addEventListener("DOMContentLoaded", function () {
    function showButtons() {
        window.location.href = 'studentDashboard.html';
    }

    document.getElementById("backToButtonsFromSendFeedback").addEventListener("click", showButtons);

    document.getElementById("sendFeedbackButton").addEventListener('click', function () {
        const studentName = document.getElementById('studentName').value.trim();
        const instituteName = document.getElementById('instituteName').value.trim();
        const feedbackMessage = document.getElementById('feedbackMessage').value.trim();

        if (!studentName || !instituteName || !feedbackMessage) {
            showNotification("Please fill in all fields.", false);
            return;
        }

        const feedbackData = {
            studentName: studentName,
            instituteName: instituteName,
            feedbackMessage: feedbackMessage
        };

        fetch('/student/sendFeedback', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(feedbackData)
        })
        .then(response => {
            if (response.ok) {
                showNotification('Feedback sent successfully!', true);
                return response.text();
            } else {
                throw new Error("Failed to send feedback");
            }
        })
        .then(data => {
            document.getElementById('studentName').value = '';
            document.getElementById('instituteName').value = '';
            document.getElementById('feedbackMessage').value = '';
        })
        .catch(error => {
            console.error('Failed to send feedback:', error);
            showNotification('Failed to send feedback.', false);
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
