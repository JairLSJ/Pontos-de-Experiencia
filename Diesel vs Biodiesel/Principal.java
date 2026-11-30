/* Contexto:
Uma empresa de logística de MG quer conscientizar seus motoristas. 
Eles precisam de um programa onde o motorista digita a distância da viagem e o tipo 
de combustível do caminhão (Diesel ou Biodiesel). 
O programa deve calcular a quantidade de combustível gasta e o impacto ambiental 
em Kg de CO₂.

Problematização: 
O Diesel comum emite 2,6 Kg de CO₂ por litro enquanto o biodiesel emite apenas 
0,8 Kg. 

Como criar um algoritmo que demostre matematicamente a redução de danos 
ao meio ambiente baseando apenas na distãncia percorrida no consumo do veículo?

Exercitar:
 - Entrada e saída de dados com mensagens claras ao Usuário.
 - Expressões aritméticas de multiplicação e divisão.
 - Manipulação e conversão de variáveis de ponto flutuante (double).

System.out.println("                       _____________________________________________________    ");
System.out.println("                      |                                                     |   ");
System.out.println("             _______  |                                                     |   ");
System.out.println("            / _____ | |                       ACME MOO-VERS                 |   ");
System.out.println("           / /(__) || |                                                     |   ");
System.out.println("  ________/ / |OO| || |                                                     |   ");
System.out.println(" |         |-------|| |                                                     |   ");
System.out.println("(|         |     -.|| |_______________________                              |   ");
System.out.println(" |  ____   \       ||_________||____________  |             ____      ____  |   ");
System.out.println("/| / __ \   |______||     / __ \   / __ \   | |            / __ \    / __ \ |\  ");
System.out.println("\|| /  \ |_______________| /  \ |_| /  \ |__| |___________| /  \ |__| /  \|_|/  ");
System.out.println("   | () |                 | () |   | () |                  | () |    | () |     ");
System.out.println("    \__/                   \__/     \__/                    \__/      \__/      ");




Caminhão Leve 3/4	Baú / Carroceria simples (VUC)
5,5 a 7,0 km/l
Caminhão Médio Toco	2 eixos	
3,5 a 5,0 km/l
Caminhão Pesado / Extrapesado	Truck (6x2) ou Bitruck (8x2)	
2,2 a 3,2 km/l
Carreta Articulada	Cavalo Mecânico + Semirreboque (3 eixos)	
1,8 a 2,5 km/l
Bitrem	7 a 9 eixos (Articulados duplos)	
1,5 a 2,2 km/l

preço do diesel: R$ 7,35 por litro
preço do biodiesel: 5,25 por litro

Diesel emite 2,6 kg/l de CO₂
Biodiesel emite 0,8 kg/l de CO₂


*/


// Importações Básicas \\
import java.util.Scanner;
import java.util.Arrays;

public class Principal
{
    public static void main(String[] args)
    {
        // Variáveis \\
        Scanner leia = new Scanner(System.in);
        String pausa_entre_uma_fala_e_outra;
                
        double precoDieselPorLitro = 7.35;
        double precoBiodieselPorLitro = 5.25;
        String[] veiculo = 
        {
            null, 
            "Caminhão Leve 3/4 Baú / Carroceria simples (VUC)",        
            "Caminhão Médio Toco 2 eixos",                               
            "Caminhão Pesado / Extrapesado Truck (6x2) ou Bitruck (8x2)", 
            "Carreta Articulada Cavalo Mecânico + Semirreboque (3 eixos)",
            "Bitrem 7 a 9 eixos (Articulados duplos)"                     
        };
        Double[] consumo_de_diesel = 
        {
            null,
            5.5,
            3.5,
            2.2,
            1.8,
            1.5
        };
        Double[] consumo_de_biodiesel = 
        {
            null,
            7.0,
            5.0,
            3.2,
            2.5,
            2.2
        };
        Double[] poluicao = new Double[3];
        Double[] custo = new Double[3]; 
        Double distancia = 0.0;
        int n = 10;

        

        while (n != 0) 
        {
            System.out.println("\n-----------------------------------------------------------------------------------------"); 
            System.out.println("|                                     CÁLCULO   CO2                                     |"); 
            System.out.println("-----------------------------------------------------------------------------------------"); 
            System.out.println(""); 
            System.out.println("");
            System.out.println("1. Caminhão Leve 3/4	Baú / Carroceria simples (VUC)");
            System.out.println("2. Caminhão Médio Toco	2 eixos");
            System.out.println("3. Caminhão Pesado / Extrapesado	Truck (6x2) ou Bitruck (8x2)");
            System.out.println("4. Carreta Articulada	Cavalo Mecânico + Semirreboque (3 eixos)");
            System.out.println("5. Bitrem	7 a 9 eixos (Articulados duplos)");
            System.out.println("0. Sair");
            System.out.println("");
            System.out.println("");
            System.out.println("-----------------------------------------------------------------------------------------"); 
            System.out.println("");
            System.out.print("Qual o seu veículo?   ");
            n = leia.nextInt();
            System.out.println(""); 
            System.out.println("");
            if (n == 0) {
                System.out.println("Saindo do programa... Até logo!");
                break;
            }
            if (n < 0 || n > 5) 
            {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            System.out.print("Distância da viagem (km):  ");
            distancia = leia.nextDouble();

            // Cáculo da Poluição
            poluicao[1] = 2.6 * (distancia / consumo_de_diesel[n]);
            poluicao[2] = 0.8 * (distancia / consumo_de_biodiesel[n]);

            // Saída de Dados 
            // Saída de Dados com Máscara de Alinhamento
            System.out.println("\n-----------------------------------------------------------------------------------------"); 
            System.out.println("|                                     RESULTADO CO2                                     |"); 
            System.out.println("-----------------------------------------------------------------------------------------"); 
            System.out.println(""); 
            System.out.println(""); 
            System.out.printf(" %22s | %60s \n", "Veículo escolhido:", veiculo[n]); 
            System.out.printf(" %22s | %57.2f km \n", "Distância:", distancia); 
            System.out.printf(" %22s | %52.2f Kg de CO₂ \n", "Diesel Comum:", poluicao[1]); 
            System.out.printf(" %22s | %52.2f Kg de CO₂ \n", "Biodiesel:", poluicao[2]); 
            System.out.println(""); 
            System.out.println("");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("");
            System.out.println("                               ##############################");
            System.out.println("                            ################################");
            System.out.println("                            ################################");
            System.out.println("                            ################################");
            System.out.println("                      ######################################");
            System.out.println("                  ######    ################################");
            System.out.println("                ######      ################################");
            System.out.println("                ##          ################################");
            System.out.println("              ####          ################################");
            System.out.println("              ##############################################");
            System.out.println("              ##############################################");
            System.out.println("              ##############################################");
            System.out.println("              ##############################################");
            System.out.println("              ##############################################");
            System.out.println("              ########      ####################    ########");
            System.out.println("            ##########      ##################        ######");
            System.out.println("                  ####      ####            ##        ##    ");
            System.out.println("                  ####      ####            ####    ####    ");
            System.out.println("                    ##########                ########      ");
            System.out.println("-----------------------------------------------------------------------------------------");

            pausa_entre_uma_fala_e_outra = leia.nextLine();

            




        }
    }
}