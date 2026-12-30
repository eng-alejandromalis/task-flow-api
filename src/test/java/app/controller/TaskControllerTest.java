package app.controller;

import app.TaskDTO.TaskRequestDTO;
import app.TaskFlowApiApplication;
import app.TaskDTO.TaskResponseDTO;
import app.entity.TaskEntity;
import app.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import app.service.TaskService;

import java.util.List;
import java.util.Optional;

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
            ResponseEntity<List<TaskResponseDTO>> response = taskController.findAll();

            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar todas as tarefas")
        void shouldReturnAllTasks() {
            ResponseEntity<List<TaskResponseDTO>> response = taskController.findAll();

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

    @Nested
    @DisplayName("Testes do método findById")
    class FindById {

        @BeforeEach
        void setup() {
            TaskResponseDTO task = new TaskResponseDTO(
                    1L, "Tomar café", "Tomar café", TaskStatus.PENDING
            );

            when(taskService.findById(1L)).thenReturn(Optional.of(task));
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<TaskResponseDTO> response = taskController.findById(1L);

            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa")
        void shouldReturnTaskFindById() {
            TaskResponseDTO response = taskController.findById(1L).getBody();
            assertEquals(new TaskResponseDTO(1L, "Tomar café", "Tomar café", TaskStatus.PENDING), response);
        }

        @Test
        @DisplayName("Deve chamar findById uma única vez")
        void shouldCallFindByIdce() {
            taskController.findById(1L);

            verify(taskService, times(1)).findById(1L);
        }
    }

    @Nested
    @DisplayName("Testes do método save")
    class Save {

        TaskRequestDTO task = new TaskRequestDTO(
                "Tomar café",
                "Tomar café",
                TaskStatus.PENDING
        );

        TaskResponseDTO response = new TaskResponseDTO(
                1L,
                "Tomar café",
                "Tomar café",
                TaskStatus.PENDING
        );

        @BeforeEach
        void setup() {
            when(taskService.save(task)).thenReturn(response);
        }

        @Test
        @DisplayName("Deve retornar status 201 CREATED")
        void shouldReturnStatus201() {
            ResponseEntity<TaskResponseDTO> result = taskController.save(task);
            assertEquals(HttpStatus.CREATED, result.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa criada")
        void shouldReturnCreatedTask() {
            TaskResponseDTO result = taskController.save(task).getBody();
            assertEquals(response, result);
        }

        @Test
        @DisplayName("Deve chamar save uma única vez")
        void shouldCallSaveOnce() {
            taskController.save(task);
            verify(taskService, times(1)).save(task);
        }
    }

    @Nested
    @DisplayName("Testes do método update")
    class Update {

        TaskRequestDTO task = new TaskRequestDTO(
                "Título",
                "Descrição",
                TaskStatus.PENDING
        );

        TaskResponseDTO response = new TaskResponseDTO(
                1L,
                "Título",
                "Descrição",
                TaskStatus.PENDING
        );

        @BeforeEach
        void setup() {
            when(taskService.update(task, 1L)).thenReturn(response);
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<TaskResponseDTO> response = taskController.update(task, 1L);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa")
        void shouldReturnTaskUpdate() {
            TaskResponseDTO update = taskController.update(task, 1L).getBody();
            assertEquals(response, update);
        }

        @Test
        @DisplayName("Deve chamar update uma única vez")
        void shouldCallUpdateOnce() {
            taskController.update(task, 1L);
            verify(taskService, times(1)).update(task, 1L);
        }
    }

    @Nested
    @DisplayName("Testes do método delete")
    class Delete {

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<Void> result = taskController.delete(1L);
            assertEquals(HttpStatus.OK, result.getStatusCode());
        }

        @Test
        @DisplayName("Deve chamar delete uma única vez")
        void shouldCallDeleteOnce() {
            taskController.delete(1L);
            verify(taskService, times(1)).delete(1L);
        }
    }
}