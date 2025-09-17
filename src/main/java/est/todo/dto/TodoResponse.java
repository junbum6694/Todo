package est.todo.dto;

import est.todo.domain.Todo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoResponse {
  private int id;
  private String title;
  private boolean completed;

  public TodoResponse(Todo todo) {
    this.id = todo.getId();
    this.title = todo.getTitle();
    this.completed = todo.isCompleted();
  }
}
