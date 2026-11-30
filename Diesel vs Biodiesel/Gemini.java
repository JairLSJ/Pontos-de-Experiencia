import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe que representa um Veículo
class Veiculo {
    private String modelo;
    private double quilometragem;
    private double consumoKmL; // Quantos km o veículo faz por litro
    private String tipoCombustivel; // "Diesel" ou "Biodiesel"

    public Veiculo(String modelo, double quilometragem, double consumoKmL, String tipoCombustivel) {
        this.modelo = modelo;
        this.quilometragem = quilometragem;
        this.consumoKmL = consumoKmL;
        this.tipoCombustivel = tipoCombustivel;
    }

    public double calcularConsumoLitros() {
        return this.quilometragem / this.consumoKmL;
    }

    public double calcularEmissaoCO2() {
        double litros = calcularConsumoLitros();
        // Fatores médios estimados de emissão (kg de CO2 por litro)
        // Diesel comum: ~2.67 kg/L | Biodiesel: ~0.80 kg/L (redução de até 70%)
        if (this.tipoCombustivel.equalsIgnoreCase("Biodiesel")) {
            return litros * 0.80;
        } else {
            return litros * 2.67;
        }
    }

    public void exibirRelatorio() {
        System.out.printf("🚗 Modelo: %s%n", this.modelo);
        System.out.printf("   • Combustível: %s%n", this.tipoCombustivel);
        System.out.printf("   • Distância percorrida: %.2f km%n", this.quilometragem);
        System.out.printf("   • Combustível consumido: %.2f Litros%n", calcularConsumoLitros());
        System.out.printf("   • Impacto de Poluição (CO2 emitido): %.2f kg%n", calcularEmissaoCO2());
        System.out.println("----------------------------------------");
    }
}

// Classe Principal do Programa
public class CalculadorConsumo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Veiculo> frota = new ArrayList<>();

        System.out.println("--- 🌿 SISTEMA DE CONSUMO E IMPACTO AMBIENTAL 🌿 ---");
        
        while (true) {
            System.out.print("\nDigite o modelo do veículo (ou 'sair' para encerrar): ");
            String modelo = scanner.nextLine();
            if (modelo.equalsIgnoreCase("sair")) {
                break;
            }

            System.out.print("Digite a distância total a ser percorrida (em km): ");
            double km = Double.parseDouble(scanner.nextLine());

            System.out.print("Digite o consumo médio do veículo (km por litro): ");
            double consumo = Double.parseDouble(scanner.nextLine());

            System.out.print("Escolha o combustível (1 - Diesel / 2 - Biodiesel): ");
            int opcao = Integer.parseInt(scanner.nextLine());
            String combustivel = (opcao == 2) ? "Biodiesel" : "Diesel";

            // Cria o objeto veículo e adiciona à lista
            Veiculo v = new Veiculo(modelo, km, consumo, combustivel);
            frota.add(v);
        }

        // Exibição dos resultados finais
        System.out.println("\n========================================");
        System.out.println("       RELATÓRIO DE IMPACTO AMBIENTAL    ");
        System.out.println("========================================");
        
        double totalDieselCO2 = 0;
        double totalBiodieselCO2 = 0;

        for (Veiculo v : frota) {
            v.exibirRelatorio();
            if (v.calcularEmissaoCO2() > 0) {
                // Apenas para fins de soma dos totais por tipo
                double emissao = v.calcularEmissaoCO2();
                // O código abaixo pode acumular para estatísticas gerais se necessário
            }
        }

        System.out.println("Obrigado por utilizar o sistema!");
        scanner.close();
    }
}
