import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/Navbar";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Packages from "./pages/Packages";
import Booking from "./pages/Booking";
import Payment from "./pages/Payment";
import Gallery from "./pages/Gallery";

import "./App.css";

function App() {
  return (
    <BrowserRouter>
      <Navbar />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/packages" element={<Packages />} />
        <Route path="/booking" element={<Booking />} />
        <Route path="/payment" element={<Payment />} />
        <Route path="/gallery" element={<Gallery />} />
      </Routes>

      <footer className="footer">
        ©24071A05D9 Tourism Management Website
      </footer>
    </BrowserRouter>
  );
}

export default App;