const registerForm = document.getElementById("registerForm");

registerForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const password = document.getElementById("password").value;

    const message = document.getElementById("message");

    const userData = {
        name: name,
        email: email,
        phone: phone,
        password: password
    };

    try {

        const response = await fetch("/api/auth/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(userData)
        });

        const data = await response.json();

        if (response.ok) {

            message.innerHTML =
                `<div class="alert alert-success">
                    Registration successful! Redirecting to login...
                </div>`;

            setTimeout(() => {
                window.location.href = "/";
            }, 2000);

        } else {

            message.innerHTML =
                `<div class="alert alert-danger">
                    ${data.message || "Registration failed. Please try again."}
                </div>`;
        }

    } catch (error) {

        message.innerHTML =
            `<div class="alert alert-danger">
                Unable to connect to the server.
            </div>`;

        console.error(error);
    }
});