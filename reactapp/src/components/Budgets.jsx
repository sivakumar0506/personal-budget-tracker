import React, { useEffect, useState } from "react";
import API from "../api"; // ✅ use our axios wrapper
import "./Budgets.css";

export const Budgets = () => {
  const [budgets, setBudgets] = useState([]);
  const [form, setForm] = useState({ budgetName: "", totalAmount: "", period: "MONTHLY" });

  useEffect(() => { fetchBudgets(); }, []);

  const fetchBudgets = async () => {
    try {
      const res = await API.get("/budgets"); // ✅ auto adds token
      setBudgets(res.data);
    } catch (err) {
      console.error("Error fetching budgets:", err);
    }
  };

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await API.post("/budgets", form);
      setForm({ budgetName: "", totalAmount: "", period: "MONTHLY" });
      fetchBudgets();
    } catch (err) {
      console.error("Error adding budget:", err);
    }
  };

  return (
    <div className="budgets-container">
      <h2 className="page-title"  style={{paddingTop:"10px",color:"white",fontWeight:"bolder",fontSize: "35px"}}>Budgets</h2>

      <form className="form" onSubmit={handleSubmit}>
        <input type="text" name="budgetName" placeholder="Budget Name"
          value={form.budgetName} onChange={handleChange} required />
        <input type="number" name="totalAmount" placeholder="Total Amount"
          value={form.totalAmount} onChange={handleChange} required />
        <select name="period" value={form.period} onChange={handleChange}>
          <option value="MONTHLY">Monthly</option>
          <option value="WEEKLY">Weekly</option>
          <option value="YEARLY">Yearly</option>
        </select>
        <button type="submit">Add</button>
      </form>

      <ul className="budget-list">
        {budgets.map((b) => (
          <li key={b.id}>
            <strong>{b.budgetName}</strong> → ₹{b.totalAmount} ({b.period})
          </li>
        ))}
      </ul>
    </div>
  );
};
