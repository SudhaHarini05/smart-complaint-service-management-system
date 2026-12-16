const token = localStorage.getItem("token");
const userRole = localStorage.getItem("userRole");
const userName = localStorage.getItem("userName");

if (!token || userRole !== "STAFF") {
    window.location.href = "/";
}

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("staffName").textContent = userName || "Staff";
    loadAssignments();
});

async function loadAssignments() {
    try {
        const response = await fetch("/api/assignments/my", {
            headers: {
                Authorization: `Bearer ${token}`
            }
        });

        if (!response.ok) {
            throw new Error("Failed to load assignments");
        }

        const assignments = await response.json();

        displayAssignments(assignments);
        updateStatistics(assignments);

    } catch (error) {
        console.error(error);

        document.getElementById("assignmentTableBody").innerHTML =
            `<tr><td colspan="6">Unable to load assignments.</td></tr>`;
    }
}

function displayAssignments(assignments) {
    const tableBody = document.getElementById("assignmentTableBody");
    tableBody.innerHTML = "";

    if (!assignments || assignments.length === 0) {
        tableBody.innerHTML =
            `<tr><td colspan="6">No complaints assigned to you.</td></tr>`;
        return;
    }

    assignments.forEach(assignment => {
        const status = assignment.status || "ASSIGNED";
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${assignment.complaintId}</td>
            <td>${escapeHTML(assignment.complaintTitle)}</td>
            <td>${escapeHTML(assignment.remarks || "-")}</td>
            <td>${formatDate(assignment.assignedAt)}</td>
            <td>
                <span class="badge ${getStatusClass(status)}">
                    ${escapeHTML(status)}
                </span>
            </td>
            <td>
                ${getStatusOptions(assignment.complaintId, status)}
            </td>
        `;

        tableBody.appendChild(row);
    });
}

function getStatusOptions(complaintId, status) {
    let options = "";

    if (status === "ASSIGNED") {
        options = `<option value="IN_PROGRESS">IN_PROGRESS</option>`;
    } else if (status === "IN_PROGRESS") {
        options = `<option value="RESOLVED">RESOLVED</option>`;
    } else {
        return `<span class="text-success">Completed</span>`;
    }

    return `
        <div style="min-width:180px;">
            <select class="form-select form-select-sm mb-2"
                    id="status-${complaintId}">
                <option value="">Select Status</option>
                ${options}
            </select>

            <input type="text"
                   class="form-control form-control-sm mb-2"
                   id="remarks-${complaintId}"
                   placeholder="Enter remarks">

            <button class="btn btn-primary btn-sm w-100"
                    onclick="updateStatus(${complaintId})">
                Update Status
            </button>
        </div>
    `;
}

function updateStatistics(assignments) {
    document.getElementById("totalAssigned").textContent = assignments.length;

    document.getElementById("inProgress").textContent =
        assignments.filter(a => a.status === "IN_PROGRESS").length;

    document.getElementById("resolved").textContent =
        assignments.filter(a => a.status === "RESOLVED").length;
}

async function updateStatus(complaintId) {
    const status = document.getElementById(`status-${complaintId}`).value;
    const remarks = document.getElementById(`remarks-${complaintId}`).value.trim();

    if (!status) {
        alert("Please select a status.");
        return;
    }

    if (!remarks) {
        alert("Please enter remarks.");
        return;
    }

    try {
        const response = await fetch(`/api/workflow/status/${complaintId}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                "Authorization": `Bearer ${token}`
            },
            body: JSON.stringify({ status, remarks })
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.message || "Status update failed.");
        }

        alert(`Complaint #${complaintId} updated to ${status} successfully!`);
        await loadAssignments();

    } catch (error) {
        console.error(error);
        alert(error.message);
    }
}

function getStatusClass(status) {
    const classes = {
        SUBMITTED: "bg-secondary",
        ASSIGNED: "bg-primary",
        IN_PROGRESS: "bg-warning text-dark",
        RESOLVED: "bg-success",
        CLOSED: "bg-dark",
        REJECTED: "bg-danger"
    };

    return classes[status] || "bg-secondary";
}

function formatDate(dateString) {
    return dateString ? new Date(dateString).toLocaleString() : "-";
}

function escapeHTML(value) {
    return String(value ?? "")
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}

function logout() {
    localStorage.clear();
    window.location.href = "/";
}
