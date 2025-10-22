const API_URL = "http://localhost:8080/api/task";

// Load all tasks
async function loadTasks() {
  try {
    const res = await fetch(`${API_URL}/`);
    const tasks = await res.json();
    const tbody = document.getElementById("taskTableBody");
    tbody.innerHTML = "";

    tasks.forEach(task => {
      const row = `
        <tr>
          <td>${task.id}</td>
          <td>${task.title}</td>
          <td>${task.priority}</td>
          <td>${task.status}</td>
          <td>${task.dueDate}</td>
          <td>
            <button class="btn btn-success btn-sm" onclick="markDone(${task.id})">✔ Done</button>
            <button class="btn btn-danger btn-sm" onclick="deleteTask(${task.id})">🗑 Delete</button>
          </td>
        </tr>
      `;
      tbody.innerHTML += row;
    });
  } catch (error) {
    console.error("Error fetching tasks:", error);
    alert("⚠️ Unable to connect to backend. Make sure Spring Boot is running on port 8080.");
  }
}

// Add new task
document.getElementById("taskForm").addEventListener("submit", async (e) => {
  e.preventDefault();

  const task = {
    title: document.getElementById("title").value,
    priority: document.getElementById("priority").value,
    status: document.getElementById("status").value,
    description: document.getElementById("description").value,
    dueDate: document.getElementById("dueDate").value,
  };

  const res = await fetch(`${API_URL}/`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(task),
  });

  const msg = await res.text();
  alert(msg);
  loadTasks();
  e.target.reset();
});

// Mark as done
async function markDone(id) {
  const res = await fetch(`${API_URL}/completed/${id}`, { method: "POST" });
  alert(await res.text());
  loadTasks();
}

// Delete task
async function deleteTask(id) {
  const res = await fetch(`${API_URL}/id/${id}`, { method: "DELETE" });
  alert(await res.text());
  loadTasks();
}

// Initial load
loadTasks();
