package aplikasi.perpajakan.Util;

import aplikasi.perpajakan.Model.Petugas;

public class Session {
    private static Petugas petugas;

    private Session() {
    }

    public static void mulai(Petugas p) {
        petugas = p;
    }

    public static void akhir() {
        petugas = null;
    }

    public static Petugas getPetugas() {
        return petugas;
    }

    public static boolean punyaRole(String... roles) {
        if (petugas == null || roles == null) {
            return false;
        }

        for (String role : roles) {
            if (role != null && petugas.getRole().equalsIgnoreCase(role.trim())) {
                return true;
            }
        }
        return false;
    }
}
