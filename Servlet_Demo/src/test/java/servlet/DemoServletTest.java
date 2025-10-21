package servlet;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DemoServletTest {

    // 1. Khai báo các đối tượng giả lập (Mocks)
    private DemoServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private StringWriter responseWriter;

    @BeforeEach
    void setUp() throws Exception {
        // Khởi tạo các đối tượng giả lập trước mỗi bài test
        servlet = new DemoServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);

        // Tạo StringWriter để "chụp" nội dung mà Servlet ghi ra (PrintWriter)
        responseWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(responseWriter);

        // 2. Thiết lập hành vi của Mock: Khi gọi response.getWriter(), trả về PrintWriter của chúng ta
        when(response.getWriter()).thenReturn(writer);
    }

    @Test
    void testDoGet_ShouldSetContentTypeAndWriteWelcomeMessage() throws Exception {
        // Thực thi phương thức doGet
        servlet.doGet(request, response);

        // Lấy nội dung mà Servlet đã ghi ra
        String actualResponseContent = responseWriter.toString().trim();

        // 3. KIỂM CHỨNG (Verification)

        // Xác minh rằng phương thức setContentType đã được gọi đúng tham số
        verify(response).setContentType("text/html;charset=UTF-8");

        // Xác minh rằng nội dung trả về là chính xác
        assertEquals("Welcome to Servlet", actualResponseContent, "Nội dung trả về phải là 'Welcome to Servlet'");

        // (Tùy chọn) Xác minh rằng không có phương thức nào khác được gọi
        verify(request, never()).getSession();
    }

    // Thêm các bài test khác cho doPost, doPut, v.v...
}