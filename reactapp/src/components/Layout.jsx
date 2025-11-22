import React from "react";
import { NavLink, Outlet, useNavigate } from "react-router-dom";

export const Layout = () => {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <div className="app-container">
      {/* Navbar */}
      <nav className="navbar">
        <h1 className="logo">Personal Budget Tracker</h1>
        <ul className="nav-links">
          <li>
            <NavLink to="/dashboard" className={({ isActive }) => (isActive ? "active-link" : "")}>
              Dashboard
            </NavLink>
          </li>
          <li>
            <NavLink to="/transactions" className={({ isActive }) => (isActive ? "active-link" : "")}>
              Transactions
            </NavLink>
          </li>
          <li>
            <NavLink to="/budgets" className={({ isActive }) => (isActive ? "active-link" : "")}>
              Budgets
            </NavLink>
          </li>
          <li>
            <NavLink to="/goals" className={({ isActive }) => (isActive ? "active-link" : "")}>
              Goals
            </NavLink>
            
          </li>
          <li>
            <NavLink to="/profile" className={({ isActive }) => (isActive ? "active-link" : "")}>
              Profile
            </NavLink>
          </li>
          
          <li
            onClick={handleLogout}
            className="logout"
            
          >
            Logout
          </li>
        </ul>
      </nav>

      {/* Main Content */}
      <main className="main-content">
        <Outlet /> {/* This will render the child route (Dashboard, Transactions, etc.) */}
      </main>

      {/* Footer */}
      <footer className="footer">
        <p>© {new Date().getFullYear()} Personal Budget Tracker. All rights reserved.</p>
      </footer>
    </div>
  );
};
