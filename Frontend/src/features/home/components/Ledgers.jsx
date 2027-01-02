import LedgerCard from './LedgerCard';
import formatAmount from '../utils/formatAmount';

const panel = 'rounded bg-light-surface-container-low p-gutter-sm sm:p-gutter-md';
const tag =
  'px-gutter-sm py-gutter-xs rounded-full bg-light-surface-container-lowest border border-light-outline-variant font-label text-label-sm text-light-on-surface';
const caption = 'font-label text-label-sm text-light-on-surface-variant';

export default function Ledgers({ totals }) {
  return (
    <section
      id="ledgers"
      className="bg-light-surface-container-low border-y border-light-outline-variant py-gutter-xl sm:py-section"
    >
      <div className="max-w-6xl mx-auto px-gutter-md sm:px-page-margin flex flex-col gap-gutter-lg sm:gap-gutter-xl">
        <div className="max-w-2xl flex flex-col gap-gutter-sm">
          <h2 className="font-headline text-headline-lg-mobile sm:text-headline-lg text-light-on-surface text-balance">
            Four ledgers, one clear balance.
          </h2>
          <p className="text-body-md sm:text-body-lg text-light-on-surface-variant text-pretty">
            Most trackers blur personal spending with money you fronted for friends. SpendKaro keeps every category
            distinct so your true balance is never distorted.
          </p>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-12 gap-gutter-md sm:gap-gutter-lg items-stretch">
          <LedgerCard
            title="Incomes"
            description="Log salaries, freelance payouts, and reimbursements with source tags to see real monthly cashflow."
            icon="account_balance_wallet"
            color="text-income"
            className="md:col-span-7"
            descriptionClassName="max-w-md"
          >
            <div className={`${panel} flex flex-wrap items-center justify-between gap-gutter-md`}>
              <div>
                <span className={`${caption} block`}>December inflows</span>
                <span className="font-mono text-title-lg sm:text-mono-lg tabular-nums text-income">+{formatAmount(totals.income)}  </span>
              </div>
              <div className="flex items-center gap-gutter-sm">
                <span className={tag}>Salary</span>
                <span className={tag}>Freelance</span>
              </div>
            </div>
          </LedgerCard>

          <LedgerCard
            title="Expenses"
            description="Capture daily spends in seconds and spot recurring leaks early."
            icon="receipt_long"
            color="text-light-error"
            className="md:col-span-5"
          >
            <div className={`${panel} flex flex-col gap-gutter-sm`}>
              <div className="flex flex-wrap items-center justify-between gap-gutter-xs">
                <span className={caption}>Monthly food cap</span>
                <span className="font-mono text-mono-md tabular-nums text-light-on-surface">₹5,400 / ₹8,000</span>
              </div>
              <div className="w-full h-2 rounded-full bg-light-surface-container-highest overflow-hidden">
                <div className="h-full w-2/3 rounded-full bg-light-primary" />
              </div>
            </div>
          </LedgerCard>

          <LedgerCard
            title="Lends"
            description="Track who owes you, attach due dates, and settle partial repayments cleanly."
            icon="arrow_outward"
            color="text-light-primary"
            className="md:col-span-5"
          >
            <footer className="pt-gutter-sm border-t border-light-outline-variant flex flex-wrap items-center justify-between gap-gutter-sm">
              <span className="font-mono text-mono-md tabular-nums text-light-primary">{formatAmount(totals.lent)} pending </span>
              <span className="px-gutter-sm py-gutter-xs rounded-full bg-light-secondary-container text-light-on-secondary-container font-label text-label-sm">
                3 friends
              </span>
            </footer>
          </LedgerCard>

          <LedgerCard
            title="Borrows"
            description="Never forget a split bill or short-term loan. Keep upcoming paybacks visible until settled."
            icon="handshake"
            color="text-warning"
            className="md:col-span-7"
            descriptionClassName="max-w-md"
          >
            <div className={`${panel} flex flex-wrap items-center justify-between gap-gutter-md`}>
              <div>
                <span className={`${caption} block`}>Active borrows</span>
                <span className="font-mono text-title-lg sm:text-mono-lg tabular-nums text-warning">{formatAmount(totals.borrowed)}</span>
              </div>
              <span className={caption}>2 entries due before 31 Dec</span>
            </div>
          </LedgerCard>
        </div>
      </div>
    </section>
  );
}