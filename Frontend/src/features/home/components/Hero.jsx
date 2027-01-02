import Button from '../../../shared/components/Button';
import Icon from '../../../shared/components/Icon';
import LedgerPreview from './LedgerPreview';

const perks = [
  { icon: 'lock', label: 'No bank credentials needed' },
  { icon: 'download', label: 'Export PDF anytime' },
];

export default function Hero({ entries, totals }) {
  return (
    <section className="max-w-6xl mx-auto px-page-margin py-section">
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-gutter-xl items-center">
        <div className="lg:col-span-6 flex flex-col items-start gap-gutter-lg">
          <h1 className="font-display text-display-lg-mobile md:text-display-lg text-light-on-surface text-balance">
            Every rupee accounted for.
          </h1>

          <p className="font-body text-body-lg text-light-on-surface-variant max-w-prose text-pretty">
            Record daily expenses, monthly income, and money lent or borrowed with friends in one calm, searchable
            ledger—without linking a bank account.
          </p>

          <div className="flex flex-wrap items-center gap-gutter-md">
            <Button href="#quick-entry" className="gap-gutter-sm px-gutter-lg min-h-11">
              <Icon name="add" className="text-[18px]" />
              <span>Start tracking free</span>
            </Button>
            <Button href="#ledgers" variant="secondary" className="px-gutter-lg min-h-11">
              See how it works
            </Button>
          </div>

          <div className="flex flex-wrap items-center gap-gutter-lg pt-gutter-xs text-light-on-surface-variant">
            {perks.map(({ icon, label }) => (
              <span key={icon} className="inline-flex items-center gap-gutter-xs">
                <Icon name={icon} className="text-[16px] text-light-primary" />
                <span className="font-label text-label-sm">{label}</span>
              </span>
            ))}
          </div>
        </div>

        <div className="lg:col-span-6">
          <LedgerPreview entries={entries} totals={totals} />
        </div>
      </div>
    </section>
  );
}
