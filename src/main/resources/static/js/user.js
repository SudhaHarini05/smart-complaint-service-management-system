const token = localStorage.getItem("token");

if (!token) {
    window.location.href = "/";
}

document.getElementById("userName").textContent =
    localStorage.getItem("userName") || "User";


// Logout
function logout() {
    localStorage.clear();
    window.location.href = "/";
}


// Escape HTML to prevent unsafe content from being inserted
function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}


// Submit complaint
document.getElementById("complaintForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const complaint = {
        title: document.getElementById("title").value.trim(),
        description: document.getElementById("description").value.trim(),
        category: document.getElementById("category").value,
        priority: document.getElementById("priority").value
    };

    const message = document.getElementById("formMessage");

    try {

        const response = await fetch("/api/complaints/submit", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            },
            body: JSON.stringify(complaint)
        });

        const data = await response.json();

        if (response.ok) {

            message.innerHTML = `
                <div class="alert alert-success">
                    Complaint submitted successfully!
                </div>
            `;

            document.getElementById("complaintForm").reset();

            loadComplaints();

        } else {

            message.innerHTML = `
                <div class="alert alert-danger">
                    ${escapeHTML(data.message || "Unable to submit complaint.")}
                </div>
            `;
        }

    } catch (error) {

        message.innerHTML = `
            <div class="alert alert-danger">
                Server connection failed.
            </div>
        `;

        console.error(error);
    }
});


// Load user's complaints
async function loadComplaints() {

    const table = document.getElementById("complaintTable");

    try {

        const response = await fetch("/api/complaints/my", {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load complaints");
        }

        const complaints = await response.json();

        table.innerHTML = "";

        if (complaints.length === 0) {

            table.innerHTML = `
                <tr>
                    <td colspan="7" class="text-center">
                        No complaints submitted yet.
                    </td>
                </tr>
            `;

            return;
        }

        complaints.forEach(complaint => {

            table.innerHTML += `
                <tr>
                    <td>${complaint.id}</td>
                    <td>${escapeHTML(complaint.title)}</td>
                    <td>${escapeHTML(complaint.category)}</td>
                    <td>${escapeHTML(complaint.priority)}</td>
                    <td>
                        <span class="badge bg-primary">
                            ${escapeHTML(complaint.status)}
                        </span>
                    </td>
                    <td>
                        ${complaint.createdAt
                            ? new Date(complaint.createdAt).toLocaleDateString()
                            : "-"}
                    </td>
                    <td>
                        <button
                            class="btn btn-sm btn-info"
                            onclick="viewComplaintHistory(${complaint.id})">
                            View History
                        </button>
                    </td>
                </tr>
            `;

        });

    } catch (error) {

        table.innerHTML = `
            <tr>
                <td colspan="7" class="text-center text-danger">
                    Failed to load complaints.
                </td>
            </tr>
        `;

        console.error(error);
    }
}


// View complaint history
async function viewComplaintHistory(complaintId) {

    const historyTable = document.getElementById("historyTable");

    historyTable.innerHTML = `
        <tr>
            <td colspan="5" class="text-center">
                Loading history...
            </td>
        </tr>
    `;

    const modalElement = document.getElementById("historyModal");

    const modal = bootstrap.Modal.getOrCreateInstance(modalElement);

    modal.show();

    try {

        const response = await fetch(
            `/api/workflow/history/${complaintId}`,
            {
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (!response.ok) {
            throw new Error("Unable to load complaint history");
        }

        const history = await response.json();

        historyTable.innerHTML = "";

        if (history.length === 0) {

            historyTable.innerHTML = `
                <tr>
                    <td colspan="5" class="text-center text-muted">
                        No history available for this complaint yet.
                    </td>
                </tr>
            `;

            return;
        }

        history.forEach(item => {

            historyTable.innerHTML += `
                <tr>
                    <td>${escapeHTML(item.previousStatus || "-")}</td>

                    <td>
                        <span class="badge bg-success">
                            ${escapeHTML(item.newStatus || "-")}
                        </span>
                    </td>

                    <td>${escapeHTML(item.updatedBy || "-")}</td>

                    <td>${escapeHTML(item.remarks || "-")}</td>

                    <td>
                        ${item.changedAt
                            ? new Date(item.changedAt).toLocaleString()
                            : "-"}
                    </td>
                </tr>
            `;

        });

    } catch (error) {

        historyTable.innerHTML = `
            <tr>
                <td colspan="5" class="text-center text-danger">
                    Failed to load complaint history.
                </td>
            </tr>
        `;

        console.error(error);
    }
}


// Load complaints when dashboard opens
loadComplaints();