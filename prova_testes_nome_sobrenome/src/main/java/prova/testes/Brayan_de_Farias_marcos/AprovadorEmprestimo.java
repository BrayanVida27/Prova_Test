package prova.testes.Brayan_de_Farias_marcos;

public class AprovadorEmprestimo {

    public boolean aprovar(int idade, double salario) {

        return idade >= 18 && salario >= 2000;
    }
}