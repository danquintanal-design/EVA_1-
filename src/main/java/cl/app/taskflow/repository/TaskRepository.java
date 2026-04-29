package cl.app.taskflow.repository;

import cl.app.taskflow.model.Task;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class TaskRepository {

    private Map<Long, Task> data = new HashMap<>();
    private Long currentId = 1L;

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(currentId++);
            task.setFechaCreacion(LocalDate.now());
        }
        data.put(task.getId(), task);
        return task;
    }

    public List<Task> findAll() {
        return new ArrayList<>(data.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    public boolean delete(Long id) {
        return data.remove(id) != null;
    }

    public List<Task> findByEstado(String estado) {
        return data.values().stream()
                .filter(t -> t.getEstado().equalsIgnoreCase(estado))
                .collect(Collectors.toList());
    }
}
