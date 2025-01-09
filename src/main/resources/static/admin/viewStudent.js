/**
 * 
 */
 document.addEventListener("DOMContentLoaded", function () {
    window.onload = function() {
        fetch('/admin/viewStudents')
            .then(response => response.json())
            .then(data => {
                const studentsContainer = document.getElementById('studentsContainer');
                studentsContainer.innerHTML = ''; // Clear previous data

                if (data.length) {
                    const table = document.createElement('table');
                    table.className = 'students-table';
                    table.innerHTML = `
                        <thead>
                            <tr>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Qualification</th>
                                <th>Email</th>
                                <th>Contact Number</th>
                                <th>Address</th>
                            </tr>
                        </thead>
                        <tbody>
                            ${data.map(student => `
                                <tr>
                                    <td>${student.studentId}</td>
                                    <td>${student.name}</td>
                                    <td>${student.qualification}</td>
                                    <td>${student.emailId}</td>
                                    <td>${student.contactNumber}</td>
                                    <td>${student.address}</td>
                                </tr>
                            `).join('')}
                        </tbody>
                    `;
                    studentsContainer.appendChild(table);
                    showNotification('Students data fetched successfully!', true);
                } else {
                    studentsContainer.innerHTML = '<p>No students found.</p>';
                    showNotification('No students found.', false);
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showNotification('Failed to fetch students.', false);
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
 