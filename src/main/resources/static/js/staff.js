const token = localStorage.getItem("token");
const role = localStorage.getItem("userRole");

if (!token || role !== "ADMIN") {
    window.location.href = "/";
}

const staffForm = document.getElementById("staffForm");
const message = document.getElementById("message");
const staffTableBody = document.getElementById("staffTableBody");

// Add a staff member
staffForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const staffData = {
        email: document.getElementById("email").value.trim(),
        department: document.getElementById("department").value,
        designation: document.getElementById("designation").value.trim()
    };

    try {

        const response = await fetch("/api/staff", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            },
            body: JSON.stringify(staffData)
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.message || "Unable to add staff member");
        }

        message.innerHTML = `
            <div class="alert alert-success">
                Staff member added successfully!
            </div>
        `;

        staffForm.reset();

        loadStaff();

    } catch (error) {

        message.innerHTML = `
            <div class="alert alert-danger">
                ${escapeHTML(error.message)}
            </div>
        `;

    }

});

// Load all staff members
async function loadStaff() {

    try {

        const response = await fetch("/api/staff", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load staff members");
        }

        const staffList = await response.json();

        staffTableBody.innerHTML = "";

        if (staffList.length === 0) {

            staffTableBody.innerHTML = `
                <tr>
                    <td colspan="5" class="text-center">
                        No staff members found.
                    </td>
                </tr>
            `;

            return;
        }

        staffList.forEach(staff => {

            const row = document.createElement("tr");

            [
                staff.staffId,
                staff.name,
                staff.email,
                staff.department,
                staff.designation
            ].forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            staffTableBody.appendChild(row);

        });

    } catch (error) {

        staffTableBody.innerHTML = `
            <tr>
                <td colspan="5" class="text-center text-danger">
                    ${escapeHTML(error.message)}
                </td>
            </tr>
        `;

    }

}

function escapeHTML(value) {
    return String(value).replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}

// Load staff when the page opens
loadStaff();