import Icon from '../../../shared/components/Icon';
import QuickEntryForm from './QuickEntryForm';

const points = [
  {
    icon: 'bolt',
    title: 'Under 5 seconds per entry',
    text: 'Pick a type, enter the amount, and move on with your day.',
  },
  {
    icon: 'check_circle',
    title: 'One-tap settlements',
    text: 'Mark a lend or borrow settled and keep your net balance accurate.',
  },
];

export default function QuickEntry({ onAdd }) {
  return (
    <section id="quick-entry" className="max-w-6xl mx-auto px-page-margin py-section">
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-gutter-xl items-center">
        <div className="lg:col-span-6">
          <QuickEntryForm onAdd={onAdd} />
        </div>

        <div className="lg:col-span-6 flex flex-col gap-gutter-lg">
          <h2 className="font-headline text-headline-lg text-light-on-surface text-balance">
            Built for the way money actually moves.
          </h2>
          <p className="text-body-lg text-light-on-surface-variant text-pretty">
            Paying for a group dinner or splitting cab fare shouldn't inflate your monthly food budget. SpendKaro lets
            you log the spend, tag the lend, and settle it when you're paid back.
          </p>

          <ul className="flex flex-col gap-gutter-md">
            {points.map(({ icon, title, text }) => (
              <li key={icon} className="flex items-start gap-gutter-sm">
                <Icon name={icon} className="text-[20px] text-light-primary mt-0.5 shrink-0" />
                <div>
                  <p className="font-body text-title-md text-light-on-surface">{title}</p>
                  <p className="text-body-md text-light-on-surface-variant">{text}</p>
                </div>
              </li>
            ))}
          </ul>
        </div>
      </div>
    </section>
  );
}
