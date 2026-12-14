document.querySelectorAll(".toggle-btn").forEach(function (btn) {
    btn.addEventListener("click", function () {
        const input = document.getElementById(btn.dataset.target);
        const icon = btn.querySelector("i");
        const show = input.type === "password";

        input.type = show ? "text" : "password";
        icon.classList.toggle("fa-eye", show);
        icon.classList.toggle("fa-eye-slash", !show);
    });
});
