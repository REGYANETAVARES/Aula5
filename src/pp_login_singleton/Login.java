package pp_login_singleton;

public class Login {
    private static Login instance;
    private String usuarioLogado;
    private final String usuarioCorreto = "admin";
    private final String senhaCorreta = "1234";
    private boolean autenticado;

    private Login() {
        this.autenticado = false;
    }

    public static synchronized Login getInstance() {
        if (instance == null) {
            instance = new Login();
        }
        return instance;
    }

    public boolean autenticar(String usuario, String senha,
                              String captchaDigitado, String captchaGerado) {
        if (!captchaDigitado.equals(captchaGerado)) {
            System.out.println("❌ Captcha incorreto! Bot detectado.");
            return false;
        }
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            this.usuarioLogado = usuario;
            this.autenticado = true;
            return true;
        }
        System.out.println("❌ Usuário ou senha incorretos.");
        return false;
    }

    public boolean isAutenticado() { return autenticado; }
    public String getUsuarioLogado() { return usuarioLogado; }

    public void logout() {
        this.autenticado = false;
        this.usuarioLogado = null;
        System.out.println("✅ Logout realizado com sucesso.");
    }
}