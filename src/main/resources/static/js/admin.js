const token = localStorage.getItem("token");
const role = localStorage.getItem("userRole");

if (!token || role !== "ADMIN") {
    window.location.href = "/";
}

const tableBody = document.getElementById("complaintsTableBody");
const assignmentMessage = document.getElementById("assignmentMessage");

let staffMembers = [];

// Load staff members
async function loadStaff() {

    try {

        const response = await fetch("/api/staff", {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load staff members");
        }

        staffMembers = await response.json();

    } catch (error) {

        assignmentMessage.innerHTML = `
            <div class="alert alert-danger">
                ${escapeHTML(error.message)}
            </div>
        `;

    }
}

// Load complaints
async function loadComplaints() {

    tableBody.innerHTML = `
        <tr>
            <td colspan="8" class="text-center">Loading complaints...</td>
        </tr>
    `;

    try {

        await loadStaff();

        const response = await fetch("/api/complaints", {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load complaints");
        }

        const complaints = await response.json();

        updateStatistics(complaints);

        tableBody.innerHTML = "";

        if (complaints.length === 0) {

            tableBody.innerHTML = `
                <tr>
                    <td colspan="8" class="text-center">
                        No complaints found.
                    </td>
                </tr>
            `;

            return;
        }

        complaints.forEach(complaint => {

            const row = document.createElement("tr");

            const values = [
                complaint.id,
                complaint.userName,
                complaint.title,
                complaint.category,
                complaint.priority,
                complaint.status,
                formatDate(complaint.createdAt)
            ];

            values.forEach(value => {

                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);

            });

            const actionCell = document.createElement("td");

            if (
                complaint.status === "SUBMITTED" ||
                complaint.status === "ASSIGNED"
            ) {

                if (staffMembers.length === 0) {

                    actionCell.textContent = "No staff available";

                } else {

                    const select = document.createElement("select");
                    select.className = "form-select form-select-sm mb-2";
                    select.id = `staff-${complaint.id}`;

                    const defaultOption = document.createElement("option");
                    defaultOption.value = "";
                    defaultOption.textContent = "Select Staff";
                    select.appendChild(defaultOption);

                    staffMembers.forEach(staff => {

                        const option = document.createElement("option");
                        option.value = staff.staffId;
                        option.textContent =
                            `${staff.name} - ${staff.department}`;

                        select.appendChild(option);

                    });

                    const remarks = document.createElement("input");
                    remarks.type = "text";
                    remarks.className = "form-control form-control-sm mb-2";
                    remarks.placeholder = "Assignment remarks";
                    remarks.id = `remarks-${complaint.id}`;

                    const button = document.createElement("button");
                    button.className = "btn btn-sm btn-success";
                    button.textContent = "Assign";

                    button.addEventListener("click", () => {
                        assignComplaint(complaint.id);
                    });

                    actionCell.appendChild(select);
                    actionCell.appendChild(remarks);
                    actionCell.appendChild(button);

                }

            } else {

                actionCell.textContent = "Assignment completed";

            }

            row.appendChild(actionCell);
            tableBody.appendChild(row);

        });

    } catch (error) {

        tableBody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center text-danger">
                    ${escapeHTML(error.message)}
                </td>
            </tr>
        `;

    }
}

// Assign complaint to staff
async function assignComplaint(complaintId) {

    const staffId = document.getElementById(
        `staff-${complaintId}`
    ).value;

    const remarks = document.getElementById(
        `remarks-${complaintId}`
    ).value.trim();

    if (!staffId) {

        showMessage("Please select a staff member.", "danger");
        return;

    }

    const requestData = {
        staffId: Number(staffId),
        remarks: remarks
    };

    try {

        const response = await fetch(
            `/api/assignments/assign/${complaintId}`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": "Bearer " + token
                },
                body: JSON.stringify(requestData)
            }
        );

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.message || "Assignment failed");
        }

        showMessage(
            `Complaint #${complaintId} assigned successfully!`,
            "success"
        );

        await loadComplaints();

    } catch (error) {

        showMessage(error.message, "danger");

    }
}

// Update dashboard statistics
function updateStatistics(complaints) {

    document.getElementById("totalComplaints").textContent =
        complaints.length;

    document.getElementById("pendingComplaints").textContent =
        complaints.filter(c =>
            c.status === "SUBMITTED" || c.status === "ASSIGNED"
        ).length;

    document.getElementById("progressComplaints").textContent =
        complaints.filter(c => c.status === "IN_PROGRESS").length;

    document.getElementById("resolvedComplaints").textContent =
        complaints.filter(c =>
            c.status === "RESOLVED" || c.status === "CLOSED"
        ).length;
}

// Display messages
function showMessage(text, type) {

    assignmentMessage.innerHTML = "";

    const alert = document.createElement("div");
    alert.className = `alert alert-${type}`;
    alert.textContent = text;

    assignmentMessage.appendChild(alert);

}

// Format date
function formatDate(date) {

    if (!date) {
        return "";
    }

    return new Date(date).toLocaleDateString();

}

// Prevent HTML injection
function escapeHTML(value) {

    return String(value).replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);

}

// Initial loading
loadComplaints();