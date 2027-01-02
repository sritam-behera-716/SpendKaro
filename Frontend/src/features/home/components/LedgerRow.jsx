import { motion } from 'framer-motion';
import Icon from '../../../shared/components/Icon';
import { entryTypes } from '../data/ledger';

export default function LedgerRow({ type, title, meta, amount }) {
  const { icon, color } = entryTypes[type];

  return (
    <motion.li
      initial={{ opacity: 0, y: -8 }}
      animate={{ opacity: 1, y: 0, transition: { duration: 0.24, ease: [0.2, 0, 0, 1] } }}
      exit={{ opacity: 0, transition: { duration: 0.16, ease: [0.3, 0, 1, 1] } }}
      className="py-gutter-sm flex items-center justify-between gap-gutter-md"
    >
      <div className="flex items-center gap-gutter-sm">
        <span
          className={`w-9 h-9 rounded-full bg-light-surface-container-low ${color} inline-flex items-center justify-center shrink-0`}
        >
          <Icon name={icon} className="text-[18px]" />
        </span>
        <div>
          <p className="font-label text-label-lg text-light-on-surface">{title}</p>
          <p className="text-body-md text-light-on-surface-variant">{meta}</p>
        </div>
      </div>
      <span className={`font-mono text-mono-md tabular-nums ${color}`}>{amount}</span>
    </motion.li>
  );
}
