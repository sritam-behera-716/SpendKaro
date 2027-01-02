import Button from '../../../shared/components/Button';

export default function CtaBand() {
  return (
    <section id="privacy" className="max-w-6xl mx-auto px-page-margin pb-section">
      <div className="rounded-lg bg-light-surface-container-low border border-light-outline-variant p-gutter-xl flex flex-col md:flex-row items-start md:items-center justify-between gap-gutter-lg">
        <div className="max-w-xl flex flex-col gap-gutter-xs">
          <h2 className="font-headline text-headline-md text-light-on-surface text-balance">
            Know where your money went before the month ends.
          </h2>
          <p className="text-body-md text-light-on-surface-variant text-balance">
            Private by default. Your records stay yours and export cleanly to PDF anytime.
          </p>
        </div>
        <Button href="#top" className="px-gutter-lg min-h-11 shrink-0">
          Create free account
        </Button>
      </div>
    </section>
  );
}
