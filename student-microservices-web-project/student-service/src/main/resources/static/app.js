const studentsBox = document.querySelector("#students");
const coursesBox = document.querySelector("#courses");

function showError(box, message) {
  box.innerHTML = `<p class="empty">${message}</p>`;
}

async function loadStudents() {
  try {
    const response = await fetch("/api/students");
    if (!response.ok) throw new Error();
    const students = await response.json();
    studentsBox.innerHTML = students.length ? students.map(s =>
      `<div class="item"><strong>${escapeHtml(s.name)}</strong><span>${escapeHtml(s.department)} · ID ${s.id}</span></div>`
    ).join("") : '<p class="empty">No students found.</p>';
  } catch {
    showError(studentsBox, "Could not load students.");
  }
}

async function loadCourses() {
  try {
    const response = await fetch("/api/courses");
    if (!response.ok) throw new Error();
    const courses = await response.json();
    coursesBox.innerHTML = courses.length ? courses.map(c =>
      `<div class="item"><strong>${escapeHtml(c.name)}</strong><span>${escapeHtml(c.description)}</span></div>`
    ).join("") : '<p class="empty">No courses found.</p>';
  } catch {
    showError(coursesBox, "Course Service is unavailable. Check that it is running.");
  }
}

function escapeHtml(value) {
  return String(value).replace(/[&<>"']/g, c => ({
    "&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"
  }[c]));
}

document.querySelector("#student-form").addEventListener("submit", async event => {
  event.preventDefault();
  const message = document.querySelector("#student-message");
  const payload = {
    name: document.querySelector("#name").value.trim(),
    department: document.querySelector("#department").value.trim()
  };
  try {
    const response = await fetch("/api/students", {
      method: "POST",
      headers: {"Content-Type":"application/json"},
      body: JSON.stringify(payload)
    });
    if (!response.ok) throw new Error();
    document.querySelector("#student-form").reset();
    message.textContent = "Student added successfully.";
    loadStudents();
  } catch {
    message.textContent = "Unable to add student.";
  }
});

document.querySelector("#refresh-students").addEventListener("click", loadStudents);
document.querySelector("#refresh-courses").addEventListener("click", loadCourses);
loadStudents();
loadCourses();
