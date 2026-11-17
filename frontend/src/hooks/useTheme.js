import { useEffect, useState } from "react";

/**
 * Shared dark/light mode hook.
 * Persists the choice to localStorage and applies it as
 * document.documentElement.dataset.theme, which the CSS
 * variables in index.css key off of.
 */
export default function useTheme() {
  const [theme, setTheme] = useState(
    () => localStorage.getItem("eazypg-theme") || "light"
  );

  useEffect(() => {
    document.documentElement.setAttribute("data-theme", theme);
    document.documentElement.setAttribute(
      "data-bs-theme",
      theme === "dark" ? "dark" : "light"
    );
    localStorage.setItem("eazypg-theme", theme);
  }, [theme]);

  const toggleTheme = () => {
    setTheme((prev) => (prev === "light" ? "dark" : "light"));
  };

  return { theme, toggleTheme };
}
