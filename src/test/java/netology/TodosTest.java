package netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(1, "Позвонить маме");
        Epic epic = new Epic(2, new String[]{"Молоко", "Хлеб"});
        Meeting meeting = new Meeting(
                3,
                "Обсуждение проекта",
                "Нетология",
                "Понедельник"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindSeveralTasks() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(1, "Купить Молоко");
        Epic epic = new Epic(2, new String[]{"Молоко", "Хлеб"});
        Meeting meeting = new Meeting(
                3,
                "Обсуждение проекта",
                "Нетология",
                "Понедельник"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindOneTask() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(1, "Позвонить маме");
        Epic epic = new Epic(2, new String[]{"Молоко", "Хлеб"});

        todos.add(simpleTask);
        todos.add(epic);

        Task[] expected = {epic};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnEmptyArrayWhenNoTasksFound() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(1, "Позвонить маме");
        Epic epic = new Epic(2, new String[]{"Молоко", "Хлеб"});

        todos.add(simpleTask);
        todos.add(epic);

        Task[] expected = {};
        Task[] actual = todos.search("Java");

        assertArrayEquals(expected, actual);
    }
}
