package org.edu.lab8.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import org.edu.lab8.client.StudentService;
import org.edu.lab8.shared.StudentCourse;
import java.util.*;

/**
 * Реализация сервиса для работы с данными студентов и их курсов.
 * Наследуется от RemoteServiceServlet для обработки RPC запросов от клиента.
 * Хранит данные о студентах и их курсах в памяти (in-memory database).
 *
 * @author Lab8
 * @version 1.0
 */
public class StudentServiceImpl extends RemoteServiceServlet implements StudentService {

    /**
     * База данных студентов и их курсов.
     * Ключ - имя студента, значение - список его курсов.
     */
    private Map<String, List<StudentCourse>> studentDatabase;

    /**
     * Получает список всех студентов в системе.
     * Если база данных не инициализирована, выполняет её инициализацию.
     *
     * @return список имен всех студентов в системе
     */
    @Override
    public List<String> getStudentList() {
        if (studentDatabase == null) {
            initializeDatabase();
        }
        return new ArrayList<>(studentDatabase.keySet());
    }

    /**
     * Получает список курсов для указанного студента.
     * Если база данных не инициализирована, выполняет её инициализацию.
     *
     * @param studentName имя студента, для которого нужно получить курсы
     * @return список курсов указанного студента
     * @throws IllegalArgumentException если студент с указанным именем не найден в системе
     */
    @Override
    public List<StudentCourse> getStudentCourses(String studentName) throws IllegalArgumentException {
        if (studentDatabase == null) {
            initializeDatabase();
        }

        List<StudentCourse> courses = studentDatabase.get(studentName);
        if (courses == null) {
            throw new IllegalArgumentException("Студент не найден: " + studentName);
        }
        return courses;
    }

    /**
     * Инициализирует базу данных студентов и их курсов.
     * Создает тестовые данные для трех студентов: Иванова Алексея,
     * Петровой Марии и Сидорова Дмитрия с их соответствующими курсами.
     */
    private void initializeDatabase() {
        studentDatabase = new HashMap<>();

        // Данные для Иванова Алексея
        List<StudentCourse> ivanovCourses = new ArrayList<>();
        ivanovCourses.add(new StudentCourse("Web-программирование", "Проф. Петров", true, 5));
        ivanovCourses.add(new StudentCourse("Базы данных", "Доц. Сидорова", true, 4));
        ivanovCourses.add(new StudentCourse("Машинное обучение", "Проф. Козлов", false, 0));
        studentDatabase.put("Иванов Алексей", ivanovCourses);

        // Данные для Петровой Марии
        List<StudentCourse> petrovaCourses = new ArrayList<>();
        petrovaCourses.add(new StudentCourse("Web-программирование", "Проф. Петров", true, 5));
        petrovaCourses.add(new StudentCourse("Алгоритмы и структуры данных", "Доц. Николаев", false, 0));
        studentDatabase.put("Петрова Мария", petrovaCourses);

        // Данные для Сидорова Дмитрия
        List<StudentCourse> sidorovCourses = new ArrayList<>();
        sidorovCourses.add(new StudentCourse("Базы данных", "Доц. Сидорова", true, 3));
        sidorovCourses.add(new StudentCourse("Операционные системы", "Проф. Васильев", true, 4));
        sidorovCourses.add(new StudentCourse("Компьютерные сети", "Доц. Федоров", false, 0));
        studentDatabase.put("Сидоров Дмитрий", sidorovCourses);
    }
}