# 📝 To-Do List em Java (Console)

Projeto simples apenas para praticar o que aprendi essa semana, lista de tarefas feito em Java com foco em POO e organização de código.

---

## 📁 Estrutura
src/

└── dev.laiza.todolist/

├── app → Main (execução do programa)

├── model → Task (modelo da tarefa)

└── service → TaskService (lógica do sistema)


---

## 🧠 Como funciona

- O usuário interage pelo terminal
- O `Main` controla o menu
- O `TaskService` gerencia as tarefas
- As tarefas ficam armazenadas em memória (ArrayList)
- Cada tarefa tem `id`, `title` e status de conclusão

---

## ▶️ Como rodar

1. Clone o repositório
```bash
git clone https://github.com/LaizaCristina-wd/listWithJava.git.
```
2. Abra o IntelliJ IDEA
3. Marque o src como Souces root
4. Rode a classe 

     dev.laiza.todolist.app.Main

⚙️ Tecnologias
- Java
- POO
- ArrayList
- Scanner

✔️ Funcionalidades
- Adicionar tarefa
- Listar tarefas
- Marcar como concluída