package com.example.todo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class TodoListTest {
    @Test
    void addsTrimmedTasksAndReturnsAnImmutableSnapshot() {
        TodoList tasks = new TodoList();

        tasks.addTask("  Finish pipeline  ");

        List<String> snapshot = tasks.getTasks();
        assertEquals(List.of("Finish pipeline"), snapshot);
        assertThrows(UnsupportedOperationException.class, () -> snapshot.add("Another task"));
    }

    @Test
    void rejectsBlankTaskDescriptions() {
        TodoList tasks = new TodoList();

        assertThrows(IllegalArgumentException.class, () -> tasks.addTask("  "));
    }

    @Test
    void removesTasksUsingOneBasedNumbers() {
        TodoList tasks = new TodoList();
        tasks.addTask("First");
        tasks.addTask("Second");

        assertEquals("First", tasks.removeTask(1));
        assertEquals(List.of("Second"), tasks.getTasks());
    }

//     @Test
//     void rejectsTaskNumbersOutsideTheCurrentList() {
//         TodoList tasks = new TodoList();

//         assertThrows(IllegalArgumentException.class, () -> tasks.removeTask(1));
//     }
// }
