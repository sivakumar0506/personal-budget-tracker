import React, { useEffect, useState } from "react";
import API from "../api"; // ✅ axios wrapper with token
import "./Transactions.css";

export const Transactions = () => {
  const [transactions, setTransactions] = useState([]);
  const [form, setForm] = useState({
    amount: "",
    transactionType: "INCOME",
    description: "",
    paymentMethod: "CASH",
    transactionDate: "",
  });
  const [editingId, setEditingId] = useState(null); // ✅ Track editing

  useEffect(() => {
    fetchTransactions();
  }, []);

  const fetchTransactions = async () => {
    try {
      const res = await API.get("/transactions");
      setTransactions(res.data);
    } catch (err) {
      console.error("Error fetching transactions:", err);
    }
  };

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        // ✅ Update existing
        await API.put(`/transactions/${editingId}`, form);
        setEditingId(null);
      } else {
        // ✅ Create new
        await API.post("/transactions", form);
      }

      // reset form
      setForm({
        amount: "",
        transactionType: "INCOME",
        description: "",
        paymentMethod: "CASH",
        transactionDate: "",
      });

      fetchTransactions();
    } catch (err) {
      console.error("Error saving transaction:", err);
    }
  };

  const handleEdit = (tx) => {
    setForm({
      amount: tx.amount,
      transactionType: tx.transactionType,
      description: tx.description,
      paymentMethod: tx.paymentMethod,
      transactionDate: tx.transactionDate,
    });
    setEditingId(tx.id);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Are you sure you want to delete this transaction?")) return;
    try {
      await API.delete(`/transactions/${id}`);
      fetchTransactions();
    } catch (err) {
      console.error("Error deleting transaction:", err);
    }
  };

  const formatAmount = (tx) => {
    if (tx.transactionType === "EXPENSE") {
      return <span style={{ color: "red" }}>- ₹{tx.amount}</span>;
    }
    if (tx.transactionType === "INCOME") {
      return <span style={{ color: "green" }}>+ ₹{tx.amount}</span>;
    }
    if (tx.transactionType === "TRANSFER") {
      return <span style={{ color: "orange" }}>± ₹{tx.amount}</span>;
    }
    return `₹${tx.amount}`;
  };

  return (
    <div className="transactions-container">
      <h2 className="page-title" style={{paddingTop:"10px",color:"white",fontWeight:"bolder",fontSize: "35px"}}>Transactions</h2>

      {/* Form */}
      <form className="form" onSubmit={handleSubmit}>
        <input
          type="number"
          name="amount"
          placeholder="Amount"
          value={form.amount}
          onChange={handleChange}
          required
        />

        <select
          name="transactionType"
          value={form.transactionType}
          onChange={handleChange}
        >
          <option value="INCOME">INCOME</option>
          <option value="EXPENSE">EXPENSE</option>
          <option value="TRANSFER">TRANSFER</option>
        </select>

        <select
          name="paymentMethod"
          value={form.paymentMethod}
          onChange={handleChange}
        >
          <option value="CASH">CASH</option>
          <option value="CARD">CARD</option>
          <option value="UPI">UPI</option>
          <option value="BANK_TRANSFER">BANK_TRANSFER</option>
        </select>

        <input
          type="text"
          name="description"
          placeholder="Description"
          value={form.description}
          onChange={handleChange}
        />

        <input
          type="date"
          name="transactionDate"
          value={form.transactionDate}
          onChange={handleChange}
          required
        />

        <button type="submit">
          {editingId ? "Update" : "Add"}
        </button>
      </form>

      {/* Transactions Table */}
      <div className="transactions-table-container">
      <table className="transactions-table">
        <thead>
          <tr>
            <th>Date</th>
            <th>Type</th>
            <th>Description</th>
            <th>Payment Method</th>
            <th>Amount</th>
            <th>Actions</th> {/* ✅ New column */}
          </tr>
        </thead>
        <tbody>
          {transactions.map((tx) => (
            <tr key={tx.id}>
              <td>{tx.transactionDate}</td>
              <td>{tx.transactionType}</td>
              <td>{tx.description}</td>
              <td>{tx.paymentMethod}</td>
              <td>{formatAmount(tx)}</td>
              <td>
                <button className="edit-btn"  onClick={() => handleEdit(tx)}>Edit</button>
                <button className="delete-btn"  onClick={() => handleDelete(tx.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      </div>
    </div>
  );
};
