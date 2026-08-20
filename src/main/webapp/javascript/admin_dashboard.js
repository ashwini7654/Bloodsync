document.addEventListener("DOMContentLoaded", async () => {

    const totalDonors = document.getElementById("total_donors");
    const bloodRequests = document.getElementById("blood_requests");
    const stockAvailable = document.getElementById("stock_available");

    try {
        const response = await fetch("../../AdminDashboardServlet");

        if (!response.ok) {
            throw new Error(`HTTP Error: ${response.status}`);
        }

        const data = await response.json();

        if (data.status === "failed") {
            throw new Error(data.message || "Failed to load dashboard data");
        }

        if (totalDonors) {
            totalDonors.innerText = data.totalDonors ?? 0;
        }

        if (bloodRequests) {
            bloodRequests.innerText = data.totalRequests ?? 0;
        }

        if (stockAvailable) {
            stockAvailable.innerText = `${data.totalStock ?? 0} Units`;
        }

    } catch (error) {
        console.error("Dashboard error:", error);

        if (totalDonors) {
            totalDonors.innerText = "0";
        }

        if (bloodRequests) {
            bloodRequests.innerText = "0";
        }

        if (stockAvailable) {
            stockAvailable.innerText = "0 Units";
        }
    }
});