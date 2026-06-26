package prova.testes.Brayan_de_Farias_marcos;

public class CalculadoraFrete {

    public double calcularFrete(double valorCompra) {

        if (valorCompra > 300) {
            return 0;
        }

        return 25;
    }
}