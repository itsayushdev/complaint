const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");

validateForm(
    document.getElementById("loginForm"),
    document.getElementById("error"),
    function () {
        const email = emailInput.value.trim();
        const password = passwordInput.value.trim();

        return [
            [email === "", "Please enter your email.", emailInput],
            [password === "", "Please enter your password.", passwordInput],
            [!EMAIL_PATTERN.test(email), "Please enter a valid email address.", emailInput]
        ];
    }
);
