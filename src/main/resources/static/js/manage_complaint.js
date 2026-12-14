const searchInput = document.getElementById("searchInput");
const categoryFilter = document.getElementById("categoryFilter");
const statusFilter = document.getElementById("statusFilter");
const countText = document.getElementById("countText");
const emptyMsg = document.getElementById("emptyMsg");
const rows = document.querySelectorAll("#complaintTable tbody tr");

// ---------- Search and filters ----------

function filterRows() {
    const searchText = searchInput.value.toLowerCase().trim();
    let visibleCount = 0;

    rows.forEach(function (row) {
        const student = row.children[1].textContent.toLowerCase();
        const title = row.children[2].textContent.toLowerCase();

        const matches = (student.includes(searchText) || title.includes(searchText))
            && (categoryFilter.value === "ALL" || row.dataset.category === categoryFilter.value)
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
categoryFilter.addEventListener("change", filterRows);
statusFilter.addEventListener("change", filterRows);
filterRows();

// ---------- Update modal ----------

const modal = document.querySelector(".modal");
const updateForm = document.getElementById("updateForm");
const statusSelect = document.getElementById("selectStatus");
const remarkInput = document.getElementById("admin_remark");

function openModal(row) {
    const cells = row.children;

    updateForm.action = updateForm.dataset.actionBase + row.dataset.id;

    document.getElementById("modalId").textContent = cells[0].textContent.trim();
    document.getElementById("studentName").textContent = cells[1].textContent.trim();
    document.getElementById("dTitle").textContent = cells[2].textContent.trim();
    document.getElementById("dCategory").textContent = cells[3].textContent.trim();
    document.getElementById("dDesc").textContent = row.dataset.description;

    statusSelect.value = row.dataset.status;
    remarkInput.value = row.dataset.remark;

    document.getElementById("modalError").textContent = "";
    remarkInput.classList.remove("invalid");
    modal.classList.add("open");
}

function closeModal() {
    modal.classList.remove("open");
}

document.querySelectorAll(".submitBtn").forEach(function (btn) {
    btn.addEventListener("click", function () {
        openModal(btn.closest("tr"));
    });
});

document.getElementById("closeBtn").addEventListener("click", closeModal);
document.getElementById("cancelBtn").addEventListener("click", closeModal);

modal.addEventListener("click", function (event) {
    if (event.target === modal) {
        closeModal();
    }
});

document.addEventListener("keydown", function (event) {
    if (event.key === "Escape") {
        closeModal();
    }
});

// A rejected complaint needs a remark explaining why
validateForm(updateForm, document.getElementById("modalError"), function () {
    return [
        [
            statusSelect.value === "REJECTED" && remarkInput.value.trim() === "",
            "Please write a remark for rejecting.",
            remarkInput
        ]
    ];
});
