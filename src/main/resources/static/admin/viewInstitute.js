document.addEventListener("DOMContentLoaded", function () {
    window.onload = function() {
        fetch('/admin/viewInstitutes')
            .then(response => response.json())
            .then(data => {
                const institutesContainer = document.getElementById('institutesContainer');
                institutesContainer.innerHTML = ''; // Clear previous data

                if (data.length) {
                    data.forEach(institute => {
                        const instituteDiv = document.createElement('div');
                        instituteDiv.className = 'institute';
                        instituteDiv.innerHTML = `
                            <p><strong>Institute Name:</strong> ${institute.instituteName}</p>
                            <p><strong>Affiliation Date:</strong> ${new Date(institute.affiliationDate).toLocaleDateString()}</p>
                            <p><strong>Address:</strong> ${institute.address}</p>
                            <p><strong>Number of Seats:</strong> ${institute.numberOfSeats}</p>
                            <p><strong>Number of Courses:</strong> ${institute.numberOfCourses}</p>
                            <hr>
                        `;
                        institutesContainer.appendChild(instituteDiv);
                    });
                    showNotification('Institutes data fetched successfully!', true);
                } else {
                    institutesContainer.innerHTML = '<p>No institutes found.</p>';
                    showNotification('No institutes found.', false);
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showNotification('Failed to fetch institutes.', false);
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
