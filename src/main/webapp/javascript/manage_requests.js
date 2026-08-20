document.addEventListener("DOMContentLoaded", async () => {
    try {
        let requestTable = document.getElementById("requestTableBody");
        if (!requestTable) return;
        
        let response = await fetch("../../ManageBloodRequestServlet");
        let data = await response.json();
        console.log(data);

        requestTable.innerHTML = "";

        if (!data || data.length === 0) {
            requestTable.innerHTML = `<tr><td colspan="8" style="text-align:center; padding: 20px; color: var(--text-muted);">No blood requests found.</td></tr>`;
            return;
        }

        data.forEach((request) => {
            let action;
            if (request.status === 'Pending' || request.status === 'pending') {
                action = `<button class="btn-action approve" data-id="${request.requestId}">Approve</button>
                          <button class="btn-action reject" data-id="${request.requestId}">Reject</button>`;
            } else {
                action = `<span class="badge badge-secondary">Completed</span>`;
            }

            let urgencyClass = (request.urgency === 'High' || request.urgency === 'high') ? 'badge-danger' : ((request.urgency === 'Medium' || request.urgency === 'medium') ? 'badge-warning' : 'badge-info');
            let statusClass = request.status === 'Approved' ? 'badge-success' : (request.status === 'Rejected' ? 'badge-danger' : 'badge-warning');

            let row = `<tr>
                <td>#${request.requestId}</td>
                <td><strong>${request.hospitalName}</strong></td>
                <td><span class="blood-badge">${request.bloodType}</span></td>
                <td><strong>${request.requestedUnits} Units</strong></td>
                <td><span class="badge ${urgencyClass}">${request.urgency}</span></td>
                <td><span class="badge ${statusClass}">${request.status}</span></td>
                <td>${request.requestDate || 'N/A'}</td>
                <td>${action}</td>
            </tr>`;
            requestTable.innerHTML += row;
        });

        document.querySelectorAll("button.btn-action").forEach((button) => {
            button.addEventListener("click", (e) => {
                const reqId = e.target.getAttribute("data-id");
                const isApprove = e.target.classList.contains("approve");
                const actionText = isApprove ? "approve" : "reject";

                if (confirm(`Are you sure you want to ${actionText} blood request #${reqId}?`)) {
                    alert(`Request #${reqId} has been marked as ${isApprove ? 'Approved' : 'Rejected'}.`);
                    location.reload();
                }
            });
        });

    } catch (error) {
        console.error("Manage requests error:", error);
    }
});