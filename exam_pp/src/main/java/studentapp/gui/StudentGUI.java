package studentapp.gui;

import studentapp.service.StudentService;
import studentapp.model.Student;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class StudentGUI extends JFrame {

    private StudentService service;

    public StudentGUI() {
        service = new StudentService();

        setTitle("Учет студентов и оценок");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1));

        JButton btnAddStudent = new JButton("Добавить студента");
        JButton btnAddGrade = new JButton("Добавить оценку");
        JButton btnAverage = new JButton("Средний балл по предметам");
        JButton btnAbove = new JButton("Студенты с баллом выше");
        JButton btnExit = new JButton("Выход");

        btnAddStudent.addActionListener(e -> addStudent());
        btnAddGrade.addActionListener(e -> addGrade());
        btnAverage.addActionListener(e -> showAverageBySubject());
        btnAbove.addActionListener(e -> showAbove());
        btnExit.addActionListener(e -> System.exit(0));

        add(btnAddStudent);
        add(btnAddGrade);
        add(btnAverage);
        add(btnAbove);
        add(btnExit);
    }

    private void addStudent() {
        int id = Integer.parseInt(
                JOptionPane.showInputDialog("ID студента"));
        String name = JOptionPane.showInputDialog("Имя студента");
        service.addStudent(id, name);
        JOptionPane.showMessageDialog(this, "Студент добавлен");
    }

    private void addGrade() {
        int id = Integer.parseInt(
                JOptionPane.showInputDialog("ID студента"));
        String subject = JOptionPane.showInputDialog("Предмет");
        int grade = Integer.parseInt(
                JOptionPane.showInputDialog("Оценка"));
        service.addGrade(id, subject, grade);
        JOptionPane.showMessageDialog(this, "Оценка добавлена");
    }

    private void showAverageBySubject() {
        int id = Integer.parseInt(
                JOptionPane.showInputDialog("ID студента"));

        Map<String, Double> averages =
                service.getAverageBySubject(id);

        if (averages.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Оценок нет");
            return;
        }

        StringBuilder sb = new StringBuilder(
                "Средний балл по предметам:\n");

        for (var entry : averages.entrySet()) {
            sb.append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void showAbove() {
        double min = Double.parseDouble(
                JOptionPane.showInputDialog("Минимальный балл"));

        StringBuilder sb = new StringBuilder();

        for (Student s : service.getStudentsAboveAverage(min)) {
            sb.append(s.getName())
                    .append(" (ID=").append(s.getStudentId()).append(")\n");
        }

        JOptionPane.showMessageDialog(this,
                sb.length() == 0
                        ? "Нет таких студентов"
                        : sb.toString());
    }

    public static void main(String[] args) {
        new StudentGUI().setVisible(true);
    }
}
