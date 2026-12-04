const API = "/api/expenses";
const fields = ["title", "amount", "category", "expenseDate", "notes"];
const form = document.getElementById("expenseForm");
const saveButton = form.querySelector("button[type=submit]");
let editingId = null;   // null = adding, number = editing

let allExpenses = [];

async function loadExpenses() {
    const response = await fetch(API);
    allExpenses = await response.json();
    showExpenses();
}

function showExpenses() {
    const text = document.getElementById("search").value.toLowerCase();
    const category = document.getElementById("filterCategory").value;

    // keep only rows matching both conditions
    const expenses = allExpenses.filter(e =>
        e.title.toLowerCase().includes(text) &&
        (category === "" || e.category === category)
    );

    const rows = document.getElementById("rows");
    rows.innerHTML = "";

    expenses.forEach(e => {
        const tr = rows.insertRow();
        fields.forEach(name => {
            tr.insertCell().textContent = e[name] ?? "";
        });

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.onclick = () => startEdit(e);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.onclick = () => deleteExpense(e);

        tr.insertCell().append(editButton, " ", deleteButton);
    });

    const total = expenses.reduce((sum, e) => sum + Number(e.amount), 0);
    document.getElementById("total").textContent = total.toFixed(2);
}

// copy the row's values into the form
function startEdit(expense) {
    fields.forEach(name => {
        document.getElementById(name).value = expense[name] ?? "";
    });
    editingId = expense.id;
    saveButton.textContent = "Update Expense";
}

// runs on Cancel and on form.reset()
form.addEventListener("reset", () => {
    editingId = null;
    saveButton.textContent = "Add Expense";
});

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const expense = {};
    fields.forEach(name => {
        expense[name] = document.getElementById(name).value;
    });

    const url = editingId ? `${API}/${editingId}` : API;
    const method = editingId ? "PUT" : "POST";

    const response = await fetch(url, {
        method: method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(expense)
    });

    if (!response.ok) {
        alert("Could not save. Check the Eclipse console.");
        return;
    }

    form.reset();
    loadExpenses();
});
async function deleteExpense(expense) {
    if (!confirm(`Delete "${expense.title}"?`)) return;   // Cancel stops here

    const response = await fetch(`${API}/${expense.id}`, { method: "DELETE" });

    if (!response.ok) {
        alert("Could not delete. Check the Eclipse console.");
        return;
    }

    if (editingId === expense.id) form.reset();   // clear form if editing this one
    loadExpenses();
}
document.getElementById("search").addEventListener("input", showExpenses);
document.getElementById("filterCategory").addEventListener("change", showExpenses);
loadExpenses();