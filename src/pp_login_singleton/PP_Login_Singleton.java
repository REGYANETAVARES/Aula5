package pp_login_singleton;

import java.util.Scanner;

public class PP_Login_Singleton {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prova que é Singleton
        Login login1 = Login.getInstance();
        Login login2 = Login.getInstance();
        System.out.println("=== Sistema de Login Singleton ===");
        System.out.println("Mesma instância? " + (login1 == login2));
        System.out.println("----------------------------------");

        System.out.print("Usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        // Gera e exibe o captcha
        String captchaGerado = Captcha.gerar(6);
        System.out.println("Captcha: [ " + captchaGerado + " ]");
        System.out.print("Digite o captcha: ");
        String captchaDigitado = scanner.nextLine();

        Login login = Login.getInstance();
        if (login.autenticar(usuario, senha, captchaDigitado, captchaGerado)) {
            System.out.println("✅ Login realizado! Bem-vindo, " 
                               + login.getUsuarioLogado() + "!");
            System.out.println("Autenticado: " + login.isAutenticado());
            login.logout();
        }

        scanner.close();
    }
}