package ricardosornosa.a2025_2026dam2cpmdmloginpersistente;

public class Constantes {
    public static final String USUARIOS = "usuarios";

    public static final String EMAIL = "email";
    public static final String PASSWORD = "password";

    public static String codificar(String password) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < password.length(); i++) {
            sb.append((char) (password.charAt(i) + 1));
        }
        return sb.toString();
    }

    public static String decodificar(String passwordCod) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < passwordCod.length(); i++) {
            sb.append((char) (passwordCod.charAt(i) - 1));
        }
        return sb.toString();
    }
}
