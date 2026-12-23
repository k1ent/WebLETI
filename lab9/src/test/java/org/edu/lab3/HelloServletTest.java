package org.edu.lab3;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.junit.Test;

public class HelloServletTest {
    @Test
    public void doGetPrintsHelloWorld() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter body = new StringWriter();
        when(response.getWriter()).thenReturn(new PrintWriter(body));

        new HelloServlet().doGet(request, response);

        verify(response).setContentType("text/html;charset=UTF-8");
        verify(response, times(1)).getWriter();
        assertTrue(body.toString().contains("<h1>Hello world</h1>"));
    }
}
