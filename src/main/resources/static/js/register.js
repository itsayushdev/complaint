const fullNameInput = document.getElementById("fullName");
const emailInput = document.getElementById("email");
const roleSelect = document.getElementById("role");
const masterGroup = document.getElementById("masterGroup");
const masterInput = document.getElementById("masterPassword");
const passwordInput = document.getElementById("password");
const confirmInput = document.getElementById("confirmPassword");

// The master password is only needed when registering as admin
roleSelect.addEventListener("change", function () {
    masterGroup.hidden = roleSelect.value !== "ADMIN";
});

validateForm(
    document.getElementById("registerForm"),
    document.getElementById("error"),
    function () {
        const fullName = fullNameInput.value.trim();
        const email = emailInput.value.trim();
        const password = passwordInput.value.trim();
        const confirmPassword = confirmInput.value.trim();
        const needsMaster = roleSelect.value === "ADMIN";

        return [
            [fullName === "", "Please enter your full name.", fullNameInput],
            [fullName.length < 3, "Name must be at least 3 characters.", fullNameInput],
            [email === "", "Please enter your email.", emailInput],
            [!EMAIL_PATTERN.test(email), "Please enter a valid email address.", emailInput],
            [needsMaster && masterInput.value === "", "Please enter the admin master password.", masterInput],
            [password === "", "Please enter a password.", passwordInput],
            [password.length < 6, "Password must be at least 6 characters.", passwordInput],
            [confirmPassword === "", "Please confirm your password.", confirmInput],
            [password !== confirmPassword, "Passwords do not match.", confirmInput]
        ];
    }
);
