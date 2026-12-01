import React, { useState, useRef } from "react";
import { Contact } from "../model/Contact";

const INVALID_FIELD_COLOR = "#FFCDCD";

const HOBBIES_OPTIONS = [
  "Play the guitar",
  "Watch movies",
  "Play soccer",
  "Play Basketball",
  "Reading",
  "Cooking",
  "Running",
  "Swimming",
];

interface FrmContactsProps {
  onSystem: () => void;
}

export const FrmContacts: React.FC<FrmContactsProps> = ({ onSystem }) => {
  const [id, setId] = useState<string>("");
  const [fullName, setFullName] = useState<string>("");
  const [email, setEmail] = useState<string>("");
  const [cellPhoneNumber, setCellPhoneNumber] = useState<string>("");
  const [instagram, setInstagram] = useState<string>("");
  const [facebook, setFacebook] = useState<string>("");
  const [isKnown, setIsKnown] = useState<boolean>(false);
  const [type, setType] = useState<string>("Friend");
  const [gender, setGender] = useState<string>("Male");
  const [hobbies, setHobbies] = useState<string[]>([]);
  const [birthDate, setBirthDate] = useState<string>("");
  const [comments, setComments] = useState<string>("");

  const [invalidFields, setInvalidFields] = useState<Record<string, boolean>>({});

  const idRef = useRef<HTMLInputElement>(null);
  const fullNameRef = useRef<HTMLInputElement>(null);
  const emailRef = useRef<HTMLInputElement>(null);
  const cellRef = useRef<HTMLInputElement>(null);
  const igRef = useRef<HTMLInputElement>(null);
  const fbRef = useRef<HTMLInputElement>(null);
  const birthRef = useRef<HTMLInputElement>(null);

  const restrictChange = (
    value: string,
    pattern: RegExp,
    maxLength: number,
    setter: (v: string) => void
  ) => {
    if (value.length <= maxLength && pattern.test(value)) {
      setter(value);
    }
  };

  const normalizeSpaces = (text: string) => text.trim().replace(/\s+/g, " ");

  const parseDate = (text: string): Date | null => {
    const match = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text);
    if (!match) return null;
    const day = Number(match[1]);
    const month = Number(match[2]);
    const year = Number(match[3]);
    const date = new Date(year, month - 1, day);
    if (
      date.getFullYear() !== year ||
      date.getMonth() !== month - 1 ||
      date.getDate() !== day
    ) {
      return null;
    }
    return date;
  };

  const isValidBirthDate = (text: string): boolean => {
    const parsed = parseDate(text);
    if (!parsed) return false;
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    const minDate = new Date(today);
    minDate.setFullYear(today.getFullYear() - 120);
    return parsed <= today && parsed >= minDate;
  };

  const validateFields = (): string => {
    const checks = [
      {
        key: "id",
        valid: /^[0-9]{1,9}$/.test(id) && parseInt(id, 10) > 0,
        message: "- id: only numbers greater than 0",
        ref: idRef,
      },
      {
        key: "fullName",
        valid: /^\p{L}{2,}( \p{L}{2,})+$/u.test(normalizeSpaces(fullName)),
        message: "- Full Name: name and last name, only letters",
        ref: fullNameRef,
      },
      {
        key: "email",
        valid: /^[A-Za-z0-9_%+-]+(\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$/.test(
          email
        ),
        message: "- Email: invalid format (ex: user@espe.edu.ec)",
        ref: emailRef,
      },
      {
        key: "cellPhoneNumber",
        valid: /^09[0-9]{8}$/.test(cellPhoneNumber),
        message: "- Cell Phone Number: 10 digits starting with 09",
        ref: cellRef,
      },
      {
        key: "instagram",
        valid: /^[A-Za-z0-9._]{0,30}$/.test(instagram),
        message: "- Instagram: only letters, numbers, '.' and '_'",
        ref: igRef,
      },
      {
        key: "facebook",
        valid: facebook === "" || /^[A-Za-z0-9.]{5,50}$/.test(facebook),
        message: "- Facebook: at least 5 characters (letters, numbers and '.')",
        ref: fbRef,
      },
      {
        key: "birthDate",
        valid: isValidBirthDate(birthDate),
        message: "- Birth Date: real date in format dd/MM/yyyy, not in the future",
        ref: birthRef,
      },
    ];

    const newInvalid: Record<string, boolean> = {};
    const errors: string[] = [];
    let firstInvalidRef: React.RefObject<HTMLInputElement | null> | null = null;

    for (const item of checks) {
      newInvalid[item.key] = !item.valid;
      if (!item.valid) {
        errors.push(item.message);
        if (!firstInvalidRef) {
          firstInvalidRef = item.ref;
        }
      }
    }

    setInvalidFields(newInvalid);
    if (firstInvalidRef?.current) {
      firstInvalidRef.current.focus();
    }

    return errors.join("\n");
  };

  const handleSave = () => {
    const errors = validateFields();
    if (errors) {
      alert("Please correct the following fields:\n" + errors);
      return;
    }

    const contact = new Contact(
      parseInt(id, 10),
      normalizeSpaces(fullName),
      email,
      cellPhoneNumber,
      instagram,
      facebook,
      isKnown,
      type,
      gender,
      hobbies,
      parseDate(birthDate)!,
      comments.trim()
    );

    alert(contact.toString());
  };

  const handleCancel = () => {
    setId("");
    setFullName("");
    setEmail("");
    setCellPhoneNumber("");
    setInstagram("");
    setFacebook("");
    setIsKnown(false);
    setType("Friend");
    setGender("Male");
    setHobbies([]);
    setBirthDate("");
    setComments("");
    setInvalidFields({});
  };

  const inputBg = (key: string) => (invalidFields[key] ? INVALID_FIELD_COLOR : "#ffffff");

  return (
    <div
      style={{
        fontFamily: "Segoe UI, sans-serif",
        width: "620px",
        margin: "25px auto",
        padding: "20px 25px",
        border: "1px solid #bdbdbd",
        backgroundColor: "#f0f0f0",
        color: "#000",
        fontSize: "13px",
        boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
      }}
    >
      <div style={{ textAlign: "center", marginBottom: "28px" }}>
        <span style={{ fontSize: "14px" }}>ADD CONTACT</span>
      </div>

      <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: "20px" }}>
        <div
          style={{
            display: "grid",
            gridTemplateColumns: "130px 1fr",
            rowGap: "10px",
            alignItems: "center",
          }}
        >
          <label>id:</label>
          <input
            ref={idRef}
            type="text"
            value={id}
            onChange={(e) => restrictChange(e.target.value, /^[0-9]*$/, 9, setId)}
            style={{ width: "85px", backgroundColor: inputBg("id") }}
          />

          <label>Full Name:</label>
          <input
            ref={fullNameRef}
            type="text"
            title="Name and last name. Ex: Daniel Sangoquiza"
            value={fullName}
            onChange={(e) => restrictChange(e.target.value, /^[\p{L} ]*$/u, 60, setFullName)}
            style={{ width: "110px", backgroundColor: inputBg("fullName") }}
          />

          <label>Email:</label>
          <input
            ref={emailRef}
            type="text"
            title="Ex: user@espe.edu.ec"
            value={email}
            onChange={(e) =>
              restrictChange(e.target.value, /^[A-Za-z0-9._%+@-]*$/, 100, setEmail)
            }
            style={{ width: "110px", backgroundColor: inputBg("email") }}
          />

          <label>Cell Phone Number:</label>
          <input
            ref={cellRef}
            type="text"
            title="10 digits starting with 09"
            value={cellPhoneNumber}
            onChange={(e) => restrictChange(e.target.value, /^[0-9]*$/, 10, setCellPhoneNumber)}
            style={{ width: "95px", backgroundColor: inputBg("cellPhoneNumber") }}
          />

          <label>Instagram:</label>
          <input
            ref={igRef}
            type="text"
            value={instagram}
            onChange={(e) =>
              restrictChange(e.target.value, /^[A-Za-z0-9._]*$/, 30, setInstagram)
            }
            style={{ width: "95px", backgroundColor: inputBg("instagram") }}
          />

          <label>Facebook:</label>
          <input
            ref={fbRef}
            type="text"
            value={facebook}
            onChange={(e) =>
              restrictChange(e.target.value, /^[A-Za-z0-9.]*$/, 50, setFacebook)
            }
            style={{ width: "95px", backgroundColor: inputBg("facebook") }}
          />

          <label>Known:</label>
          <label style={{ display: "flex", alignItems: "center", gap: "4px" }}>
            <input
              type="checkbox"
              checked={isKnown}
              onChange={(e) => setIsKnown(e.target.checked)}
            />
            yes
          </label>
        </div>

        <div
          style={{
            display: "grid",
            gridTemplateColumns: "80px 1fr",
            rowGap: "10px",
            alignItems: "center",
          }}
        >
          <label>Type:</label>
          <select
            value={type}
            onChange={(e) => setType(e.target.value)}
            style={{ width: "110px" }}
          >
            <option value="Friend">Friend</option>
            <option value="Gym">Gym</option>
            <option value="High School">High School</option>
            <option value="Job">Job</option>
          </select>

          <label>Gender:</label>
          <select
            value={gender}
            onChange={(e) => setGender(e.target.value)}
            style={{ width: "95px" }}
          >
            <option value="Male">Male</option>
            <option value="Famale">Famale</option>
          </select>

          <label>Birth Date:</label>
          <input
            ref={birthRef}
            type="text"
            title="Format dd/MM/yyyy. Ex: 25/03/2007"
            value={birthDate}
            onChange={(e) => restrictChange(e.target.value, /^[0-9/]*$/, 10, setBirthDate)}
            style={{ width: "95px", backgroundColor: inputBg("birthDate") }}
          />

          <label style={{ alignSelf: "start" }}>Hobbies:</label>
          <select
            multiple
            size={8}
            value={hobbies}
            onChange={(e) =>
              setHobbies(Array.from(e.target.selectedOptions, (opt) => opt.value))
            }
            style={{ width: "130px" }}
          >
            {HOBBIES_OPTIONS.map((hobby) => (
              <option key={hobby} value={hobby}>
                {hobby}
              </option>
            ))}
          </select>
        </div>
      </div>

      <div
        style={{
          display: "flex",
          justifyContent: "flex-end",
          alignItems: "center",
          gap: "10px",
          marginTop: "18px",
        }}
      >
        <label>Comments:</label>
        <textarea
          rows={5}
          cols={26}
          value={comments}
          onChange={(e) => setComments(e.target.value)}
        />
      </div>

      <div
        style={{
          marginTop: "24px",
          display: "flex",
          justifyContent: "center",
          gap: "30px",
        }}
      >
        <button type="button" onClick={handleSave} style={{ padding: "4px 18px", cursor: "pointer" }}>
          Save
        </button>
        <button type="button" onClick={handleCancel} style={{ padding: "4px 18px", cursor: "pointer" }}>
          Cancel
        </button>
        <button type="button" onClick={onSystem} style={{ padding: "4px 18px", cursor: "pointer" }}>
          System
        </button>
      </div>
    </div>
  );
};
