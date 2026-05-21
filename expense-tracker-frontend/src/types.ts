export type Category = "FOOD" | "TRANSPORT" | "ENTERTAINMENT" | "OTHER";

export interface Expense {
  id: number;
  description: string;
  amount: number;
  category: Category;
}