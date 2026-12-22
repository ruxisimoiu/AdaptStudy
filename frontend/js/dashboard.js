const CURRENT_USER_KEY = "adaptstudy_current_user";
const PLANS_KEY_PREFIX = "adaptstudy_plans_";
const USERS_KEY = "adaptstudy_users";

const currentUser = localStorage.getItem(CURRENT_USER_KEY);
if (!currentUser) {
    window.location.href = "index.html";
}

const users = JSON.parse(localStorage.getItem(USERS_KEY) || "{}");
const userData = users[currentUser];

let displayName = currentUser;
let avatarSvg = "";

if (userData && typeof userData === "object") {
    if (userData.name) {
        displayName = userData.name;
    }
    if (userData.gender === "f") {
        // Simple female silhouette (minimalist white style)
        avatarSvg = '<svg viewBox="0 0 24 24" fill="currentColor" width="20" height="20"><path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-3.33 0-6 1.5-6 3.5V19h12v-1.5c0-2-2.67-3.5-6-3.5z"/></svg>';
    } else if (userData.gender === "m") {
        // Simple male silhouette
        avatarSvg = '<svg viewBox="0 0 24 24" fill="currentColor" width="20" height="20"><path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/></svg>';
    } else {
        // Neutral silhouette (default Instagram style)
        avatarSvg = '<svg viewBox="0 0 24 24" fill="currentColor" width="20" height="20"><path d="M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8zm0 2c-3.5 0-7 1.75-7 4v2h14v-2c0-2.25-3.5-4-7-4z"/></svg>';
    }
} else {
    avatarSvg = '<svg viewBox="0 0 24 24" fill="currentColor" width="20" height="20"><path d="M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8zm0 2c-3.5 0-7 1.75-7 4v2h14v-2c0-2.25-3.5-4-7-4z"/></svg>';
}

document.getElementById("avatarCircle").innerHTML = avatarSvg;
document.getElementById("welcomeText").textContent = displayName;

function getPlans() {
    const saved = localStorage.getItem(PLANS_KEY_PREFIX + currentUser);
    if (saved) {
        return JSON.parse(saved);
    }
    return [];
}

function savePlans(plans) {
    localStorage.setItem(PLANS_KEY_PREFIX + currentUser, JSON.stringify(plans));
}

function renderPlans() {
    const plansList = document.getElementById("plansList");
    const plans = getPlans();

    plansList.innerHTML = "";
    if (plans.length === 0) {
        plansList.innerHTML = '<p class="empty-msg">You don\'t have any study plans yet.</p>';
        return;
    }

    for (let i = 0; i < plans.length; i++) {
        const plan = plans[i];
        const card = document.createElement("div");
        card.className = "plan-item";

        const title = document.createElement("div");
        title.className = "plan-item-title";
        title.textContent = plan.title;

        const details = document.createElement("div");
        details.className = "plan-item-details";
        details.textContent = plan.totalDays + " days  |  " + plan.dailyMinutes + " min/day";

        card.appendChild(title);
        card.appendChild(details);
        plansList.appendChild(card);
    }
}

function handleCreatePlan() {
    const title = document.getElementById("planTitle").value.trim();
    const totalDays = parseInt(document.getElementById("totalDays").value, 10);
    const dailyMinutes = parseInt(document.getElementById("dailyMinutes").value, 10);
    const status = document.getElementById("planStatus");

    if (!title || isNaN(totalDays) || isNaN(dailyMinutes) || totalDays <= 0 || dailyMinutes <= 0) {
        status.style.color = "#db2777";
        status.textContent = "Please fill in all fields with valid values.";
        return;
    }

    const plans = getPlans();
    plans.push({
        title: title,
        totalDays: totalDays,
        dailyMinutes: dailyMinutes
    });
    savePlans(plans);

    document.getElementById("planTitle").value = "";
    document.getElementById("totalDays").value = "";
    document.getElementById("dailyMinutes").value = "";
    status.style.color = "#9333ea";
    status.textContent = "Plan created: " + title;

    renderPlans();

    showToast("Plan \"" + title + "\" has been created!");
}

function showToast(message) {
    let toast = document.getElementById("toast");
    if (!toast) {
        toast = document.createElement("div");
        toast.id = "toast";
        toast.className = "toast";
        document.body.appendChild(toast);
    }
    toast.textContent = message;
    toast.classList.add("show");

    setTimeout(function () {
        toast.classList.remove("show");
    }, 2800);
}

document.getElementById("createPlanBtn").addEventListener("click", handleCreatePlan);

document.getElementById("logoutBtn").addEventListener("click", function () {
    localStorage.removeItem(CURRENT_USER_KEY);
    window.location.href = "index.html";
});

renderPlans();