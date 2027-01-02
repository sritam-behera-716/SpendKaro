import Icon from '../../../shared/components/Icon';

export default function LedgerCard({ title, description, icon, color, className, descriptionClassName = '', children }) {
  return (
    <article
      className={`${className} h-full rounded-md bg-light-surface-container-lowest border border-light-outline-variant p-gutter-lg flex flex-col justify-between gap-gutter-lg`}
    >
      <div className="flex items-start justify-between gap-gutter-md">
        <div className="flex flex-col gap-gutter-xs">
          <h3 className="font-headline text-title-lg text-light-on-surface">{title}</h3>
          <p className={`text-body-md text-light-on-surface-variant ${descriptionClassName}`}>{description}</p>
        </div>
        <span
          className={`w-10 h-10 rounded-full bg-light-surface-container-low ${color} inline-flex items-center justify-center shrink-0`}
        >
          <Icon name={icon} className="text-[20px]" />
        </span>
      </div>
      {children}
    </article>
  );
}
