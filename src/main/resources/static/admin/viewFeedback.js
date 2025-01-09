/**
 * 
 */
 document.addEventListener("DOMContentLoaded", function () {
    window.onload = function() {
        fetch('/admin/viewFeedback')
            .then(response => response.json())
            .then(data => {
                const feedbackContainer = document.getElementById('feedbackContainer');
                feedbackContainer.innerHTML = ''; // Clear previous data

                if (data.length) {
                    const table = document.createElement('table');
                    table.className = 'feedback-table';
                    table.innerHTML = `
                        <thead>
                            <tr>
                                <th>Student Name</th>
                                <th>Institute Name</th>
                                <th>Feedback Message</th>
                                <th>Feedback Date</th>
                            </tr>
                        </thead>
                        <tbody>
                            ${data.map(feedback => `
                                <tr>
                                    <td>${feedback.studentName}</td>
                                    <td>${feedback.instituteName}</td>
                                    <td>${feedback.feedbackMessage}</td>
                                    <td>${new Date(feedback.feedbackDate).toLocaleDateString()}</td>
                                </tr>
                            `).join('')}
                        </tbody>
                    `;
                    feedbackContainer.appendChild(table);
                    showNotification('Feedback data fetched successfully!', true);
                } else {
                    feedbackContainer.innerHTML = '<p>No feedback found.</p>';
                    showNotification('No feedback found.', false);
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showNotification('Failed to fetch feedback.', false);
            });
    };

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
 