import { BrowserRouter, Routes, Route } from "react-router";
import HomePage from "../features/home/pages/HomePage";

const AppRoute = () => {
  return (
    <BrowserRouter>
      <Routes>
        <Route index element={<HomePage />} />
      </Routes>
    </BrowserRouter>
  );
};

export default AppRoute;
