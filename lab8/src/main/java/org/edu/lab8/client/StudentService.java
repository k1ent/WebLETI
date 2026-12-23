package org.edu.lab8.client;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import org.edu.lab8.shared.StudentCourse;
import java.util.List;

/**
 * Интерфейс удаленного сервиса для работы с данными студентов и их курсов.
 * Определяет методы для получения списка студентов и информации об их курсах.
 * Используется в GWT приложении для связи между клиентом и сервером.
 *
 * @author Lab8
 * @version 1.0
 */
@RemoteServiceRelativePath("studentService")
public interface StudentService extends RemoteService {
    
    /**
     * Получает список всех студентов в системе.
     *
     * @return список имен студентов
     */
    List<String> getStudentList();
    
    /**
     * Получает список курсов для указанного студента.
     *
     * @param studentName имя студента, для которого нужно получить курсы
     * @return список курсов студента
     * @throws IllegalArgumentException если студент с указанным именем не найден в системе
     */
    List<StudentCourse> getStudentCourses(String studentName) throws IllegalArgumentException;
}