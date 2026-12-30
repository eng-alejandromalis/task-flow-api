package app.TaskDTO;

import app.enums.TaskStatus;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        TaskStatus taskStatus
) {
}
