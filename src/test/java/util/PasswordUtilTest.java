package util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordUtilTest {
    @Test
    void verifiesHashedPasswordAndRejectsDifferentPassword() {
        String plainText = "Correct horse battery staple!";
        String hash = PasswordUtil.hash(plainText);

        assertNotEquals(plainText, hash);
        assertTrue(PasswordUtil.verify(plainText, hash));
        assertFalse(PasswordUtil.verify("wrong password", hash));
    }
}
