import type { Category, Expense } from "./types";

export class ExpenseService {
  private readonly baseUrl = "http://localhost:8080";

  async addExpense(description: string, amount: number, category: Category): Promise<Expense> {
    const response = await fetch(`${this.baseUrl}/expenses`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ description, amount, category }),
    });

    if (!response.ok) {
      throw new Error("No se pudo crear el gasto.");
    }

    return response.json() as Promise<Expense>;
  }

  async getExpenses(category: Category | "all" = "all"): Promise<Expense[]> {
    const url = new URL(`${this.baseUrl}/expenses`);
    if (category !== "all") {
      url.searchParams.set("category", category);
    }

    const response = await fetch(url);
    if (!response.ok) {
      throw new Error("No se pudieron obtener los gastos.");
    }

    return response.json() as Promise<Expense[]>;
  }

  async removeExpense(id: number): Promise<void> {
    const response = await fetch(`${this.baseUrl}/expenses/${id}`, {
      method: "DELETE",
    });

    if (!response.ok) {
      throw new Error("No se pudo eliminar el gasto.");
    }
  }

  async getTotal(category: Category | "all" = "all"): Promise<number> {
    const url = new URL(`${this.baseUrl}/expenses/total`);
    if (category !== "all") {
      url.searchParams.set("category", category);
    }

    const response = await fetch(url);
    if (!response.ok) {
      throw new Error("No se pudo calcular el total.");
    }

    return response.json() as Promise<number>;
  }
}