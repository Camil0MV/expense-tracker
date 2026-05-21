import "./style.css";
import { ExpenseService } from "./expenseService";
import type { Category } from "./types";

const service = new ExpenseService();

const categoryLabels: Record<Category, string> = {
    FOOD: "Comida",
    TRANSPORT: "Transporte",
    ENTERTAINMENT: "Entretenimiento",
    OTHER: "Otro",
};

const form = document.querySelector<HTMLFormElement>('#expense-form')!;
const descInput = document.querySelector<HTMLInputElement>('#description')!;
const amountInput = document.querySelector<HTMLInputElement>('#amount')!;
const categorySelect = document.querySelector<HTMLSelectElement>('#category')!;
const filterSelect = document.querySelector<HTMLSelectElement>('#filter-category')!;
const expenseList = document.querySelector<HTMLUListElement>('#expense-list')!;
const totalDisplay = document.querySelector<HTMLSpanElement>('#total-amount')!;

form.addEventListener('submit', (e) => {
    e.preventDefault();

    const description = descInput.value.trim();
    const amount = parseFloat(amountInput.value);
    const category = categorySelect.value as Category;

    if (description && !isNaN(amount) && amount > 0) {
        service.addExpense(description, amount, category)
            .then(() => render())
            .then(() => {
                form.reset();
                descInput.focus();
            })
            .catch((error) => console.error(error));
    }
});

filterSelect.addEventListener('change', () => {
    render().catch((error) => console.error(error));
});

expenseList.addEventListener('click', (e) => {
    const target = e.target as HTMLElement;
    if (target.classList.contains('btn-delete')) {
        const id = Number(target.dataset.id);
        service.removeExpense(id)
            .then(() => render())
            .catch((error) => console.error(error));
    }
});

async function render() {
    const filter = filterSelect.value as Category | 'all';
    const [expenses, total] = await Promise.all([
        service.getExpenses(filter),
        service.getTotal(filter),
    ]);
    expenseList.innerHTML = '';

    if (expenses.length === 0) {
        expenseList.innerHTML = '<li class="empty">No hay gastos registrados.</li>';
    } else {
        expenses.forEach((expense) => {
            const li = document.createElement('li');
            li.className = 'expense-item';
            li.innerHTML = `
                <div class="expense-info">
                    <span class="expense-description">${expense.description}</span>
                    <span class="expense-category">${categoryLabels[expense.category]}</span>
                </div>
                
                <div class="expense-right">
                <strong>$${expense.amount.toFixed(2)}</strong>
                <button class="btn-delete" data-id="${expense.id}">x</button>
                </div>
            `;
            expenseList.appendChild(li);
        });
    }

    totalDisplay.textContent = `$${total.toFixed(2)}`;
}

render().catch((error) => console.error(error));