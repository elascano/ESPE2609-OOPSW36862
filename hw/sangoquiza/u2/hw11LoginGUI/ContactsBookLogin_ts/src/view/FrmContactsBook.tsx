import React, { useState } from "react";

interface ContactsBookProps {
  onAddContact: () => void;
  onExit: () => void;
}

export const FrmContactsBook: React.FC<ContactsBookProps> = ({ onAddContact, onExit }) => {
  const [openMenu, setOpenMenu] = useState<string | null>(null);
  const [openSubMenu, setOpenSubMenu] = useState<string | null>(null);

  const toggleMenu = (name: string) => {
    setOpenMenu((prev) => (prev === name ? null : name));
    setOpenSubMenu(null);
  };

  const menuItemStyle: React.CSSProperties = {
    padding: "6px 16px",
    cursor: "pointer",
    whiteSpace: "nowrap",
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    gap: "16px",
  };

  return (
    <div
      style={{
        fontFamily: "Segoe UI, sans-serif",
        width: "460px",
        height: "320px",
        margin: "50px auto",
        border: "1px solid #bdbdbd",
        backgroundColor: "#f0f0f0",
        color: "#000",
        boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
        position: "relative",
        fontSize: "13px",
      }}
      onMouseLeave={() => {
        setOpenMenu(null);
        setOpenSubMenu(null);
      }}
    >
      <div
        style={{
          display: "flex",
          backgroundColor: "#ffffff",
          borderBottom: "1px solid #ccc",
          padding: "2px 6px",
          userSelect: "none",
        }}
      >
        {/* Contacts Book */}
        <div style={{ position: "relative" }}>
          <div
            onClick={() => toggleMenu("books")}
            style={{
              padding: "4px 10px",
              cursor: "pointer",
              backgroundColor: openMenu === "books" ? "#e5f1fb" : "transparent",
            }}
          >
            Contacts Book
          </div>
          {openMenu === "books" && (
            <div
              style={{
                position: "absolute",
                top: "100%",
                left: 0,
                backgroundColor: "#fff",
                border: "1px solid #bbb",
                boxShadow: "2px 2px 5px rgba(0,0,0,0.15)",
                zIndex: 10,
              }}
            >
              <div
                style={menuItemStyle}
                onClick={() => {
                  setOpenMenu(null);
                  alert("Daniel's Contact Book v0.9.0\nOPP Developers for fun");
                }}
              >
                About
              </div>
              <div
                style={menuItemStyle}
                onClick={() => {
                  setOpenMenu(null);
                  onExit();
                }}
              >
                Exit
              </div>
            </div>
          )}
        </div>

        {/* Contact */}
        <div style={{ position: "relative" }}>
          <div
            onClick={() => toggleMenu("contact")}
            style={{
              padding: "4px 10px",
              cursor: "pointer",
              backgroundColor: openMenu === "contact" ? "#e5f1fb" : "transparent",
            }}
          >
            Contact
          </div>
          {openMenu === "contact" && (
            <div
              style={{
                position: "absolute",
                top: "100%",
                left: 0,
                backgroundColor: "#fff",
                border: "1px solid #bbb",
                boxShadow: "2px 2px 5px rgba(0,0,0,0.15)",
                zIndex: 10,
              }}
            >
              <div
                style={menuItemStyle}
                onClick={() => {
                  setOpenMenu(null);
                  onAddContact();
                }}
              >
                Add
              </div>
              <div
                style={menuItemStyle}
                onClick={() => {
                  setOpenMenu(null);
                  alert("Search Contact module");
                }}
              >
                Search
              </div>
              <div
                style={{ ...menuItemStyle, position: "relative" }}
                onMouseEnter={() => setOpenSubMenu("reports")}
              >
                <span>Reports</span>
                <span>&gt;</span>
                {openSubMenu === "reports" && (
                  <div
                    style={{
                      position: "absolute",
                      top: 0,
                      left: "100%",
                      backgroundColor: "#fff",
                      border: "1px solid #bbb",
                      boxShadow: "2px 2px 5px rgba(0,0,0,0.15)",
                    }}
                  >
                    <div
                      style={menuItemStyle}
                      onClick={() => {
                        setOpenMenu(null);
                        alert("Printing contacts report...");
                      }}
                    >
                      Print out
                    </div>
                    <div
                      style={menuItemStyle}
                      onClick={() => {
                        setOpenMenu(null);
                        alert("Saving contacts report as PDF...");
                      }}
                    >
                      Save as PDF
                    </div>
                  </div>
                )}
              </div>
            </div>
          )}
        </div>

        {/* Help */}
        <div style={{ position: "relative" }}>
          <div
            onClick={() => toggleMenu("help")}
            style={{
              padding: "4px 10px",
              cursor: "pointer",
              backgroundColor: openMenu === "help" ? "#e5f1fb" : "transparent",
            }}
          >
            Help
          </div>
          {openMenu === "help" && (
            <div
              style={{
                position: "absolute",
                top: "100%",
                left: 0,
                backgroundColor: "#fff",
                border: "1px solid #bbb",
                boxShadow: "2px 2px 5px rgba(0,0,0,0.15)",
                zIndex: 10,
              }}
            >
              <div
                style={{ ...menuItemStyle, position: "relative" }}
                onMouseEnter={() => setOpenSubMenu("userguide")}
              >
                <span>UserGuide</span>
                <span>&gt;</span>
                {openSubMenu === "userguide" && (
                  <div
                    style={{
                      position: "absolute",
                      top: 0,
                      left: "100%",
                      backgroundColor: "#fff",
                      border: "1px solid #bbb",
                      boxShadow: "2px 2px 5px rgba(0,0,0,0.15)",
                    }}
                  >
                    <div
                      style={menuItemStyle}
                      onClick={() => {
                        setOpenMenu(null);
                        alert("Opening Online User Guide...");
                      }}
                    >
                      On line
                    </div>
                    <div
                      style={menuItemStyle}
                      onClick={() => {
                        setOpenMenu(null);
                        alert("Printing User Guide...");
                      }}
                    >
                      Print out
                    </div>
                  </div>
                )}
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};
