package pp_login_singleton;



import java.util.Random;

public class Captcha {
    private static final String CARACTERES =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz" +
        "0123456789!@#$%&*";

    public static String gerar(int tamanho) {
        Random random = new Random();
        StringBuilder captcha = new StringBuilder();
        for (int i = 0; i < tamanho; i++) {
            captcha.append(
                CARACTERES.charAt(random.nextInt(CARACTERES.length()))
            );
        }
        return captcha.toString();
    }
}