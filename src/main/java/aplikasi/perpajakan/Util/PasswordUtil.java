package aplikasi.perpajakan.Util;

import java.nio.charset.StandardCharsets;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {
    public static String hash(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password tidak boleh kosong!");
        }

        if (terlaluPanjang(password)) {
            throw new IllegalArgumentException("Password Maksimal 72 Karakter");
        }

        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public static boolean verify(String password, String hashedPassword) {
        if (password == null || password.isBlank() || hashedPassword == null || hashedPassword.isBlank()) {
            return false;
        }

        if (terlaluPanjang(password)) {
            return false;
        }

        return BCrypt.verifyer().verify(password.toCharArray(), hashedPassword).verified;
    }

    public static boolean terlaluPanjang(String password) {
        return password.getBytes(StandardCharsets.UTF_8).length > 72;
    }
}
