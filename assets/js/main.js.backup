// Consistent page-to-page transition for every same-site navigation.
// This works even where cross-document View Transitions are unavailable.
(() => {
  const reduceMotion = window.matchMedia("(prefers-reduced-motion: reduce)").matches;
  if (reduceMotion) return;

  document.documentElement.classList.add("sandbox-page-transitions");
  document.body.classList.add("sandbox-page-entering");

  const clearEntering = () => document.body.classList.remove("sandbox-page-entering");
  window.addEventListener("pageshow", () => {
    document.body.classList.remove("sandbox-page-leaving");
    document.body.classList.add("sandbox-page-entering");
    window.setTimeout(clearEntering, 520);
  });
  window.setTimeout(clearEntering, 520);

  document.addEventListener("click", event => {
    if (event.defaultPrevented || event.button !== 0 || event.metaKey || event.ctrlKey || event.shiftKey || event.altKey) return;
    const link = event.target.closest("a[href]");
    if (!link || link.hasAttribute("download") || link.target === "_blank" || link.hasAttribute("data-no-transition")) return;

    let destination;
    try { destination = new URL(link.href, window.location.href); } catch (_) { return; }
    if (destination.origin !== window.location.origin) return;
    if (["mailto:", "tel:", "javascript:"].includes(destination.protocol)) return;
    const current = new URL(window.location.href);
    const sameDocument = destination.pathname === current.pathname && destination.search === current.search;
    if (sameDocument) return;

    event.preventDefault();
    document.body.classList.remove("sandbox-page-entering");
    document.body.classList.add("sandbox-page-leaving");
    window.setTimeout(() => { window.location.href = destination.href; }, 160);
  });
})();

document.addEventListener("DOMContentLoaded", () => {
  // Show the brand opening briefly, then reveal the home page.
  const intro = document.getElementById("sandbox-intro");
  if (intro) {
    const dismissIntro = () => {
      intro.classList.add("is-hidden");
      window.setTimeout(() => intro.remove(), 700);
    };
    window.setTimeout(dismissIntro, 2100);
    intro.addEventListener("click", dismissIntro, { once: true });
    document.addEventListener("keydown", event => {
      if (event.key === "Escape" && intro.isConnected) dismissIntro();
    }, { once: true });
  }
  const nav = document.querySelector(".navbar nav");
  const menu = document.querySelector(".menu");

  if (nav && menu) {
    menu.addEventListener("click", () => {
      const open = nav.classList.toggle("open");
      menu.setAttribute("aria-expanded", String(open));
      menu.setAttribute("aria-label", open ? "Close navigation menu" : "Open navigation menu");
    });
    nav.querySelectorAll("a").forEach(link => link.addEventListener("click", () => {
      nav.classList.remove("open");
      menu.setAttribute("aria-expanded", "false");
      menu.setAttribute("aria-label", "Open navigation menu");
    }));
    document.addEventListener("keydown", event => {
      if (event.key === "Escape" && nav.classList.contains("open")) {
        nav.classList.remove("open");
        menu.setAttribute("aria-expanded", "false");
        menu.focus();
      }
    });
  }

  document.querySelectorAll("[data-year]").forEach(el => el.textContent = new Date().getFullYear());

  // Pass the selected course into the enquiry form.
  document.querySelectorAll("[data-course]").forEach(link => {
    link.addEventListener("click", () => {
      try { sessionStorage.setItem("sandboxSelectedCourse", link.dataset.course); } catch (_) {}
    });
  });
  const courseSelect = document.querySelector('select[name="course"]');
  if (courseSelect) {
    let selected = "";
    try { selected = sessionStorage.getItem("sandboxSelectedCourse") || ""; } catch (_) {}
    if (selected) {
      const option = [...courseSelect.options].find(o => o.text.includes(selected) || selected.includes(o.text.split(" – ")[0]));
      if (option) courseSelect.value = option.value;
      try { sessionStorage.removeItem("sandboxSelectedCourse"); } catch (_) {}
    }
  }

  // AJAX enquiry submission to the Java Spring Boot API.
  // Replace this URL with the public HTTPS URL where the backend is deployed.
  // Set this to the deployed API base, e.g. https://api.yourdomain.com
  // The form stays disabled until a real API URL is configured.
  const SANDBOX_API_BASE = window.SANDBOX_API_BASE || "https://YOUR-API-DOMAIN";
  const SANDBOX_ENQUIRY_API = `${SANDBOX_API_BASE.replace(/\/$/, "")}/api/enquiries`;
  const form = document.getElementById("enquiry-form");
  const status = document.getElementById("form-status");
  if (form) {
    form.addEventListener("submit", async event => {
      event.preventDefault();
      if (!form.reportValidity()) return;
      const submit = form.querySelector('[type="submit"]');
      const original = submit.innerHTML;
      submit.disabled = true;
      submit.textContent = "Sending...";
      if (status) status.textContent = "";
      try {
        const payload = Object.fromEntries(new FormData(form).entries());
        const response = await fetch(SANDBOX_ENQUIRY_API, {
          method: "POST",
          headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
          },
          body: JSON.stringify(payload)
        });
        const result = await response.json();
        if (!response.ok || !result.success) throw new Error(result.message || "Unable to submit your enquiry.");
        form.reset();
        if (status) status.textContent = result.message || "Thank you. Your enquiry has been received.";
      } catch (error) {
        if (status) status.textContent = error.message || "Something went wrong. Please call or WhatsApp us.";
      } finally {
        submit.disabled = false;
        submit.innerHTML = original;
      }
    });
  }

  // Premium scroll experience shared across every page.
  const reduceMotion = window.matchMedia("(prefers-reduced-motion: reduce)").matches;
  const progress = document.createElement("div");
  progress.className = "scroll-progress";
  progress.setAttribute("aria-hidden", "true");
  progress.innerHTML = '<span></span>';
  document.body.appendChild(progress);

  const topButton = document.createElement("button");
  topButton.className = "back-to-top";
  topButton.type = "button";
  topButton.setAttribute("aria-label", "Back to top");
  topButton.innerHTML = '<svg viewBox="0 0 36 36" aria-hidden="true"><circle class="track" cx="18" cy="18" r="15.5"></circle><circle class="progress-ring" cx="18" cy="18" r="15.5"></circle><path d="M18 24V12m-5 5 5-5 5 5"></path></svg>';
  document.body.appendChild(topButton);

  const progressFill = progress.querySelector("span");
  const updateScrollUI = () => {
    const scrollable = document.documentElement.scrollHeight - window.innerHeight;
    const ratio = scrollable > 0 ? Math.min(1, Math.max(0, window.scrollY / scrollable)) : 0;
    progressFill.style.transform = `scaleX(${ratio})`;
    topButton.style.setProperty("--scroll-ratio", ratio);
    topButton.classList.toggle("visible", window.scrollY > 420);
    if (nav) nav.classList.toggle("is-scrolled", window.scrollY > 36);
  };
  window.addEventListener("scroll", updateScrollUI, { passive: true });
  window.addEventListener("resize", updateScrollUI);
  updateScrollUI();

  topButton.addEventListener("click", () => {
    window.scrollTo({ top: 0, behavior: reduceMotion ? "auto" : "smooth" });
  });

  if (!reduceMotion && "IntersectionObserver" in window) {
    const revealTargets = document.querySelectorAll(
      "main > section:not(.hero):not(.inner-hero), " +
      ".detail-course, .wide-course-card, .course-mini, .resource-card, " +
      ".faculty-card, .why-cards > div, .work-preview > div, " +
      ".feature-grid > div, .contact-info, .enquiry-grid > *, .location-copy"
    );

    revealTargets.forEach((element, index) => {
      element.classList.add("scroll-reveal");
      // Small stagger within rows, without delaying the whole page.
      if (element.parentElement && element.parentElement.children.length > 1) {
        const siblings = [...element.parentElement.children];
        const position = siblings.indexOf(element);
        element.style.setProperty("--reveal-delay", `${Math.min(position * 90, 270)}ms`);
      }
    });

    document.documentElement.classList.add("has-scroll-reveal");
    const observer = new IntersectionObserver((entries, instance) => {
      entries.forEach(entry => {
        if (entry.isIntersecting) {
          entry.target.classList.add("is-revealed");
          instance.unobserve(entry.target);
        }
      });
    }, { threshold: 0.12, rootMargin: "0px 0px -48px 0px" });

    revealTargets.forEach(element => observer.observe(element));
  }

});
