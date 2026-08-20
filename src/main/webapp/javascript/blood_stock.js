document.addEventListener("DOMContentLoaded", async () => {
    try {
        let stockTable = document.getElementById("stockTableBody");
        if (!stockTable) return;
        
        let response = await fetch("../../ManageBloodStockServlet");
        let data = await response.json();
        console.log(data);
        
        stockTable.innerHTML = "";
        
        if (!data || data.length === 0) {
            stockTable.innerHTML = `<tr><td colspan="4" style="text-align:center; padding: 20px; color: var(--text-muted);">No blood stock data available.</td></tr>`;
            return;
        }

        data.forEach((stock) => {
            let row = `<tr>
                <td><span class="blood-badge">${stock.bloodType}</span></td>
                <td><strong style="color: var(--primary-color);">${stock.availableUnits} Units</strong></td>
                <td>${stock.donatedUnits} Units</td>
                <td><strong>${stock.totalUnits} Units</strong></td>
            </tr>`;
            stockTable.innerHTML += row;
        });
    } catch (Error) {
        console.error("Stock fetch error:", Error);
    }
});