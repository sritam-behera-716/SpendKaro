const logo = "/favicon.svg"

const links = [
  { label: 'Features', href: '#ledgers' },
  { label: 'Live demo', href: '#quick-entry' },
  { label: 'Privacy', href: '#privacy' },
];

export default function Footer() {
  return (
    <footer className="border-t border-light-outline-variant bg-light-surface">
      <div className="max-w-6xl mx-auto px-page-margin py-gutter-lg flex flex-col sm:flex-row items-center justify-between gap-gutter-md">
        <div className="flex items-center gap-gutter-sm">
          <img src={logo} alt="SpendKaro logo" className="w-6 h-6 object-contain" />
          <span className="font-label text-label-lg text-light-on-surface">SpendKaro</span>
          <span className="text-body-md text-light-on-surface-variant">· Calm personal finance</span>
        </div>
        <div className="flex items-center gap-gutter-lg">
          {links.map(({ label, href }) => (
            <a
              key={label}
              href={href}
              className="font-label text-label-sm text-light-on-surface-variant hover:text-light-on-surface"
            >
              {label}
            </a>
          ))}
        </div>
      </div>
    </footer>
  );
}
