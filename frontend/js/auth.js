const API_URL = 'http://localhost:8080/api/auth';

document.getElementById('loginForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch(`${API_URL}/login`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            const data = await response.json();
            localStorage.setItem('token', data.token);
            localStorage.setItem('username', data.username);
            localStorage.setItem('role', data.role);
            if (data.role === 'EXAMINER') {
                window.location.href = 'teacher_dashboard.html';
            } else {
                window.location.href = 'dashboard.html';
            }
        } else {
            document.getElementById('error').innerText = 'Invalid credentials';
            document.getElementById('error').style.display = 'block';
        }
    } catch (error) {
        console.error('Error:', error);
        document.getElementById('error').innerText = 'Login failed';
        document.getElementById('error').style.display = 'block';
    }
});

// Register Form Handler
document.getElementById('registerForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const fullName = document.getElementById('fullName').value;
    const role = document.getElementById('role').value;

    try {
        const response = await fetch(`${API_URL}/register`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, password, fullName, role })
        });

        if (response.ok) {
            alert('Registration successful! Please login.');
            window.location.href = 'index.html';
        } else {
            const data = await response.json();
            document.getElementById('error').innerText = data.message || 'Registration failed';
            document.getElementById('error').style.display = 'block';
        }
    } catch (error) {
        console.error('Error:', error);
        document.getElementById('error').innerText = 'Registration failed';
        document.getElementById('error').style.display = 'block';
    }
});

// Utility to get headers
function getAuthHeaders() {
    const token = localStorage.getItem('token');
    return {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
    };
}

// Redirect if not logged in
if (!localStorage.getItem('token') &&
    !window.location.pathname.endsWith('index.html') &&
    !window.location.pathname.endsWith('register.html')) {
    window.location.href = 'index.html';
}
