const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

/**
 * Validates a form on submit. `getChecks` returns [isInvalid, message, element]
 * entries in priority order; the first failing one is shown and blocks the submit.
 */
function validateForm(form, errorEl, getChecks) {
    form.addEventListener("submit", function (event) {
        errorEl.textContent = "";
        form.querySelectorAll(".invalid").forEach(function (el) {
            el.classList.remove("invalid");
        });

        const failed = getChecks().find(function (check) {
            return check[0];
        });

        if (failed) {
            event.preventDefault();
            errorEl.textContent = failed[1];
            failed[2].classList.add("invalid");
            if (failed[2].focus) {
                failed[2].focus();
            }
        }
    });
}
