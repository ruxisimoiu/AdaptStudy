const USERS_KEY = "adaptstudy_users";
const CURRENT_USER_KEY = "adaptstudy_current_user";

let isRegisterMode = false;

const registerFields = document.getElementById("registerFields");
const submitBtn = document.getElementById("submitBtn");
const toggleModeBtn = document.getElementById("toggleModeBtn");
const formSubtitle = document.getElementById("formSubtitle");

function getUsers() {
    const saved = localStorage.getItem(USERS_KEY);
    if (saved) {
        return JSON.parse(saved);
    }
    const defaultUsers = {
        ruxi: {
            password: "parola123",
            name: "Ruxi",
            gender: "f"
        }
    };
    localStorage.setItem(USERS_KEY, JSON.stringify(defaultUsers));
    return defaultUsers;
}

function saveUsers(users) {
    localStorage.setItem(USERS_KEY, JSON.stringify(users));
}

function showStatus(message, isError) {
    const status = document.getElementById("status");
    status.textContent = message;
    if (isError) {
        status.style.color = "#db2777";
    } else {
        status.style.color = "#9333ea";
    }
}

function setMode(registerMode) {
    isRegisterMode = registerMode;
    showStatus("", false);

    if (isRegisterMode) {
        registerFields.classList.add("show");
        submitBtn.textContent = "Sign up";
        toggleModeBtn.textContent = "I already have an account";
        formSubtitle.textContent = "Create a new account";
    } else {
        registerFields.classList.remove("show");
        submitBtn.textContent = "Login";
        toggleModeBtn.textContent = "Create account";
        formSubtitle.textContent = "Smart study planner";
    }
}

function handleLogin() {
    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!username || !password) {
        showStatus("Please fill in both username and password.", true);
        return;
    }

    const users = getUsers();
    if (!(username in users)) {
        showStatus("User does not exist. Click 'Create account'.", true);
        return;
    }

    const userData = users[username];
    const savedPassword = typeof userData === "string" ? userData : userData.password;

    if (savedPassword === password) {
        localStorage.setItem(CURRENT_USER_KEY, username);
        window.location.href = "dashboard.html";
    } else {
        showStatus("Wrong password for " + username + ".", true);
    }
}

function handleRegister() {
    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();
    const displayName = document.getElementById("displayName").value.trim();
    const gender = document.getElementById("gender").value;

    if (!username || !password) {
        showStatus("Please fill in both username and password.", true);
        return;
    }

    const users = getUsers();
    if (username in users) {
        showStatus("Username is already taken.", true);
        return;
    }

    users[username] = {
        password: password,
        name: displayName || username,
        gender: gender
    };
    saveUsers(users);

    document.getElementById("password").value = "";
    document.getElementById("displayName").value = "";
    setMode(false);
    showStatus("Account created! You can now log in.", false);
}

submitBtn.addEventListener("click", function () {
    if (isRegisterMode) {
        handleRegister();
    } else {
        handleLogin();
    }
});

toggleModeBtn.addEventListener("click", function () {
    setMode(!isRegisterMode);
});