package com.poly.sof309.controllers;

import dao.CuDanDAO;
import dao.TaiKhoanDAO;
import entity.CuDan;
import entity.TaiKhoan;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import servlet.LoginServlet;
import util.PasswordUtil;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class AuthControllerTest {
    private static final String PASSWORD = "ValidPass123!";
    private TaiKhoanDAO taiKhoanDAO;
    private CuDanDAO cuDanDAO;
    private TestableLoginServlet loginServlet;

    @BeforeEach
    void setUp() {
        taiKhoanDAO = Mockito.mock(TaiKhoanDAO.class);
        cuDanDAO = Mockito.mock(CuDanDAO.class);
        loginServlet = new TestableLoginServlet(taiKhoanDAO, cuDanDAO);
    }

    @Test
    @DisplayName("Unknown account is rejected by the real login servlet")
    void rejectsUnknownAccount() throws Exception {
        when(taiKhoanDAO.findByTenDangNhap("missing.user")).thenReturn(null);

        String response = postLogin("missing.user", PASSWORD, null, null);

        assertTrue(response.contains("\"success\":false"));
        assertTrue(response.contains("Tên đăng nhập không tồn tại."));
        verifyNoInteractions(cuDanDAO);
    }

    @Test
    @DisplayName("Locked account is rejected before password verification")
    void rejectsLockedAccount() throws Exception {
        TaiKhoan account = account("resident.101", "CD", null, "Khoa");
        when(taiKhoanDAO.findByTenDangNhap("resident.101")).thenReturn(account);

        String response = postLogin("resident.101", PASSWORD, "cudan", null);

        assertTrue(response.contains("\"success\":false"));
        assertTrue(response.contains("Tài khoản của bạn đã bị khóa."));
        verifyNoInteractions(cuDanDAO);
    }

    @Test
    @DisplayName("Incorrect password is rejected by the real login servlet")
    void rejectsIncorrectPassword() throws Exception {
        TaiKhoan account = account("resident.101", "CD", null, "HoatDong");
        when(taiKhoanDAO.findByTenDangNhap("resident.101")).thenReturn(account);

        String response = postLogin("resident.101", "wrong-password", "cudan", null);

        assertTrue(response.contains("\"success\":false"));
        assertTrue(response.contains("Mật khẩu không chính xác."));
        verifyNoInteractions(cuDanDAO);
    }

    @Test
    @DisplayName("Selected login role must match the account role")
    void rejectsMismatchedRole() throws Exception {
        TaiKhoan account = account("resident.101", "CD", null, "HoatDong");
        when(taiKhoanDAO.findByTenDangNhap("resident.101")).thenReturn(account);

        String response = postLogin("resident.101", PASSWORD, "banquanly", null);

        assertTrue(response.contains("\"success\":false"));
        assertTrue(response.contains("Tên đăng nhập hoặc mật khẩu không đúng!"));
        verifyNoInteractions(cuDanDAO);
    }

    @Test
    @DisplayName("Resident without an assigned apartment cannot sign in")
    void rejectsResidentWithoutApartment() throws Exception {
        TaiKhoan account = account("resident.101", "CD", null, "HoatDong");
        when(taiKhoanDAO.findByTenDangNhap("resident.101")).thenReturn(account);
        when(cuDanDAO.findByMaTaiKhoan(account.getId())).thenReturn(null);

        String response = postLogin("resident.101", PASSWORD, "cudan", null);

        assertTrue(response.contains("\"success\":false"));
        assertTrue(response.contains("Tài khoản cư dân chưa được gán với căn hộ nào."));
    }

    @Test
    @DisplayName("Valid resident login creates the expected session and redirect")
    void createsResidentSessionAfterSuccessfulLogin() throws Exception {
        TaiKhoan account = account("resident.101", "CD", null, "HoatDong");
        CuDan resident = new CuDan();
        resident.setId(17);
        resident.setMaCanHo(101);
        resident.setHoTen("Nguyễn An");
        HttpSession session = Mockito.mock(HttpSession.class);
        when(taiKhoanDAO.findByTenDangNhap("resident.101")).thenReturn(account);
        when(cuDanDAO.findByMaTaiKhoan(account.getId())).thenReturn(resident);

        String response = postLogin("resident.101", PASSWORD, "cudan", session);

        assertTrue(response.contains("\"success\":true"));
        assertTrue(response.contains("\"redirectUrl\":\"/polybuilding/cudan/thong-bao\""));
        verify(session).setAttribute("idTaiKhoan", account.getId());
        verify(session).setAttribute("tenDangNhap", "resident.101");
        verify(session).setAttribute("vaiTro", "CD");
        verify(session).setAttribute("hoTen", "Nguyễn An");
        verify(session).setAttribute("maCuDan", 17);
        verify(session).setAttribute("maCanHo", 101);
    }

    private TaiKhoan account(String username, String role, String department, String status) {
        TaiKhoan account = new TaiKhoan();
        account.setId(41);
        account.setTenDangNhap(username);
        account.setMatKhau(PasswordUtil.hash(PASSWORD));
        account.setVaiTro(role);
        account.setBoPhanCode(department);
        account.setTrangThaiHoatDong(status);
        return account;
    }

    private String postLogin(String username, String password, String role, HttpSession session)
            throws Exception {
        HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        when(request.getParameter("tenDangNhap")).thenReturn(username);
        when(request.getParameter("matKhau")).thenReturn(password);
        when(request.getParameter("vaiTro")).thenReturn(role);
        when(request.getContextPath()).thenReturn("/polybuilding");
        if (session != null) {
            when(request.getSession(true)).thenReturn(session);
        }
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        loginServlet.post(request, response);
        return responseBody.toString();
    }

    private static final class TestableLoginServlet extends LoginServlet {
        private TestableLoginServlet(TaiKhoanDAO taiKhoanDAO, CuDanDAO cuDanDAO) {
            super(taiKhoanDAO, cuDanDAO);
        }

        private void post(HttpServletRequest request, HttpServletResponse response) throws Exception {
            super.doPost(request, response);
        }
    }
}
