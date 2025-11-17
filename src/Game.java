import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Droid> droids = new ArrayList<>();

    public void startMenu() {
        while (true) {
            System.out.println("\n МЕНЮ ");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список дроїдів");
            System.out.println("3. Бій 1 на 1");
            System.out.println("4. Бій команда на команду");
            System.out.println("5. Вийти");
            System.out.print("Ваш вибір: ");

            int choice = scanner.nextInt();
            if (choice == 1) {
                createDroid();
            } else if (choice == 2) {
                showDroids();
            } else if (choice == 3) {
                fightOneOnOne();
            } else if (choice == 4) {
                teamFight();
            } else if (choice == 5) {
                System.out.println("Вихід...");
                return;
            } else {
                System.out.println("Невірний вибір!");
            }
        }
    }

    //  створення дроїда
    private void createDroid() {
        System.out.println("Оберіть тип дроїда:");
        System.out.println("1. Звичайний");
        System.out.println("2. Танк"); // Змінено
        System.out.println("3. Швидкісний"); // Змінено

        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введіть ім'я: ");
        String name = scanner.nextLine();

        Droid droid = null;

        if (type == 1) {
            droid = new Droid(name, 100, 20);
        } else if (type == 2) {
            droid = new Tank(name); // <-- Оновлено
        } else if (type == 3) {
            droid = new Speed(name); // <-- Оновлено
        }

        if (droid != null) {
            droids.add(droid);
            System.out.println("Дроїда створено!");
        } else {
            System.out.println("Невірний тип дроїда!");
        }
    }

    //  список дроїдів
    private void showDroids() {
        if (droids.isEmpty()) {
            System.out.println("Немає створених дроїдів.");
            return;
        }
        System.out.println(" СПИСОК ДРОЇДІВ ");
        for (int i = 0; i < droids.size(); i++) {
            System.out.println((i + 1) + ". " + droids.get(i));
        }
    }

    //  1 на 1
    private void fightOneOnOne() {
        if (droids.size() < 2) {
            System.out.println("Недостатньо дроїдів!");
            return;
        }

        showDroids();
        System.out.print("Оберіть дроїда 1: ");
        int a = scanner.nextInt() - 1;
        System.out.print("Оберіть дроїда 2: ");
        int b = scanner.nextInt() - 1;

        if (a < 0 || a >= droids.size() || b < 0 || b >= droids.size() || a == b) {
            System.out.println("Невірний вибір дроїда або обрано одного і того ж дроїда!");
            return;
        }

        Droid d1 = droids.get(a).copy();
        Droid d2 = droids.get(b).copy();

        System.out.println("\n БІЙ ПОЧАВСЯ: " + d1.name + " vs " + d2.name);

        while (d1.isAlive() && d2.isAlive()) {
            d1.attack(d2);
            if (!d2.isAlive()) break;
            d2.attack(d1);
        }

        System.out.println("\n РЕЗУЛЬТАТ ");
        System.out.println("Переможець: " + (d1.isAlive() ? d1.name : d2.name));
    }

    //  команда на команду
    private void teamFight() {
        if (droids.size() < 4) {
            System.out.println("Потрібно мінімум 4 дроїди!");
            return;
        }

        List<Droid> team1 = new ArrayList<>();
        List<Droid> team2 = new ArrayList<>();

        System.out.println(" Формування команд ");
        showDroids();

        System.out.println("Виберіть 2 дроїди для команди 1 (по індексу):");
        team1.add(droids.get(scanner.nextInt() - 1).copy());
        team1.add(droids.get(scanner.nextInt() - 1).copy());

        System.out.println("Виберіть 2 дроїди для команди 2 (по індексу):");
        team2.add(droids.get(scanner.nextInt() - 1).copy());
        team2.add(droids.get(scanner.nextInt() - 1).copy());

        System.out.println("\n БІЙ КОМАНДА НА КОМАНДУ ");
        Random random = new Random();

        while (!team1.isEmpty() && !team2.isEmpty()) {
            Droid a = team1.get(random.nextInt(team1.size()));
            Droid b = team2.get(random.nextInt(team2.size()));

            System.out.println(a.name + " атакує " + b.name);
            a.attack(b);
            if (!b.isAlive()) {
                System.out.println(b.name + " знищено!");
                team2.remove(b);
            }

            if (team2.isEmpty()) break;

            System.out.println(b.name + " атакує " + a.name);
            b.attack(a);
            if (!a.isAlive()) {
                System.out.println(a.name + " знищено!");
                team1.remove(a);
            }
        }
        System.out.println("\n РЕЗУЛЬТАТ ");
        System.out.println("Перемогла команда " + (team1.isEmpty() ? "2" : "1"));
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.startMenu();
    }
}