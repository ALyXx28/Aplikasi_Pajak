package aplikasi.perpajakan.Util;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {
    public static String hash(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password tidak boleh kosong!");
        }
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public static boolean verify(String password, String hashedPassword) {
        if (password == null || password.isBlank() || hashedPassword == null || hashedPassword.isBlank()) {
            return false;
        }
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), hashedPassword);

        return result.verified;
    }
}
