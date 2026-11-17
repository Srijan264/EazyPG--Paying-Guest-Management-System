import "bootstrap/dist/css/bootstrap.min.css";
import "./Auth.css";
import React, { useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import { useNavigate } from "react-router-dom";
import { Home, User, Building2 } from "lucide-react";
import { registerUser } from "../features/auth/authSlice";
import PasswordChecklist, { isPasswordValid } from "../components/PasswordChecklist";

const ROLE_OPTIONS = [
  {
    value: "TENANT",
    title: "Normal User",
    subtitle: "Looking for a PG to stay in",
    icon: User,
  },
  {
    value: "OWNER",
    title: "PG Owner",
    subtitle: "Listing rooms for tenants",
    icon: Building2,
  },
];

const Register = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { loading } = useSelector((state) => state.auth);

  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    email: "",
    phone: "",
    password: "",
    confirmPassword: "",
    role: "TENANT",
  });

  const [formErrors, setFormErrors] = useState({});

  const validate = () => {
    const errors = {};
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const phoneRegex = /^[0-9]{10}$/;

    if (!formData.firstName.trim())
      errors.firstName = "First name is required.";
    if (!formData.lastName.trim()) errors.lastName = "Last name is required.";
    if (!formData.email) errors.email = "Email is required.";
    else if (!emailRegex.test(formData.email))
      errors.email = "Invalid email format.";
    if (!formData.phone) errors.phone = "Phone number is required.";
    else if (!phoneRegex.test(formData.phone))
      errors.phone = "Phone must be 10 digits.";
    if (!formData.password) errors.password = "Password is required.";
    else if (!isPasswordValid(formData.password))
      errors.password = "Password does not meet all requirements.";
    if (!formData.confirmPassword)
      errors.confirmPassword = "Please confirm your password.";
    else if (formData.password !== formData.confirmPassword)
      errors.confirmPassword = "Passwords do not match.";

    setFormErrors(errors);
    return Object.keys(errors).length === 0;
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
    setFormErrors({ ...formErrors, [e.target.name]: "" });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;

    const result = await dispatch(registerUser(formData));
    if (registerUser.fulfilled.match(result)) {
      alert("Registration successful!");
      navigate("/");
    } else {
      alert(result.payload?.error || "Registration failed.");
    }
  };

  return (
    <div className="eazy-auth-page">
      <div className="eazy-auth-row">
        <div className="eazy-auth-form-col">
          <div className="eazy-auth-form-inner">
            <div className="eazy-auth-brand">
              <span className="brand-icon">
                <Home size={16} strokeWidth={2.5} />
              </span>
              Eazy<span className="brand-accent">PG</span>
            </div>
            <h3 className="eazy-auth-heading">Create your account</h3>
            <p className="eazy-auth-subheading">
              Join EazyPG to book verified PGs in minutes.
            </p>

            <form onSubmit={handleSubmit}>
              {/* Role selection cards */}
              <div className="eazy-role-group mb-3">
                {ROLE_OPTIONS.map(({ value, title, subtitle, icon: Icon }) => (
                  <label
                    key={value}
                    className={`eazy-role-card ${
                      formData.role === value ? "is-selected" : ""
                    }`}
                  >
                    <input
                      type="radio"
                      name="role"
                      value={value}
                      checked={formData.role === value}
                      onChange={handleChange}
                    />
                    <Icon size={20} className="eazy-role-icon" />
                    <div>
                      <div className="eazy-role-title">{title}</div>
                      <div className="eazy-role-subtitle">{subtitle}</div>
                    </div>
                  </label>
                ))}
              </div>

              {[
                { name: "firstName", label: "First Name" },
                { name: "lastName", label: "Last Name" },
                { name: "email", label: "Email", type: "email" },
                { name: "phone", label: "Phone", type: "tel" },
              ].map(({ name, label, type = "text" }) => (
                <div className="mb-3" key={name}>
                  <input
                    type={type}
                    name={name}
                    className={`form-control ${
                      formErrors[name] ? "is-invalid" : ""
                    }`}
                    placeholder={label}
                    value={formData[name]}
                    onChange={handleChange}
                    required
                  />
                  {formErrors[name] && (
                    <div className="invalid-feedback">{formErrors[name]}</div>
                  )}
                </div>
              ))}

              <div className="mb-1">
                <input
                  type="password"
                  name="password"
                  className={`form-control ${
                    formErrors.password ? "is-invalid" : ""
                  }`}
                  placeholder="Password"
                  value={formData.password}
                  onChange={handleChange}
                  required
                />
                {formErrors.password && (
                  <div className="invalid-feedback">{formErrors.password}</div>
                )}
              </div>
              {formData.password && (
                <PasswordChecklist password={formData.password} />
              )}

              <div className="mb-3">
                <input
                  type="password"
                  name="confirmPassword"
                  className={`form-control ${
                    formErrors.confirmPassword ? "is-invalid" : ""
                  }`}
                  placeholder="Confirm Password"
                  value={formData.confirmPassword}
                  onChange={handleChange}
                  required
                />
                {formErrors.confirmPassword && (
                  <div className="invalid-feedback">
                    {formErrors.confirmPassword}
                  </div>
                )}
              </div>

              <button
                type="submit"
                className="btn btn-primary w-100 mb-3"
                disabled={loading}
              >
                {loading ? "Registering..." : "Register"}
              </button>
            </form>

            <div className="text-center">
              <span>Already have an account?</span>{" "}
              <button className="btn btn-link" onClick={() => navigate("/")}>
                Login
              </button>
            </div>
          </div>
        </div>

        <div className="eazy-auth-side-col">
          <img
            src="https://visor.gumlet.io//public/assets/home/desktop/hero-img.png?compress=true&format=auto&quality=75&dpr=auto&h=480&w=522&ar=unset"
            alt="EazyPG"
            style={{
              maxHeight: "460px",
              width: "100%",
              objectFit: "contain",
            }}
          />
        </div>
      </div>
    </div>
  );
};

export default Register;
