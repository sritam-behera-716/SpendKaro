import { useState } from 'react';
import { entryTypes, initialEntries, initialTotals } from '../data/ledger';
import formatAmount from '../utils/formatAmount';

export default function useLedger() {
  const [entries, setEntries] = useState(initialEntries);
  const [totals, setTotals] = useState(initialTotals);

  const addEntry = ({ type, title, amount }) => {
    const { label, prefix } = entryTypes[type];

    setEntries((current) => [
      { id: Date.now(), type, title, meta: `${label} · Just now`, amount: `${prefix}${formatAmount(amount)}` },
      ...current,
    ]);
    setTotals((current) => ({ ...current, [type]: current[type] + amount }));
  };

  return { entries, totals, addEntry };
}