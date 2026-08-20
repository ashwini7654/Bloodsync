document.addEventListener("DOMContentLoaded", async () => {
    let donorTable = document.getElementById("donorTableBody");
    if (!donorTable) return;

    try {
        let response = await fetch("../../ManageDonorServlet");
        let data = await response.json();
        console.log(data);

        if (data.status === 'failed') {
            throw new Error(data.message);
        }

        donorTable.innerHTML = "";

        if (!data || data.length === 0) {
            donorTable.innerHTML = `<tr><td colspan="7" style="text-align:center; padding: 20px; color: var(--text-muted);">No registered donors found.</td></tr>`;
            return;
        }

        data.forEach((donor) => {
            let action = "";
            if (donor.bloodUnit == 0) {
                action = `<td><button class="btn-action approve" id="${donor.donorId}">Edit Unit</button></td>
                          <td><button class="btn-action reject" id="${donor.donorId}">Delete</button></td>`;
            } else {
                action = `<td><span class="unit-badge">${donor.bloodUnit} Units</span></td>
                          <td><span class="badge badge-secondary">Not Applicable</span></td>`;
            }

            let row = `<tr>
                        <td>#${donor.donorId}</td>
                        <td><strong>${donor.name}</strong></td>
                        <td><span class="blood-badge">${donor.bloodType}</span></td>
                        <td>${donor.city}</td>
                        <td>${donor.contact}</td>
                        ${action}
                    </tr>`;
            donorTable.innerHTML += row;
        });

        document.querySelectorAll("button.btn-action").forEach((button) => {
            button.addEventListener("click", async (e) => {
                const id = e.target.id;

                if (e.target.classList.contains('reject') || e.target.innerText === 'Delete') {
                    if (confirm("Are you sure you want to delete donor #" + id + "?")) {
                        let ans = await deleteDonor(id);
                        if (ans) {
                            alert("Donor deleted successfully!");
                            location.reload();
                        } else {
                            alert("Donor deletion failed.");
                        }
                    }
                } else {
                    let units = prompt("Enter donated blood units (1 to 15):");
                    if (units === null) return;
                    if (isNaN(units) || units.trim() === "") {
                        alert("Please input a valid number of units.");
                        return;
                    }
                    units = Number(units);
                    if (isValidUnits(units)) {
                        await updateDonor(id, units);
                    } else {
                        alert("Please enter valid units between 1 and 15.");
                    }
                }
            });
        });

    } catch (error) {
        console.error("Error:", error);
    }
});

async function deleteDonor(id) {
    try {
        let response = await fetch("../../ManageDonorServlet?id=" + id, {
            method: "DELETE"
        });
        let data = await response.json();
        if (data.status === 'error') {
            throw new Error(data.message);
        } else if (data.status === 'success') {
            return true;
        } else {
            return false;
        }
    } catch (error) {
        console.error("Delete donor error:", error);
        return false;
    }
}

function isValidUnits(units) {
    return units > 0 && units <= 15;
}

async function updateDonor(id, units) {
    try {
        let response = await fetch("../../ManageDonorServlet?id=" + id + "&units=" + units, {
            method: "PUT"
        });
        let data = await response.json();
        if (data.status === 'success') {
            alert(data.message);
            location.reload();
        } else {
            alert(data.message);
        }
    } catch (error) {
        console.error("Update donor error:", error);
    }
}