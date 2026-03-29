import axios from "axios";

// Relative URL: works in both dev (proxied by Vite) and production (same origin)
const API_URL = "/api/todos";

export const getTodos = () => axios.get(API_URL);
export const addTodo = (todo) => axios.post(API_URL, todo);
export const deleteTodo = (id) => axios.delete(`${API_URL}/${id}`);
export const toggleTodo = (id) => axios.put(`${API_URL}/${id}/toggle`);
export const toggleImportant = (id) => axios.put(`${API_URL}/${id}/important`);
export const filterTodos = (status) => axios.get(`${API_URL}/filter?status=${status}`);
