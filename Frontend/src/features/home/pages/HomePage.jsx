import Navbar from "../../../shared/layout/Navbar";
import Footer from "../../../shared/layout/Footer";
import Hero from "../components/Hero";
import Ledgers from "../components/Ledgers";
import QuickEntry from "../components/QuickEntry";
import CtaBand from "../components/CtaBand";
import useLedger from "../hooks/useLedger";

export default function HomePage() {
  const { entries, totals, addEntry } = useLedger();

  return (
    <div className="min-h-screen flex flex-col">
      <Navbar />
      <main id="top" className="flex-1">
        <Hero entries={entries} totals={totals} />
        <Ledgers totals={totals} />
        <QuickEntry onAdd={addEntry} />
        <CtaBand />
      </main>
      <Footer />
    </div>
  );
}
