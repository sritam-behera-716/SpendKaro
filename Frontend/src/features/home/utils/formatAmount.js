export default function formatAmount(value, decimals = 2) {
  return `₹${Math.abs(value).toLocaleString('en-IN', {
    minimumFractionDigits: decimals,
    maximumFractionDigits: 2,
  })}`;
}