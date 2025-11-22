import React, { useEffect, useState } from "react";
import axios from "axios";
import "./Dashboard.css";
import { Link } from "react-router-dom";
export const Dashboard = () => {


  const [summary, setSummary] = useState({
    totalIncome: 0,
    totalExpenses: 0,
    remainingBudget: 0,
    savingsPercent: 0,
    expensesByCategory: {}, // ✅ new
  });

  const [transactions, setTransactions] = useState([]);
  const [budget, setBudget] = useState({ spent: 0, limit: 0 });

  useEffect(() => {
    fetchSummary();
    fetchTransactions();
    fetchBudget();
  }, []);

  const fetchSummary = async () => {
    try {
      const token = localStorage.getItem("token");
      const res = await axios.get("http://localhost:8080/api/analytics/summary", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setSummary(res.data);
    } catch (err) {
      console.error("Error fetching summary:", err);
    }
  };

  const fetchTransactions = async () => {
    try {
      const token = localStorage.getItem("token");
      const res = await axios.get("http://localhost:8080/api/transactions?limit=5", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setTransactions(res.data);
    } catch (err) {
      console.error("Error fetching transactions:", err);
    }
  };

  const fetchBudget = async () => {
    try {
      const token = localStorage.getItem("token");
      const res = await axios.get("http://localhost:8080/api/budgets", {
        headers: { Authorization: `Bearer ${token}` },
      });

      if (res.data.length > 0) {
        const activeBudget = res.data[0];
        setBudget({
          spent: activeBudget.spentAmount || 0,
          limit: activeBudget.totalAmount || 0,
        });
      }
    } catch (err) {
      console.error("Error fetching budget:", err);
    }
  };

  // ✅ Transform expensesByCategory into array for recharts
  const expenseData = Object.entries(summary.expensesByCategory || {}).map(
    ([key, val]) => ({ name: key, value: val })
  );

  return (
    <div className="dashboard-container">
      

      {/* Summary Cards */}
      <h1 className="dashboard-h1">Dashboard</h1>
      <div className="cards">
        <div className="card green">
          <p>Total Income</p>
          <h2>₹{summary.totalIncome}</h2>
        </div>
        <div className="card red">
          <p>Total Expenses</p>
          <h2>₹{summary.totalExpenses}</h2>
        </div>
        <div className="card blue">
          <p>Remaining Budget</p>
          <h2>₹{summary.remainingBudget}</h2>
        </div>
        <div className="card purple">
          <p>Savings</p>
          <h2>{summary.savingsPercent.toFixed(2)}%</h2>
        </div>
      </div>

      {/* Content */}
      <div className="content">
        {/* Transactions */}
        <div className="transactions">
          <h3>Recent Transactions</h3>
          <table>
            <thead>
              <tr>
                <th>Date</th>
                <th>Title</th>
                <th>Amount</th>
              </tr>
            </thead>
            <tbody>
              {transactions.map((t) => (
                <tr key={t.id}>
                  <td>{t.transactionDate}</td>
                  <td>{t.description}</td>
                  
                  <td className={t.transactionType === "EXPENSE" ? "red" : "green"}>
                  {t.transactionType === "EXPENSE" ? "- " : "+ "}₹{t.amount}
                </td>
                </tr>
              ))}
            </tbody>
          </table>
          <Link className="btn-transaction" to="/transactions" style={{textDecoration:"none"}}>View All Transactions</Link>
        </div>

        {/* Budget + Pie Chart */}
        <div className="budget">
          <h3>Budget Overview</h3>
          <p>Food</p>
          <div className="progress-bar">
            <div
              className="progress"
              style={{
                width: budget.limit > 0 ? `${(budget.spent / budget.limit) * 100}%` : "0%",
              }}
            ></div>
          </div>
          <p className="small-text">
            ₹{budget.spent} of ₹{budget.limit}
          </p>

          <h3 className="mt">Expenses by Category</h3>
          {expenseData.length > 0 ? (
           <ul>
            {expenseData.map((entry) => (
              <li key={entry.name}>{entry.name}</li>
            ))}
          </ul>
          ) : (
            <div className="chart-placeholder">No expense data</div>
          )}
        </div>
      </div>

      
    </div>
  );
};
