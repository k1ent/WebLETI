package org.edu.lab8.shared;

import java.io.Serializable;

/**
 * Класс, представляющий учебный курс студента.
 * Содержит информацию о названии курса, преподавателе, статусе завершения и оценке.
 * Реализует интерфейс Serializable для передачи данных между клиентом и сервером в GWT.
 *
 * @author Lab8
 * @version 1.0
 */
public class StudentCourse implements Serializable {
    /** Версия сериализации для обеспечения совместимости. */
    private static final long serialVersionUID = 1L;
    
    /** Название учебного курса. */
    private String courseName;
    
    /** ФИО преподавателя курса. */
    private String instructor;
    
    /** Флаг, указывающий, завершен ли курс. */
    private boolean completed;
    
    /** Оценка за курс (от 1 до 5). Значение 0 означает, что курс не завершен. */
    private int grade;

    /**
     * Пустой конструктор, необходимый для GWT сериализации.
     */
    public StudentCourse() {
        // Пустой конструктор для GWT
    }

    /**
     * Конструктор с параметрами для создания объекта курса студента.
     *
     * @param courseName название учебного курса
     * @param instructor ФИО преподавателя курса
     * @param completed флаг завершения курса (true - завершен, false - в процессе)
     * @param grade оценка за курс (от 1 до 5, 0 если курс не завершен)
     */
    public StudentCourse(String courseName, String instructor, boolean completed, int grade) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.completed = completed;
        this.grade = grade;
    }

    /**
     * Возвращает название учебного курса.
     *
     * @return название курса
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Устанавливает название учебного курса.
     *
     * @param courseName название курса для установки
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    /**
     * Возвращает ФИО преподавателя курса.
     *
     * @return ФИО преподавателя
     */
    public String getInstructor() {
        return instructor;
    }

    /**
     * Устанавливает ФИО преподавателя курса.
     *
     * @param instructor ФИО преподавателя для установки
     */
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    /**
     * Проверяет, завершен ли курс.
     *
     * @return true если курс завершен, false если курс в процессе
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Устанавливает статус завершения курса.
     *
     * @param completed флаг завершения курса (true - завершен, false - в процессе)
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /**
     * Возвращает оценку за курс.
     *
     * @return оценка за курс (от 1 до 5, 0 если курс не завершен)
     */
    public int getGrade() {
        return grade;
    }

    /**
     * Устанавливает оценку за курс.
     *
     * @param grade оценка за курс (от 1 до 5, 0 если курс не завершен)
     */
    public void setGrade(int grade) {
        this.grade = grade;
    }
}