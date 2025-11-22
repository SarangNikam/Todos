package FirstProject.TODOS.service;

import FirstProject.TODOS.models.Todo;

import java.util.List;

public interface TodoService {
    public Todo createTodo(Todo todo);
    public List<Todo> getALlTodos();
    public  Todo getTodo(int todoId);
    public  Todo upadateTodo(int todoId,Todo todo);
    public void deleteTodo(int todoId);
}
