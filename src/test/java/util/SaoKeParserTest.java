package util;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SaoKeParserTest {
    @Test
    void parsesQuotedCsvAndSeparatesInvalidAndNonPositiveRows() throws Exception {
        String csv = """
                Ngày giao dịch,Số tiền,Nội dung chuyển khoản,Mã tham chiếu
                01/12/2026,1.234.000,"Thanh toán, căn hộ",REF-001
                02/12/2026,0,Không thu tiền,REF-002
                invalid,500.000,Ngày không hợp lệ,REF-003
                """;

        SaoKeParser.ParseResult result = SaoKeParser.parse(
                new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8)));

        assertEquals(3, result.getTongSoDong());
        assertEquals(1, result.getDanhSach().size());
        assertEquals(1, result.getSoDongBoQua());
        assertEquals(1, result.getSoDongLoi());
        assertEquals(LocalDate.of(2026, 12, 1), result.getDanhSach().get(0).getNgayGiaoDich());
        assertEquals(new BigDecimal("1234000"), result.getDanhSach().get(0).getSoTien());
        assertEquals("Thanh toán, căn hộ", result.getDanhSach().get(0).getNoiDung());
    }

    @Test
    void rejectsCsvWithoutRequiredHeaders() {
        String csv = "customer,amount\nAlice,100";
        ByteArrayInputStream input = new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8));

        Exception exception = assertThrows(Exception.class, () -> SaoKeParser.parse(input));
        assertEquals("Không tìm thấy cột Ngày giao dịch trong file sao kê!", exception.getMessage());
    }
}
