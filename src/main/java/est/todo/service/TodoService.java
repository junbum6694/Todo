package est.todo.service;

import est.todo.domain.Todo;
import est.todo.dto.TodoAddRequest;
import est.todo.dto.TodoResponse;
import est.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class TodoService {
  private TodoRepository todoRepository;

  public TodoService(TodoRepository todoRepository) {
    this.todoRepository = todoRepository;
  }


  public List<Todo> findTodoAll() {
    return todoRepository.findAll();
  }

  public Todo saveTodo(TodoAddRequest request) {
    Todo todo = request.toEntity();
    return todoRepository.save(todo);
  }

  public Todo updateTodo(Todo todo) {
    return todoRepository.save(todo);
  }

  public void deleteTodo(@PathVariable("id") int id) {
    todoRepository.deleteById(id);
  }

  public List<Todo> findByTitle(String title) {
    return todoRepository.findTodoByTitle(title);
  }

  public Todo getTodoById(int id) {
    return todoRepository.findTodoById(id);
  }

}
