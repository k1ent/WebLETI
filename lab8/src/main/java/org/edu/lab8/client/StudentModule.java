package org.edu.lab8.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.core.client.GWT;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.user.cellview.client.CellTable;
import com.google.gwt.user.cellview.client.TextColumn;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.*;
import org.edu.lab8.shared.StudentCourse;
import java.util.List;

/**
 * Главный модуль GWT приложения для управления учебными курсами студентов.
 * Реализует интерфейс EntryPoint и является точкой входа в приложение.
 * Предоставляет пользовательский интерфейс для просмотра списка студентов
 * и информации об их курсах.
 *
 * @author Lab8
 * @version 1.0
 */
public class StudentModule implements EntryPoint {

    /**
     * Асинхронный сервис для взаимодействия с сервером.
     * Создается с помощью GWT.create() для правильной работы в GWT приложении.
     */
    private final StudentServiceAsync studentService = GWT.create(StudentService.class);

    /** Выпадающий список для выбора студента. */
    private ListBox studentListBox;
    
    /** Кнопка для загрузки курсов выбранного студента. */
    private Button getCoursesButton;
    
    /** Метка для отображения сообщений об ошибках. */
    private Label errorLabel;
    
    /** Таблица для отображения курсов студента. */
    private CellTable<StudentCourse> coursesTable;

    /**
     * Точка входа в приложение. Вызывается автоматически при загрузке модуля.
     * Инициализирует пользовательский интерфейс, настраивает обработчики событий
     * и загружает список студентов.
     */
    public void onModuleLoad() {
        initializeUI();
        setupEventHandlers();
        loadStudents();
    }

    /**
     * Инициализирует пользовательский интерфейс приложения.
     * Создает основные компоненты: заголовок, панель выбора студента,
     * метку для ошибок и таблицу курсов. Добавляет все компоненты в корневой контейнер.
     */
    private void initializeUI() {
        // Создание основного контейнера
        VerticalPanel mainPanel = new VerticalPanel();
        mainPanel.setSpacing(10);

        // Заголовок
        Label titleLabel = new Label("Система управления учебными курсами студентов");
        titleLabel.setStyleName("gwt-Label-Title");
        mainPanel.add(titleLabel);

        // Выбор студента
        HorizontalPanel studentPanel = new HorizontalPanel();
        studentPanel.setSpacing(5);

        studentPanel.add(new Label("Выберите студента:"));
        studentListBox = new ListBox();
        studentListBox.setWidth("250px");
        studentPanel.add(studentListBox);

        getCoursesButton = new Button("Показать курсы");
        studentPanel.add(getCoursesButton);

        mainPanel.add(studentPanel);

        // Сообщения об ошибках
        errorLabel = new Label();
        errorLabel.setStyleName("errorLabel");
        mainPanel.add(errorLabel);

        // Таблица для курсов
        coursesTable = createCoursesTable();
        ScrollPanel scrollPanel = new ScrollPanel(coursesTable);
        scrollPanel.setSize("600px", "300px");
        mainPanel.add(scrollPanel);

        RootPanel.get("app").add(mainPanel);
    }

    /**
     * Создает и настраивает таблицу для отображения курсов студента.
     * Таблица содержит четыре колонки: название курса, преподаватель, статус и оценка.
     *
     * @return настроенная таблица курсов
     */
    private CellTable<StudentCourse> createCoursesTable() {
        CellTable<StudentCourse> table = new CellTable<>();
        table.setWidth("100%");

        // Колонка "Название курса"
        TextColumn<StudentCourse> courseColumn = new TextColumn<StudentCourse>() {
            @Override
            public String getValue(StudentCourse course) {
                return course.getCourseName();
            }
        };
        table.addColumn(courseColumn, "Название курса");

        // Колонка "Преподаватель"
        TextColumn<StudentCourse> instructorColumn = new TextColumn<StudentCourse>() {
            @Override
            public String getValue(StudentCourse course) {
                return course.getInstructor();
            }
        };
        table.addColumn(instructorColumn, "Преподаватель");

        // Колонка "Статус"
        TextColumn<StudentCourse> statusColumn = new TextColumn<StudentCourse>() {
            @Override
            public String getValue(StudentCourse course) {
                return course.isCompleted() ? "Завершен" : "В процессе";
            }
        };
        table.addColumn(statusColumn, "Статус");

        // Колонка "Оценка"
        TextColumn<StudentCourse> gradeColumn = new TextColumn<StudentCourse>() {
            @Override
            public String getValue(StudentCourse course) {
                return course.isCompleted() ? String.valueOf(course.getGrade()) : "-";
            }
        };
        table.addColumn(gradeColumn, "Оценка");

        return table;
    }

    /**
     * Настраивает обработчики событий для элементов пользовательского интерфейса.
     * Устанавливает обработчик клика на кнопку "Показать курсы".
     */
    private void setupEventHandlers() {
        getCoursesButton.addClickHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                getCoursesForSelectedStudent();
            }
        });
    }

    /**
     * Загружает список студентов с сервера и заполняет выпадающий список.
     * В случае ошибки отображает сообщение об ошибке.
     */
    private void loadStudents() {
        studentService.getStudentList(new AsyncCallback<List<String>>() {
            @Override
            public void onFailure(Throwable caught) {
                showError("Ошибка загрузки списка студентов: " + caught.getMessage());
            }

            @Override
            public void onSuccess(List<String> result) {
                studentListBox.clear();
                for (String student : result) {
                    studentListBox.addItem(student);
                }
                clearError();
            }
        });
    }

    /**
     * Загружает курсы для выбранного студента с сервера и отображает их в таблице.
     * Проверяет, что студент выбран перед отправкой запроса.
     * В случае ошибки отображает сообщение об ошибке.
     */
    private void getCoursesForSelectedStudent() {
        int selectedIndex = studentListBox.getSelectedIndex();
        if (selectedIndex == -1) {
            showError("Пожалуйста, выберите студента");
            return;
        }

        String studentName = studentListBox.getValue(selectedIndex);

        studentService.getStudentCourses(studentName, new AsyncCallback<List<StudentCourse>>() {
            @Override
            public void onFailure(Throwable caught) {
                showError("Ошибка загрузки списка курсов: " + caught.getMessage());
            }

            @Override
            public void onSuccess(List<StudentCourse> result) {
                clearError();
                coursesTable.setRowData(result);
            }
        });
    }

    /**
     * Отображает сообщение об ошибке в метке ошибок.
     *
     * @param message текст сообщения об ошибке для отображения
     */
    private void showError(String message) {
        errorLabel.setText(message);
    }

    /**
     * Очищает метку ошибок, удаляя текущее сообщение.
     */
    private void clearError() {
        errorLabel.setText("");
    }
}