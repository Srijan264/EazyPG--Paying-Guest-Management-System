import React from "react";
import { Check, X } from "lucide-react";
import "./PasswordChecklist.css";

const RULES = [
  { label: "At least 8 characters", test: (pw) => pw.length >= 8 },
  { label: "One uppercase letter", test: (pw) => /[A-Z]/.test(pw) },
  { label: "One lowercase letter", test: (pw) => /[a-z]/.test(pw) },
  { label: "One number", test: (pw) => /[0-9]/.test(pw) },
  { label: "One special character", test: (pw) => /[^A-Za-z0-9]/.test(pw) },
];

export function isPasswordValid(password) {
  return RULES.every((rule) => rule.test(password || ""));
}

const PasswordChecklist = ({ password }) => {
  const pw = password || "";
  return (
    <ul className="pw-checklist">
      {RULES.map((rule) => {
        const passed = rule.test(pw);
        return (
          <li key={rule.label} className={passed ? "pw-ok" : "pw-fail"}>
            {passed ? <Check size={13} /> : <X size={13} />}
            <span>{rule.label}</span>
          </li>
        );
      })}
    </ul>
  );
};

export default PasswordChecklist;
