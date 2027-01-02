import Button from '../components/Button';

const logo = "/favicon.svg"

const links = [
  { label: 'Features', href: '#ledgers' },
  { label: 'How it works', href: '#quick-entry' },
  { label: 'Privacy', href: '#privacy' },
];

export default function Navbar() {
  return (
    <header className="sticky top-0 z-30 bg-light-surface border-b border-light-outline-variant">
      <div className="max-w-6xl mx-auto px-gutter-md sm:px-page-margin h-14 sm:h-16 flex items-center justify-between gap-gutter-sm sm:gap-gutter-lg">
        <a
          href="#top"
          className="inline-flex items-center gap-gutter-xs sm:gap-gutter-sm focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-light-primary rounded"
        >
          <img src={logo} alt="SpendKaro logo" className="w-7 h-7 sm:w-8 sm:h-8 object-contain" />
          <span className="font-headline text-title-md max-sm:text-body-lg max-sm:font-semibold text-light-on-surface">
            SpendKaro
          </span>
        </a>

        <nav aria-label="Primary" className="hidden md:flex items-center gap-gutter-xl">
          {links.map(({ label, href }) => (
            <a
              key={label}
              href={href}
              className="font-label text-label-lg text-light-on-surface-variant hover:text-light-on-surface transition-colors duration-state-change ease-state-change"
            >
              {label}
            </a>
          ))}
        </nav>

        <div className="flex items-center gap-gutter-xs sm:gap-gutter-sm">
          <Button
            href="#quick-entry"
            variant="secondary"
            className="px-gutter-sm sm:px-gutter-md min-h-[32px] sm:min-h-10 max-sm:py-gutter-xs max-sm:text-label-sm whitespace-nowrap"
          >
            Sign in
          </Button>
          <Button
            href="#quick-entry"
            className="px-gutter-sm sm:px-gutter-lg min-h-[32px] sm:min-h-10 max-sm:py-gutter-xs max-sm:text-label-sm whitespace-nowrap"
          >
            Start tracking
          </Button>
        </div>
      </div>
    </header>
  );
}