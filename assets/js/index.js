document.addEventListener("DOMContentLoaded", () => {
  const intro = document.getElementById("sandbox-intro");
  if (!intro) return;
  const dismissIntro = () => {
    intro.classList.add("is-hidden");
    window.setTimeout(() => intro.remove(), 700);
  };
  window.setTimeout(dismissIntro, 2100);
  intro.addEventListener("click", dismissIntro, { once: true });
  document.addEventListener("keydown", event => {
    if (event.key === "Escape" && intro.isConnected) dismissIntro();
  }, { once: true });
});
