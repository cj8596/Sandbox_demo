document.addEventListener("DOMContentLoaded", () => {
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

});
