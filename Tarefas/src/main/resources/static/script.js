const API_URL = "http://localhost:8080/api/tarefas";

document.addEventListener("DOMContentLoaded", () => {
  const btnNew = document.getElementById("btnNew");
  const btnAtualizar = document.getElementById("btn")
  const modal = document.getElementById("modal");
  const btnCancel = document.getElementById("btnCancel");
  const form = document.getElementById("taskForm");
  const formMsg = document.getElementById("formMsg");

  btnNew.addEventListener("click", () => modal.classList.remove("hidden"));
  btnCancel.addEventListener("click", () => modal.classList.add("hidden"));

  form.addEventListener("submit", async (e) => {
    e.preventDefault();
    formMsg.textContent = "";

    // Lendo todos os campos do formulário com os IDs corretos em português.
    const task = {
      titulo: document.getElementById("titulo").value.trim(),
      detalhamento: document.getElementById("detalhamento").value.trim(),
      responsavel: document.getElementById("responsavel").value.trim(),
      dataDeTermino: document.getElementById("dataDeTermino").value
    };

    // Validação corrigida para os campos obrigatórios.
    if (!task.titulo || !task.responsavel || !task.dataDeTermino) {
      formMsg.textContent = "Preencha todos os campos obrigatórios (*).";
      formMsg.style.color = "red";
      return;
    }

    try {
      const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(task)
      });

      if (!res.ok) throw new Error("Erro ao salvar a tarefa");

      formMsg.textContent = "Tarefa salva com sucesso!";
      formMsg.style.color = "green";
      form.reset();
      loadTasks();
      setTimeout(() => {
        modal.classList.add("hidden");
        formMsg.textContent = ""; // Limpa a mensagem de sucesso ao fechar
      }, 1500);
    } catch (err) {
      formMsg.textContent = err.message;
      formMsg.style.color = "red";
    }
  });

  loadTasks();
});

async function loadTasks() {
  const list = document.getElementById("tasksList");
  list.innerHTML = "Carregando...";

  try {
    const res = await fetch(API_URL);
    if (!res.ok) throw new Error("Erro ao carregar tarefas");
    const tasks = await res.json();

    if (tasks.length === 0) {
      list.innerHTML = "<p>Nenhuma tarefa cadastrada.</p>";
      return;
    }

    list.innerHTML = "";
    const today = new Date();
    today.setHours(0, 0, 0, 0); // Normaliza a data de hoje para meia-noite

    tasks.forEach(t => {
      // É importante tratar a data corretamente para comparação
      const dueDate = new Date(t.dataDeTermino + "T00:00:00"); // Adiciona T00:00 para evitar problemas de fuso
      const overdue = dueDate < today;

      const div = document.createElement("div");
      div.className = "task" + (overdue ? " overdue" : "");

      div.innerHTML = `
        <h4>${t.titulo}</h4>
        <p>${t.detalhamento || ""}</p>
        <small>Responsável: ${t.responsavel} | Data: ${formatDate(t.dataDeTermino)} ${overdue ? " - ATRASADA" : ""} </small>
        <button id="btn-atualizar"> Atualizar </button>
      `;

      list.appendChild(div);
    });
  } catch (err) {
    list.innerHTML = `<p style="color:red">${err.message}</p>`;
  }
}

function formatDate(yyyyMmDd) {
  if (!yyyyMmDd) {
    return "Data não informada";
  }
  const [y, m, d] = yyyyMmDd.split("-");
  return `${d}/${m}/${y}`;
}