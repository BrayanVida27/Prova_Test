package prova.testes.Brayan_de_Farias_marcos;

public class CalculadoraDesconto {

    public double calcular(double valor) {

        if (valor > 100) {
            return valor * 0.90;
        }

        return valor;
    }
}