package org.edu.lab3;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.junit.Test;

public class LocaleServletTest {
    private String run(String lang) throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter body = new StringWriter();
        when(request.getParameter("lang")).thenReturn(lang);
        when(response.getWriter()).thenReturn(new PrintWriter(body));

        new LocaleServlet().doGet(request, response);

        verify(request).getParameter("lang");
        verify(response).setContentType("text/html;charset=UTF-8");
        return body.toString();
    }

    @Test
    public void russianPage() throws Exception {
        String html = run("ru");
        assertTrue(html.contains("Привет, пользователь!"));
        assertTrue(html.contains("?lang=en"));
    }

    @Test
    public void englishPage() throws Exception {
        String html = run("en");
        assertTrue(html.contains("Hello, user!"));
        assertTrue(html.contains("?lang=ru"));
    }

    @Test
    public void englishByDefault() throws Exception {
        assertTrue(run(null).contains("Hello, user!"));
    }
}
