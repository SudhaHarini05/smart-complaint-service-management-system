document.getElementById("loginForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const email = document.getElementById("email").value;
        const password = document.getElementById("password").value;

        const errorMessage = document.getElementById("errorMessage");

        errorMessage.textContent = "";

        try {

            const response = await fetch("/api/auth/login", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    email: email,
                    password: password
                })

            });

            const data = await response.json();

            if (!response.ok) {
                errorMessage.textContent =
                    data.message || "Invalid email or password";
                return;
            }

            // Save authentication details
            localStorage.setItem("token", data.token);
            localStorage.setItem("userId", data.userId);
            localStorage.setItem("userName", data.name);
            localStorage.setItem("userRole", data.role);

            // Redirect according to role
            if (data.role === "USER") {

                window.location.href = "/pages/user-dashboard.html";

            } else if (data.role === "ADMIN") {

                window.location.href = "/pages/admin-dashboard.html";

            } else if (data.role === "STAFF") {

                window.location.href = "/pages/staff-dashboard.html";

            }

        } catch (error) {

            errorMessage.textContent =
                "Unable to connect to the server.";

            console.error(error);

        }

    });