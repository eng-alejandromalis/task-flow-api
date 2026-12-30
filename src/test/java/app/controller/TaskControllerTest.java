package app.controller;

import app.TaskFlowApiApplication;
import app.TaskDTO.TaskResponseDTO;
import app.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import app.service.TaskService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = TaskFlowApiApplication.class)
class TaskControllerTest {

    @Autowired
    TaskController taskController;

    @MockitoBean
    TaskService taskService;

    @Nested
    @DisplayName("Testes do método findAll")
    class FindAll {

        private List<TaskResponseDTO> tasks;

        @BeforeEach
        void setup() {
            tasks = List.of(
                    new TaskResponseDTO(
                            1L, "Tomar café", "Tomar café", TaskStatus.PENDING
                    ),
                    new TaskResponseDTO(
                            2L, "Almoçar", "Almoçar", TaskStatus.PENDING
                    )
            );

            when(taskService.findAll()).thenReturn(tasks);
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            var response = taskController.findAll();

            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar todas as tarefas")
        void shouldReturnAllTasks() {
            var response = taskController.findAll();

            assertEquals(tasks, response.getBody());
            assertEquals(2, response.getBody().size());
        }

        @Test
        @DisplayName("Deve chamar findAll uma única vez")
        void shouldCallFindAllOnce() {
            taskController.findAll();

            verify(taskService, times(1)).findAll();
        }
    }
}