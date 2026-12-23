package org.edu.lab8.client;

import com.google.gwt.user.client.rpc.AsyncCallback;
import org.edu.lab8.shared.StudentCourse;
import java.util.List;

/**
 * Асинхронный интерфейс сервиса для работы с данными студентов и их курсов.
 * Предоставляет асинхронные методы для взаимодействия с сервером без блокировки UI.
 * Все методы принимают AsyncCallback для обработки результатов и ошибок.
 *
 * @author Lab8
 * @version 1.0
 */
public interface StudentServiceAsync {
    
    /**
     * Асинхронно получает список всех студентов в системе.
     *
     * @param callback callback для обработки результата или ошибки
     */
    void getStudentList(AsyncCallback<List<String>> callback);
    
    /**
     * Асинхронно получает список курсов для указанного студента.
     *
     * @param studentName имя студента, для которого нужно получить курсы
     * @param callback callback для обработки результата или ошибки
     */
    void getStudentCourses(String studentName, AsyncCallback<List<StudentCourse>> callback);
}