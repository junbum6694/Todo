package est.todo.dto;

import est.todo.domain.Todo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoAddRequest {
  private String title;
  private boolean completed;

  public Todo toEntity() {
    return new Todo(this.title, this.completed);
  }
}
