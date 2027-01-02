import { useState } from 'react';
import Button from '../../../shared/components/Button';
import { entryTypes } from '../data/ledger';

const typeOrder = ['expense', 'income', 'lent', 'borrowed'];

const typeBase = 'px-gutter-md py-gutter-xs rounded-full font-label text-label-sm';
const typeSelected = 'bg-light-secondary-container text-light-on-secondary-container';
const typeIdle =
  'border border-light-outline-variant bg-light-surface-container-lowest text-light-on-surface hover:bg-light-surface-container-low';

const inputClass =
  'w-full rounded border border-light-outline-variant bg-light-surface-container-lowest px-gutter-md py-gutter-sm text-light-on-surface placeholder:text-light-on-surface-variant focus:border-light-primary focus:ring-1 focus:ring-light-primary transition-colors duration-state-change';

const defaultFeedback = { text: 'Adds directly to the preview ledger above.', color: 'text-light-on-surface-variant' };

export default function QuickEntryForm({ onAdd }) {
  const [type, setType] = useState('expense');
  const [title, setTitle] = useState('Coffee with Meera');
  const [amount, setAmount] = useState('320');
  const [feedback, setFeedback] = useState(defaultFeedback);

  const handleSubmit = (event) => {
    event.preventDefault();
    const name = title.trim() || 'New entry';
    const value = parseFloat(amount);

    if (Number.isNaN(value) || value <= 0) {
      setFeedback({ text: 'Enter an amount greater than 0.', color: 'text-light-error' });
      return;
    }

    onAdd({ type, title: name, amount: value });
    setFeedback({ text: `Added "${name}" to the live preview above.`, color: 'text-income' });
    setTitle('');
    setAmount('');
  };

  return (
    <form
      onSubmit={handleSubmit}
      className="rounded-md bg-light-surface-container-lowest border border-light-outline-variant p-gutter-lg flex flex-col gap-gutter-md shadow-[0_12px_32px_-8px_rgba(96,58,220,0.10)]"
    >
      <div className="flex items-center justify-between">
        <h3 className="font-headline text-title-lg text-light-on-surface">Try logging an entry</h3>
        <span className="font-label text-label-sm text-light-on-surface-variant">Interactive preview</span>
      </div>

      <div className="flex flex-wrap gap-gutter-xs" role="group" aria-label="Entry type">
        {typeOrder.map((value) => (
          <button
            key={value}
            type="button"
            aria-pressed={type === value}
            onClick={() => setType(value)}
            className={`${typeBase} ${type === value ? typeSelected : typeIdle}`}
          >
            {entryTypes[value].label}
          </button>
        ))}
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 gap-gutter-md">
        <label className="flex flex-col gap-gutter-xs">
          <span className="font-label text-label-sm text-light-on-surface">Title or person</span>
          <input
            type="text"
            value={title}
            onChange={(event) => setTitle(event.target.value)}
            placeholder="e.g., Coffee with Meera"
            className={`${inputClass} text-body-md`}
          />
        </label>

        <label className="flex flex-col gap-gutter-xs">
          <span className="font-label text-label-sm text-light-on-surface">Amount (₹)</span>
          <input
            type="number"
            min="1"
            step="1"
            value={amount}
            onChange={(event) => setAmount(event.target.value)}
            placeholder="0.00"
            className={`${inputClass} font-mono text-mono-md`}
          />
        </label>
      </div>

      <div className="flex items-center justify-between gap-gutter-md pt-gutter-xs">
        <p className={`text-body-md ${feedback.color}`}>{feedback.text}</p>
        <Button type="submit" className="px-gutter-lg min-h-10 shrink-0">
          Record entry
        </Button>
      </div>
    </form>
  );
}
