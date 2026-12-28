package dto.TaskDTO;

import enums.TaskStatus;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        TaskStatus taskStatus
) {
}
