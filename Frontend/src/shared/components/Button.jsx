const base =
  'inline-flex items-center justify-center py-gutter-sm rounded font-label text-label-lg transition-colors duration-state-change ease-state-change focus-visible:outline focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-light-primary';

const variants = {
  primary: 'bg-light-primary text-light-on-primary hover:bg-light-primary-container',
  secondary:
    'border border-light-outline-variant bg-light-surface-container-lowest text-light-primary hover:bg-light-surface-container-low',
};

export default function Button({ href, variant = 'primary', className, children, ...props }) {
  const Tag = href ? 'a' : 'button';

  return (
    <Tag href={href} className={`${base} ${variants[variant]} ${className}`} {...props}>
      {children}
    </Tag>
  );
}
