package studentapp.console;

import studentapp.service.StudentService;
import studentapp.model.Student;

import java.util.Map;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Добавить студента");
            System.out.println("2. Добавить оценку");
            System.out.println("3. Средний балл по предметам");
            System.out.println("4. Студенты с баллом выше заданного");
            System.out.println("5. Выход");

            System.out.print("Выбор: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("ID студента: ");
                    int id = scanner.nextInt();
                    System.out.print("Имя студента: ");
                    String name = scanner.next();
                    service.addStudent(id, name);
                    System.out.println("Студент добавлен");
                }

                case 2 -> {
                    System.out.print("ID студента: ");
                    int id = scanner.nextInt();
                    System.out.print("Предмет: ");
                    String subject = scanner.next();
                    System.out.print("Оценка: ");
                    int grade = scanner.nextInt();
                    service.addGrade(id, subject, grade);
                    System.out.println("Оценка добавлена");
                }

                case 3 -> {
                    System.out.print("ID студента: ");
                    int id = scanner.nextInt();

                    Map<String, Double> averages =
                            service.getAverageBySubject(id);

                    if (averages.isEmpty()) {
                        System.out.println("Оценок нет");
                    } else {
                        System.out.println("Средний балл по предметам:");
                        for (var entry : averages.entrySet()) {
                            System.out.println(
                                    entry.getKey() + ": " + entry.getValue()
                            );
                        }
                    }
                }

                case 4 -> {
                    System.out.print("Минимальный средний балл: ");
                    double min = scanner.nextDouble();

                    for (Student s : service.getStudentsAboveAverage(min)) {
                        System.out.println(
                                s.getName() + " (ID=" + s.getStudentId() + ")"
                        );
                    }
                }

                case 5 -> {
                    System.out.println("Выход...");
                    System.exit(0);
                }

                default -> System.out.println("Неверный выбор");
            }
        }
    }
}
