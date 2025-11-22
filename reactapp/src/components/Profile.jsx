import React, { useEffect, useState } from "react";
import API from "../api";
import "./Profile.css";

export const Profile = () => {
    const [user, setUser] = useState(null);
    const [editMode, setEditMode] = useState(false);
    const [editForm, setEditForm] = useState({
    firstName: "",
    lastName: "",
    phoneNumber: "",
    role: "",
    isActive: false,
    });
  useEffect(() => {
    // Try to get user from localStorage first for fast load
    const localUser = localStorage.getItem("user");
    if (localUser) {
      setUser(JSON.parse(localUser));
    }
    // Fetch latest user data from backend
    fetchUser();
    // eslint-disable-next-line
  }, []);

  const fetchUser = async () => {
    try {
      // Get user id from localStorage
      const localUser = JSON.parse(localStorage.getItem("user"));
      if (!localUser || !localUser.id) return;
      const res = await API.get(`/users/${localUser.id}`);
      setUser(res.data);
      setEditForm({
        firstName: res.data.firstName || "",
        lastName: res.data.lastName || "",
        phoneNumber: res.data.phoneNumber || "",
        role: res.data.role || "",
        isActive: res.data.isActive || false,
      });
    } catch (err) {
      console.error("Error fetching user profile:", err);
    }
  };

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setEditForm((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  const handleSave = async () => {
    try {
      const localUser = JSON.parse(localStorage.getItem("user"));
      if (!localUser || !localUser.id) return;
      await API.put(`/users/${localUser.id}`, {
        ...user,
        ...editForm,
        email: user.email, // ensure email/username not changed
        username: user.username,
      });
      setEditMode(false);
      fetchUser();
    } catch (err) {
      console.error("Error updating user profile:", err);
    }
  };

  if (!user) {
    return <div className="profile-container">Loading...</div>;
  }

  return (
    <div className="profile-container">
      <h2 className="profile-title">Profile</h2>
      <div className="profile-card">
        <div className="profile-row">
          <span className="profile-label">Username:</span>
          <span>
            <input value={user.username} readOnly style={{ background: "#eee", border: "none",padding:"10px",borderRadius:"10px",cursor:"not-allowed" }} />
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Email:</span>
          <span>
             <input value={user.email} readOnly style={{ background: "#eee", border: "none",padding:"10px",borderRadius:"10px",cursor:"not-allowed" }} />
        </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">First Name:</span>
          <span >
            {editMode ? (
              <input
                name="firstName"
                value={editForm.firstName}
                onChange={handleChange} style={{outline: "none",}}
              />
            ) : (
              user.firstName || "-"
            )}
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Last Name:</span>
          <span>
            {editMode ? (
              <input
                name="lastName"
                value={editForm.lastName}
                onChange={handleChange}
              />
            ) : (
              user.lastName || "-"
            )}
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Phone Number:</span>
          <span>
            {editMode ? (
              <input
                name="phoneNumber"
                value={editForm.phoneNumber}
                onChange={handleChange}
              />
            ) : (
              user.phoneNumber || "-"
            )}
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Role:</span>
          <span>
            <input value={user.role} readOnly style={{ background: "#eee", border: "none",padding:"10px",borderRadius:"10px",cursor:"not-allowed" }} />
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Active:</span>
          <span>
            {editMode ? (
              <input
                type="checkbox"
                name="isActive"
                checked={editForm.isActive}
                onChange={handleChange}
              />
            ) : (
              user.isActive ? "Yes" : "No"
            )}
          </span>
        </div>
        <div className="profile-row">
          <span className="profile-label">Created:</span>
          <span>{user.createdDate ? user.createdDate.substring(0, 10) : "-"}</span>
        </div>
        <div style={{ textAlign: "center", marginTop: 20 }}>
        <div className="profile-actions">
          {editMode ? (
            <>
              <button className="btn save" onClick={handleSave}>Save</button>
              <button className="btn cancel" style={{ marginLeft: 10 }} onClick={() => setEditMode(false)}>Cancel</button>
            </>
          ) : (
            <button className="btn edit" onClick={() => setEditMode(true)}>Edit</button>
          )}
        </div>
        </div>
      </div>
    </div>
  );
};