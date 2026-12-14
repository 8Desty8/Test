//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("ISBN-1", "Кагуя", "Иванов", 2020, 300);
        Book b2 = new Book("ISBN-2", "Хоримия", "Петров", 2018, 450);
        Book b3 = new Book("ISBN-3", "Nisekoi", "Сидоров", 2015, 220);
        Book b4 = new Book("ISBN-4", "Ы", "К", 2022, 180);
        Book b5 = new Book("ISBN-5", "ПП", "Петров", 2019, 350);
        Book b6 = new Book("ISBN-6", "Что-то", "Иванов", 2024, 200);

        library.add(b1);
        library.add(b2);
        library.add(b3);
        library.add(b4);
        library.add(b5);
        library.add(b6);

        System.out.println("Поиск ISBN-2: " + library.findByIsbn("ISBN-2").orElse(null));
        System.out.println("Все книги:");
        library.getAll().forEach(System.out::println);

        System.out.println("Книги Иванов по годам: " + library.titlesByAuthor("Иванов"));
        System.out.println("Группировка по авторам: " + library.groupByAuthor());
        System.out.println("Удаление ISBN-2: " + library.remove("ISBN-2"));
        System.out.println("После удаления: " + library.getAll());

        try {
            new Book("", "Как-то", "Неизвестно", 2020, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            library.add(new Book("ISBN-1", "Дубликат", "?", 2021, 100));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка дубликата: " + e.getMessage());
        }
    }
}