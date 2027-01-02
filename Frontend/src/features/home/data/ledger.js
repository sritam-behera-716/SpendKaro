export const entryTypes = {
  income: { label: 'Income', icon: 'south_west', color: 'text-income', prefix: '+' },
  expense: { label: 'Expense', icon: 'shopping_bag', color: 'text-light-error', prefix: '-' },
  lent: { label: 'Lent', icon: 'arrow_outward', color: 'text-light-primary', prefix: '' },
  borrowed: { label: 'Borrowed', icon: 'handshake', color: 'text-warning', prefix: '' },
};

export const initialEntries = [
  { id: 1, type: 'income', title: 'Freelance UI Retainer', meta: 'Income · 22 Dec 2026', amount: '+₹45,000.00' },
  { id: 2, type: 'expense', title: 'Weekly Groceries', meta: 'Expense · Today', amount: '-₹1,240.00' },
  { id: 3, type: 'lent', title: 'Concert Tickets — Rohan', meta: 'Lent · Due 28 Dec', amount: '₹2,400.00' },
  { id: 4, type: 'borrowed', title: 'Cab Split — Priya', meta: 'Borrowed · 20 Dec 2026', amount: '₹850.00' },
];

export const initialTotals = { income: 64500, expense: 26080, lent: 4200, borrowed: 1850 };

export const summary = [
  { type: 'income', label: 'Income' },
  { type: 'expense', label: 'Expenses' },
  { type: 'lent', label: 'Lent' },
  { type: 'borrowed', label: 'Borrowed' },
];