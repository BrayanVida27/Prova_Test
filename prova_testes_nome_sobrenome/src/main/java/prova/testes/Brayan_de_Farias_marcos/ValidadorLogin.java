package prova.testes.Brayan_de_Farias_marcos;

public class ValidadorLogin {

    public boolean autenticar(String usuario, String senha) {

        return usuario.equals("admin") && senha.equals("1234");
    }
}