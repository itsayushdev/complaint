const searchInput = document.getElementById("searchInput");
const statusFilter = document.getElementById("statusFilter");
const countText = document.getElementById("countText");
const emptyMsg = document.getElementById("emptyMsg");
const rows = document.querySelectorAll("#complaintTable tbody tr");

function filterRows() {
    const searchText = searchInput.value.toLowerCase().trim();
    let visibleCount = 0;

    rows.forEach(function (row) {
        const title = row.children[1].textContent.toLowerCase();
        const matches = title.includes(searchText)
            && (statusFilter.value === "ALL" || row.dataset.status === statusFilter.value);

        row.hidden = !matches;
        if (matches) {
            visibleCount++;
        }
    });

    countText.textContent = visibleCount;
    emptyMsg.style.display = visibleCount === 0 ? "block" : "none";
}

searchInput.addEventListener("input", filterRows);
statusFilter.addEventListener("change", filterRows);
filterRows();
