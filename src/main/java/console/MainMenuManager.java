package console;

import models.User;
import services.UserService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainMenuManager {
    private final Scanner scanner;
    private final UserService userService;
    private boolean running;

    public MainMenuManager(UserService userService) {
        this.userService = userService;
        scanner = new Scanner(System.in);
        running = true;
    }

    public void start() {
        System.out.println("\n||=== Программа \"DB USER\" ===||\n");
        while (running) {
            printMenu();
            switch (getIntInput()) {
                case 1 -> createUser();
                case 2 -> findUserById();
                case 3 -> printAllUsers();
                case 4 -> updateUser();
                case 5 -> deleteUser();
                case 0 -> {
                    running = false;
                    System.out.println("||=== ПРОГРАММА ЗАВЕРШЕНА ===||");
                }
                default -> System.out.println("\nНеизвестная команда, попробуйте снова\n");
            }
        }
    }

    private void deleteUser() {
        System.out.println("Для удаления введите Id объекта:");
        Long id = getLongInput();
        Optional<User> user = userService.getUserById(id);
        user.ifPresentOrElse(
                u -> {
                    userService.deleteUser(u);
                    System.out.println("Объект " + u + " удалён");
                },
                () -> System.out.format("Объект с Id %d не найден\n", id)
        );
    }

    private void updateUser() {
        System.out.println("Введите Id обновляемого объекта:");
        Long id = getLongInput();
        Optional<User> oUser = userService.getUserById(id);
        if (oUser.isPresent()) {
            User user = oUser.get();
            System.out.println("Текущие данные:\n\t" + user);

            System.out.println("Введите новое имя (для сохранения текущего просто нажмите Enter):");
            String name = scanner.nextLine();
            if (!name.isEmpty())
                user.setName(name);

            int age;
            do {
                System.out.format("Введите новый возраст (для сохранения текущего введите \"%d\"):\n", user.getAge());
                age = getIntInput();
            } while (age < 0);
            user.setAge(age);

            System.out.println("Введите новый email (для сохранения текущего просто нажмите Enter):");
            String email = scanner.nextLine();
            if (!email.isEmpty())
                user.setEmail(email);

            userService.updateUser(user);
            System.out.println("Данные обновлены, объект:\n\t" + user);
        } else {
            System.out.format("Объект с Id %d не найден\n\n", id);
        }
    }

    private void printAllUsers() {
        List<User> users = userService.getAllUsers();
        if (!users.isEmpty()) {
            for (User u : users)
                System.out.println(u);
        } else {
            System.out.println("В базе данных нет объектов\n");
        }
    }

    private void findUserById() {
        System.out.println("Введите Id объекта:");
        Long id = getLongInput();
        Optional<User> user = userService.getUserById(id);
        user.ifPresentOrElse(
                u -> System.out.format("Объект с Id %d: \n\t%s\n", id, u),
                () -> System.out.format("Объект с Id %d не найден\n", id)
        );
    }

    private void createUser() {
        System.out.println("Введите имя:");
        String name = scanner.nextLine();

        int age;
        do {
            System.out.println("Введите возраст:");
            age = getIntInput();
        } while (age < 0);

        System.out.println("Введите email:");
        String email = scanner.nextLine();

        User user = new User(name, age, email);
        userService.saveUser(user);
        System.out.format("Объект %s добавлен\n", user);
    }

    private int getIntInput() {
        try {
            int in = scanner.nextInt();
            scanner.nextLine();
            return in;
        } catch (InputMismatchException e) {
            System.err.println("\nСимвол неизвестен: " + e + "\n");
            scanner.nextLine();
        }
        return -1;
    }

    private Long getLongInput() {
        try {
            Long in = scanner.nextLong();
            scanner.nextLine();
            return in;
        } catch (InputMismatchException e) {
            System.err.println("\nСимвол неизвестен: " + e + "\n");
            scanner.nextLine();
        }
        return null;
    }

    private void printMenu() {
        System.out.println("Для выбора действия нажмите соответствующую клавишу:");
        System.out.println("\t- 1. Создать пользователя");
        System.out.println("\t- 2. Найти пользователя по ID");
        System.out.println("\t- 3. Показать всех пользователей");
        System.out.println("\t- 4. Обновить пользователя");
        System.out.println("\t- 5. Удалить пользователя");
        System.out.println("\t- 0. Выход");
    }

}
