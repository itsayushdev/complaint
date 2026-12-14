const catGrid = document.getElementById("catGrid");
const titleInput = document.getElementById("title");
const descInput = document.getElementById("description");
const charCount = document.getElementById("charCount");

function updateCharCount() {
    charCount.textContent = descInput.value.length;
}

descInput.addEventListener("input", updateCharCount);
updateCharCount();

validateForm(
    document.getElementById("complaintForm"),
    document.getElementById("error"),
    function () {
        const category = document.querySelector('input[name="category"]:checked');
        const title = titleInput.value.trim();
        const description = descInput.value.trim();

        return [
            [category === null, "Please select a category.", catGrid],
            [title === "", "Please enter a title.", titleInput],
            [title.length < 5, "Title must be at least 5 characters.", titleInput],
            [description === "", "Please describe your problem.", descInput],
            [description.length < 20, "Description must be at least 20 characters.", descInput]
        ];
    }
);
