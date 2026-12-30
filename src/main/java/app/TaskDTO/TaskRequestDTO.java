package app.TaskDTO;

import app.enums.TaskStatus;

public record TaskRequestDTO(
        String title,
        String description,
        TaskStatus status
) {
}
