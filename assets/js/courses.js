document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll("[data-course]").forEach(link => {
    link.addEventListener("click", () => {
      try { sessionStorage.setItem("sandboxSelectedCourse", link.dataset.course); } catch (_) {}
    });
  });
});
