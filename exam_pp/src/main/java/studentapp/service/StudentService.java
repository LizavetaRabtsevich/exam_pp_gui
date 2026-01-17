package studentapp.service;

import studentapp.model.Student;
import studentapp.model.Grade;

import java.util.*;

public class StudentService {

    private Map<Integer, Student> students;
    private List<Grade> grades;

    public StudentService() {
        students = new HashMap<>();
        grades = new ArrayList<>();
    }

    public void addStudent(int id, String name) {
        students.put(id, new Student(id, name));
    }

    public void addGrade(int studentId, String subject, int grade) {
        if (!students.containsKey(studentId)) {
            throw new IllegalArgumentException("Студент не найден");
        }
        if (grade < 1 || grade > 10) {
            System.out.println("Оценка должна быть от 1 до 5");
            return;
        }
        grades.add(new Grade(studentId, subject, grade));
    }

    public double getAverageGrade(int studentId) {
        int sum = 0;
        int count = 0;

        for (Grade g : grades) {
            if (g.getStudentId() == studentId) {
                sum += g.getGrade();
                count++;
            }
        }

        return count == 0 ? 0 : (double) sum / count;
    }

    public Map<String, Double> getAverageBySubject(int studentId) {

        Map<String, Integer> sum = new HashMap<>();
        Map<String, Integer> count = new HashMap<>();

        for (Grade g : grades) {
            if (g.getStudentId() == studentId) {
                String subject = g.getSubjectName();
                sum.put(subject, sum.getOrDefault(subject, 0) + g.getGrade());
                count.put(subject, count.getOrDefault(subject, 0) + 1);
            }
        }

        Map<String, Double> result = new HashMap<>();
        for (String subject : sum.keySet()) {
            result.put(subject,
                    (double) sum.get(subject) / count.get(subject));
        }

        return result;
    }

    public List<Student> getStudentsAboveAverage(double minAverage) {
        List<Student> result = new ArrayList<>();

        for (Student s : students.values()) {
            if (getAverageGrade(s.getStudentId()) > minAverage) {
                result.add(s);
            }
        }

        return result;
    }

    public Map<Integer, Student> getAllStudents() {
        return students;
    }
}
