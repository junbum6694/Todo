package est.todo.domain;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "todos")
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(nullable = false, unique = true)
  private int id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private boolean completed;

  @Builder
  public Todo(String title, boolean completed) {
    this.title = title;
    this.completed = completed;
  }

}
