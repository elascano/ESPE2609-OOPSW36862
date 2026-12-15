import React, { useState } from "react";

interface LoginProps {
  onLoginSuccess: () => void;
}

export const FrmLogin: React.FC<LoginProps> = ({ onLoginSuccess }) => {
  const [userName, setUserName] = useState<string>("");
  const [password, setPassword] = useState<string>("");
  const [userType, setUserType] = useState<string>("Manager");

  const validateUserAndPassword = () => {
    const user = "Daniel";
    const validPassword = "Sangoquiza";

    if (userName === user && password === validPassword) {
      onLoginSuccess();
    } else {
      alert("User or password are wrong");
    }
  };

  const handleCancel = () => {
    setUserName("");
    setPassword("");
    setUserType("Manager");
  };

  return (
    <div
      style={{
        fontFamily: "Segoe UI, sans-serif",
        width: "380px",
        margin: "60px auto",
        padding: "25px 30px 35px",
        border: "1px solid #bdbdbd",
        backgroundColor: "#f0f0f0",
        color: "#000",
        boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
      }}
    >
      <div style={{ textAlign: "center", marginBottom: "25px" }}>
        <span style={{ fontSize: "14px" }}>LOGIN TO CONTACTS</span>
      </div>

      <div
        style={{
          display: "grid",
          gridTemplateColumns: "95px 140px",
          justifyContent: "center",
          rowGap: "10px",
          columnGap: "8px",
          alignItems: "center",
          marginBottom: "25px",
          fontSize: "13px",
        }}
      >
        <label style={{ textAlign: "right" }}>User Name:</label>
        <input
          type="text"
          value={userName}
          onChange={(e) => setUserName(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && validateUserAndPassword()}
        />

        <label style={{ textAlign: "right" }}>Password:</label>
        <input
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && validateUserAndPassword()}
        />

        <label style={{ textAlign: "right" }}>Type:</label>
        <select value={userType} onChange={(e) => setUserType(e.target.value)}>
          <option value="Manager">Manager</option>
          <option value="Friend">Friend</option>
        </select>
      </div>

      <div style={{ display: "flex", justifyContent: "center", gap: "60px" }}>
        <button
          type="button"
          onClick={validateUserAndPassword}
          style={{ padding: "4px 16px", cursor: "pointer" }}
        >
          Login
        </button>
        <button
          type="button"
          onClick={handleCancel}
          style={{ padding: "4px 16px", cursor: "pointer" }}
        >
          Cancel
        </button>
      </div>
    </div>
  );
};
