import { useState } from 'react';
import { AnimatePresence } from 'framer-motion';
import Icon from '../../../shared/components/Icon';
import LedgerRow from './LedgerRow';
import { entryTypes, summary } from '../data/ledger';
import formatAmount from '../utils/formatAmount';

const filters = [
  { value: 'all', label: 'All' },
  { value: 'income', label: 'Income' },
  { value: 'expense', label: 'Expense' },
  { value: 'lent', label: 'Lent' },
  { value: 'borrowed', label: 'Borrowed' },
];

const chipBase =
  'inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs min-h-[32px] rounded-full font-label text-label-sm transition-colors duration-state-change ease-state-change';
const chipSelected = 'bg-light-secondary-container text-light-on-secondary-container';
const chipIdle =
  'border border-light-outline-variant bg-light-surface-container-lowest text-light-on-surface hover:bg-light-surface-container-low';

export default function LedgerPreview({ entries, totals }) {
  const [filter, setFilter] = useState('all');
  const visible = entries.filter((entry) => filter === 'all' || entry.type === filter);
  const balance = totals.income - totals.expense;
  const owed = totals.lent - totals.borrowed;

  return (
    <article className="rounded-md bg-light-surface-container-lowest border border-light-outline-variant p-gutter-lg flex flex-col gap-gutter-lg shadow-[0_12px_32px_-8px_rgba(96,58,220,0.14)]">
      <header className="flex flex-wrap items-start justify-between gap-gutter-md">
        <div>
          <span className="font-label text-label-sm text-light-on-surface-variant">December 2026 · Net balance</span>
          <p className="font-mono text-mono-lg tabular-nums text-light-on-surface mt-gutter-xs">
            {balance < 0 ? '-' : '+'}
            {formatAmount(balance)}
          </p>
        </div>
        <span className="inline-flex items-center gap-gutter-xs px-gutter-sm py-gutter-xs rounded-full bg-light-surface-container-low text-light-primary">
          <Icon name="trending_up" className="text-[16px]!" />
          <span className="font-label text-label-sm">
            {formatAmount(owed, 0)} {owed < 0 ? 'net you owe' : 'net owed to you'}
          </span>
        </span>
      </header>

      <div className="grid grid-cols-2 sm:grid-cols-4 gap-gutter-sm">
        {summary.map(({ type, label }) => (
          <div key={type} className="rounded bg-light-surface-container-low p-gutter-sm">
            <span className="font-label text-label-sm text-light-on-surface-variant block">{label}</span>
            <span className={`font-mono text-mono-md tabular-nums ${entryTypes[type].color}`}>
              {formatAmount(totals[type], 0)}
            </span>
          </div>
        ))}
      </div>

      <div className="flex flex-wrap items-center gap-gutter-sm" role="group" aria-label="Filter preview entries">
        {filters.map(({ value, label }) => (
          <button
            key={value}
            type="button"
            aria-pressed={filter === value}
            onClick={() => setFilter(value)}
            className={`${chipBase} ${filter === value ? chipSelected : chipIdle}`}
          >
            {label}
          </button>
        ))}
      </div>

      <ul className="divide-y divide-light-outline-variant border-t border-light-outline-variant">
        <AnimatePresence initial={false}>
          {visible.map((entry) => (
            <LedgerRow key={entry.id} {...entry} />
          ))}
        </AnimatePresence>
      </ul>
    </article>
  );
}