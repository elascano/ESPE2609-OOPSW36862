import React from "react";

interface SplashProps {
  onContinue: () => void;
}

export const ContactsBookSplashScreen: React.FC<SplashProps> = ({ onContinue }) => {
  return (
    <div
      style={{
        fontFamily: "Segoe UI, sans-serif",
        width: "420px",
        margin: "60px auto",
        padding: "40px 30px 60px",
        border: "1px solid #bdbdbd",
        backgroundColor: "#f0f0f0",
        color: "#000",
        textAlign: "center",
        boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
      }}
    >
      <div style={{ marginBottom: "28px", fontSize: "14px" }}>Daniel&apos;s Contact Book</div>
      <div style={{ marginBottom: "45px", fontSize: "14px" }}>OPP Java Developers for fun</div>

      <div
        style={{
          display: "flex",
          justifyContent: "space-around",
          marginBottom: "35px",
          fontSize: "13px",
        }}
      >
        <span>(C) 2026</span>
        <span>0.9.0</span>
      </div>

      <button
        type="button"
        onClick={onContinue}
        style={{ padding: "5px 18px", cursor: "pointer", fontSize: "13px" }}
      >
        CONTINUE
      </button>
    </div>
  );
};
