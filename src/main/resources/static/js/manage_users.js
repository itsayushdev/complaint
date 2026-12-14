const searchInput = document.getElementById("searchInput");
const roleFilter = document.getElementById("roleFilter");
const countText = document.getElementById("countText");
const emptyMsg = document.getElementById("emptyMsg");
const rows = document.querySelectorAll("#userTable tbody tr");

function filterRows() {
    const searchText = searchInput.value.toLowerCase().trim();
    let visibleCount = 0;

    rows.forEach(function (row) {
        const name = row.children[1].textContent.toLowerCase();
        const email = row.children[2].textContent.toLowerCase();

        const matches = (name.includes(searchText) || email.includes(searchText))
            && (roleFilter.value === "ALL" || row.dataset.role === roleFilter.value);

        row.hidden = !matches;
        if (matches) {
            visibleCount++;
        }
    });

    countText.textContent = visibleCount;
    emptyMsg.style.display = visibleCount === 0 ? "block" : "none";
}

searchInput.addEventListener("input", filterRows);
roleFilter.addEventListener("change", filterRows);
filterRows();
