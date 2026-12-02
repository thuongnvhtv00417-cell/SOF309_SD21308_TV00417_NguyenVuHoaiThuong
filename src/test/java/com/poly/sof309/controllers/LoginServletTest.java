package com.poly.sof309.controllers;

import java.io.PrintWriter;
import java.io.StringWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;
import servlet.LoginServlet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class LoginServletTest {
    @ParameterizedTest
    @DisplayName("Login stops before database access when required credentials are missing")
    @CsvSource({
        "'', 'secret'",
        "'resident.101', ''",
        "'', ''"
    })
    void rejectsMissingCredentials(String username, String password) throws Exception {
        HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        when(request.getParameter("tenDangNhap")).thenReturn(username);
        when(request.getParameter("matKhau")).thenReturn(password);
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        new TestableLoginServlet().post(request, response);

        assertTrue(responseBody.toString().contains("\"success\":false"));
        assertTrue(responseBody.toString().contains("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu."));
        Mockito.verify(response).setContentType("application/json;charset=UTF-8");
    }

    @ParameterizedTest
    @DisplayName("Login redirects to the correct workspace for each role")
    @CsvSource({
        "CD, '', /app/cudan/thong-bao",
        "BQL, '', /app/banquanly/binh-chon",
        "NV, LeTan, /app/letan/su-co",
        "NV, KyThuat, /app/kythuat/cong-viec",
        "NV, KeToan, /app/ketoan/chi-so",
        "NV, BaoVe, /app/baove/dashboard",
        "OTHER, '', /app/index.jsp"
    })
    void redirectsByRole(String role, String department, String expected) {
        assertEquals(expected, LoginServlet.calculateRedirectUrl("/app", role, department));
    }

    private static final class TestableLoginServlet extends LoginServlet {
        private void post(HttpServletRequest request, HttpServletResponse response) throws Exception {
            super.doPost(request, response);
        }
    }
}
