import { useState } from "react";
import { addTodo } from "../../services/todoService";

export const TodoForm = ({ refreshTodos }) => {
  const [title, setTitle] = useState("");

  const submitHandler = async (e) => {
    e.preventDefault();
    if (!title.trim()) return;
    try {
      await addTodo({ title: title.trim() });
      setTitle("");
      refreshTodos();
    } catch (err) {
      console.error("Failed to add todo:", err);
    }
  };

  return (
    <form onSubmit={submitHandler} className="d-flex gap-2 mb-3">
      <input
        type="text"
        className="form-control"
        placeholder="Enter todo"
        value={title}
        onChange={(e) => setTitle(e.target.value)}
        required
      />
      <button type="submit" className="btn btn-primary">Add</button>
    </form>
  );
};
