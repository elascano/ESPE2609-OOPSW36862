import React, { useState } from "react";
import { Contact } from "../model/Contact";

const HOBBIES_OPTIONS = [
  "Play the Guitar",
  "Watch movies",
  "Play Soccer",
  "Play Basketball",
  "Cooking",
  "Reading",
  "Running",
  "Swimming",
];

export const FrmContacts: React.FC = () => {
  const [txtId, setTxtId] = useState<string>("");
  const [txtFullName, setTxtFullName] = useState<string>("");
  const [txtEmail, setTxtEmail] = useState<string>("");
  const [txtCellPhoneNumber, setTxtCellPhoneNumber] = useState<string>("");
  const [txtInstagram, setTxtInstagram] = useState<string>("");
  const [txtFacebook, setTxtFacebook] = useState<string>("");
  const [chkKnown, setChkKnown] = useState<boolean>(false);

  const [cmbTypeOfContact, setCmbTypeOfContact] = useState<string>("Friend");
  const [cmbGender, setCmbGender] = useState<string>("Male");
  const [lstHobbies, setLstHobbies] = useState<string[]>([]);
  const [txtBirthDate, setTxtBirthDate] = useState<string>("");
  const [txtComments, setTxtComments] = useState<string>("");

  const handleHobbiesChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    const selected = Array.from(e.target.selectedOptions, (option) => option.value);
    setLstHobbies(selected);
  };

  const handleSave = () => {
    const parsedId = txtId.trim() ? Number(txtId) : 0;
    if (isNaN(parsedId)) {
      alert("Error: The ID must be a valid integer number.");
      return;
    }

    const contact = new Contact(
      parsedId,
      txtFullName,
      txtEmail,
      txtCellPhoneNumber,
      txtInstagram,
      txtFacebook,
      chkKnown,
      cmbTypeOfContact,
      cmbGender,
      lstHobbies,
      txtBirthDate,
      txtComments
    );

    console.log(contact.toString());
    alert(`Contact saved successfully:\n\n${contact.toString()}`);
  };

  const handleCancel = () => {
    setTxtId("");
    setTxtFullName("");
    setTxtEmail("");
    setTxtCellPhoneNumber("");
    setTxtInstagram("");
    setTxtFacebook("");
    setChkKnown(false);
    setCmbTypeOfContact("Friend");
    setCmbGender("Male");
    setLstHobbies([]);
    setTxtBirthDate("");
    setTxtComments("");
  };

  return (
    <div style={styles.window}>
      {/* PANEL TÍTULO (pnlTitle) */}
      <div style={styles.pnlTitle}>
        <span style={styles.titleText}>CONTACT</span>
      </div>

      {/* PANEL DATOS (pnlData) */}
      <div style={styles.pnlData}>
        {/* COLUMNA IZQUIERDA */}
        <div style={styles.column}>
          <div style={styles.row}>
            <label style={styles.label}>id:</label>
            <input
              type="text"
              value={txtId}
              onChange={(e) => setTxtId(e.target.value)}
              style={{ ...styles.input, width: "60px" }}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>Full Name:</label>
            <input
              type="text"
              value={txtFullName}
              onChange={(e) => setTxtFullName(e.target.value)}
              style={styles.input}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>E-mail:</label>
            <input
              type="text"
              value={txtEmail}
              onChange={(e) => setTxtEmail(e.target.value)}
              style={styles.input}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>Cell Phone Number:</label>
            <input
              type="text"
              value={txtCellPhoneNumber}
              onChange={(e) => setTxtCellPhoneNumber(e.target.value)}
              style={styles.input}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>Instagram:</label>
            <input
              type="text"
              value={txtInstagram}
              onChange={(e) => setTxtInstagram(e.target.value)}
              style={{ ...styles.input, width: "185px" }}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>Facebook:</label>
            <input
              type="text"
              value={txtFacebook}
              onChange={(e) => setTxtFacebook(e.target.value)}
              style={{ ...styles.input, width: "185px" }}
            />
          </div>

          <div style={styles.row}>
            <label style={styles.label}>Known:</label>
            <label style={styles.checkboxLabel}>
              <input
                type="checkbox"
                checked={chkKnown}
                onChange={(e) => setChkKnown(e.target.checked)}
              />
              Yes
            </label>
          </div>
        </div>

        {/* COLUMNA DERECHA */}
        <div style={styles.column}>
          <div style={styles.row}>
            <label style={styles.labelRight}>Type:</label>
            <select
              value={cmbTypeOfContact}
              onChange={(e) => setCmbTypeOfContact(e.target.value)}
              style={styles.select}
            >
              <option value="Friend">Friend</option>
              <option value="Family">Family</option>
              <option value="Job Mate">Job Mate</option>
              <option value="Team Mate">Team Mate</option>
              <option value="High School">High School</option>
              <option value="Gym">Gym</option>
            </select>
          </div>

          <div style={styles.row}>
            <label style={styles.labelRight}>Gender:</label>
            <select
              value={cmbGender}
              onChange={(e) => setCmbGender(e.target.value)}
              style={styles.select}
            >
              <option value="Male">Male</option>
              <option value="Female">Female</option>
            </select>
          </div>

          <div style={{ ...styles.row, alignItems: "center" }}>
            <label style={styles.labelRight}>Hobbies:</label>
            <select
              multiple
              size={8}
              value={lstHobbies}
              onChange={handleHobbiesChange}
              style={styles.listBox}
            >
              {HOBBIES_OPTIONS.map((hobby) => (
                <option key={hobby} value={hobby}>
                  {hobby}
                </option>
              ))}
            </select>
          </div>

          <div style={styles.row}>
            <label style={styles.labelRight}>BirthDate:</label>
            <input
              type="text"
              value={txtBirthDate}
              onChange={(e) => setTxtBirthDate(e.target.value)}
              style={{ ...styles.input, width: "150px" }}
            />
          </div>

          <div style={{ ...styles.row, alignItems: "flex-end" }}>
            <label style={styles.labelRight}>Comments</label>
            <textarea
              rows={5}
              value={txtComments}
              onChange={(e) => setTxtComments(e.target.value)}
              style={styles.textarea}
            />
          </div>
        </div>
      </div>

      {/* PANEL BOTONES (pnlButtons) */}
      <div style={styles.pnlButtons}>
        <button type="button" onClick={handleSave} style={styles.button}>
          Save
        </button>
        <button type="button" onClick={handleCancel} style={styles.button}>
          Cancel
        </button>
      </div>
    </div>
  );
};

const styles: { [key: string]: React.CSSProperties } = {
  window: {
    width: "700px",
    margin: "30px auto",
    backgroundColor: "#f0f0f0",
    border: "1px solid #b5b5b5",
    borderRadius: "4px",
    boxShadow: "0 4px 12px rgba(0, 0, 0, 0.15)",
    fontFamily: "'Segoe UI', Tahoma, Geneva, Verdana, sans-serif",
    fontSize: "13px",
    color: "#000",
    padding: "10px",
  },
  pnlTitle: {
    textAlign: "center",
    padding: "24px 0",
  },
  titleText: {
    fontSize: "15px",
    fontWeight: 500,
    letterSpacing: "0.5px",
  },
  pnlData: {
    display: "flex",
    justifyContent: "space-between",
    padding: "10px 25px",
    gap: "20px",
  },
  column: {
    display: "flex",
    flexDirection: "column",
    gap: "14px",
  },
  row: {
    display: "flex",
    alignItems: "center",
    gap: "8px",
  },
  label: {
    width: "130px",
    textAlign: "right",
  },
  labelRight: {
    width: "75px",
    textAlign: "right",
  },
  input: {
    width: "195px",
    padding: "3px 6px",
    border: "1px solid #a0a0a0",
    borderRadius: "2px",
    backgroundColor: "#fff",
    fontSize: "13px",
  },
  checkboxLabel: {
    display: "flex",
    alignItems: "center",
    gap: "4px",
    cursor: "pointer",
  },
  select: {
    padding: "3px 6px",
    border: "1px solid #a0a0a0",
    borderRadius: "2px",
    backgroundColor: "#fff",
    fontSize: "13px",
  },
  listBox: {
    width: "155px",
    border: "1px solid #a0a0a0",
    backgroundColor: "#fff",
    fontSize: "13px",
    padding: "2px",
  },
  textarea: {
    width: "190px",
    border: "1px solid #a0a0a0",
    borderRadius: "2px",
    backgroundColor: "#fff",
    fontSize: "13px",
    resize: "both",
  },
  pnlButtons: {
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    gap: "30px",
    height: "60px",
    marginTop: "15px",
  },
  button: {
    width: "90px",
    padding: "5px 12px",
    border: "1px solid #8e8e8e",
    borderRadius: "3px",
    backgroundColor: "#e1e1e1",
    fontSize: "13px",
    cursor: "pointer",
  },
};
