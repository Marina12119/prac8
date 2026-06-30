import java.util.ArrayList;
import java.util.Collections;

public class TodoList {
    public static void main(String[] args) {
        // 1. Создание ArrayList<String> для хранения задач
        ArrayList<String> tasks = new ArrayList<>();

        // 2. Добавление в список 3 задач
        tasks.add("Сдать лабораторную по Java");
        tasks.add("Поиграть в Minecraft с другом");
        tasks.add("Заказать пиццу с халапеньо");

        // 3. Вывод всех задач на экран
        System.out.println("--- Список задач после добавления ---");
        printTasks(tasks);

        // 4. Удаление второй задачи
        // В Java индексация начинается с 0, поэтому вторая задача имеет индекс 1
        System.out.println("\nУдаляем вторую задачу: \"" + tasks.get(1) + "\"");
        tasks.remove(1);

        // Выведем список снова, чтобы убедиться в удалении
        System.out.println("\n--- Список задач после удаления ---");
        printTasks(tasks);

        // 5. Проверка, есть ли в списке задача "Ваша задача"
        System.out.println("\n--- Проверка наличия задач ---");
        String searchTask = "Ваша задача";
        if (tasks.contains(searchTask)) {
            System.out.println("Задача \"" + searchTask + "\" найдена в списке!");
        } else {
            System.out.println("Задачи \"" + searchTask + "\" в списке нет.");
        }

        // Проверим для интереса ту, которая точно есть
        if (tasks.contains("Сдать лабораторную по Java")) {
            System.out.println("Задача \"Сдать лабораторную по Java\" на месте.");
        }

        // 6. Сортировка списка по алфавиту
        Collections.sort(tasks);

        // Финальный вывод отсортированного списка
        System.out.println("\n--- Отсортированный по алфавиту список ---");
        printTasks(tasks);
    }

    // Вспомогательный метод для красивого вывода списка на экран
    public static void printTasks(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }
}