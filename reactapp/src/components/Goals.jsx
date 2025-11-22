import React, { useEffect, useState } from "react";
import API from "../api"; // ✅ use our axios wrapper
import "./Goals.css";

export const Goals = () => {
  const [goals, setGoals] = useState([]);
  const [form, setForm] = useState({ goalName: "", targetAmount: "", targetDate: "" });

  useEffect(() => { fetchGoals(); }, []);

  const fetchGoals = async () => {
    try {
      const res = await API.get("/goals"); // ✅ auto adds token
      setGoals(res.data);
    } catch (err) {
      console.error("Error fetching goals:", err);
    }
  };

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await API.post("/goals", form);
      setForm({ goalName: "", targetAmount: "", targetDate: "" });
      fetchGoals();
    } catch (err) {
      console.error("Error adding goal:", err);
    }
  };

  return (
    <div className="goals-container">
      <h2 className="page-title"  style={{paddingTop:"10px",color:"white",fontWeight:"bolder",fontSize: "35px"}}>Financial Goals</h2>

      <form className="form" onSubmit={handleSubmit}>
        <input type="text" name="goalName" placeholder="Goal Name"
          value={form.goalName} onChange={handleChange} required />
        <input type="number" name="targetAmount" placeholder="Target Amount"
          value={form.targetAmount} onChange={handleChange} required />
        <input type="date" name="targetDate"
          value={form.targetDate} onChange={handleChange} required />
        <button type="submit">Add</button>
      </form>

      <ul className="goal-list">
        {goals.map((g) => (
          <li key={g.id}>
            <strong>{g.goalName}</strong> → Target: ₹{g.targetAmount} by {g.targetDate}
          </li>
        ))}
      </ul>
    </div>
  );
};
