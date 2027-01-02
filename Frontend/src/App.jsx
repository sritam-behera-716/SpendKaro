import { MotionConfig } from "framer-motion";
import AppRoute from "./routes/AppRoute";

export default function App() {
  return (
    <MotionConfig reducedMotion="user">
      <AppRoute />
    </MotionConfig>
  );
}