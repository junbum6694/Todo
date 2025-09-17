package est.todo.controller;

import est.todo.domain.Todo;
import est.todo.dto.TodoAddRequest;
import est.todo.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {
  private TodoService todoService;

  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @GetMapping("/api/todos")
  public List<Todo> getTodos(@RequestParam(required = false) String title) {
    if(title == null) {
      return todoService.findTodoAll();
    }else {
      return todoService.findByTitle(title);
    }
  }


  @PostMapping("/api/todos")
  public Todo addTodo(@RequestBody TodoAddRequest request) {
    return todoService.saveTodo(request);
  }

  @PutMapping("/api/todos/{id}")
  public Todo updateTodo(@PathVariable int id) {
    Todo todo = todoService.getTodoById(id);
    todo.setCompleted(!todo.isCompleted());

    return todoService.updateTodo(todo);
  }

  @DeleteMapping("/api/todos/{id}")
  public ResponseEntity<Void> deleteTodo(@PathVariable("id") int id) {
    todoService.deleteTodo(id);
    return ResponseEntity.noContent().build();
  }
}
