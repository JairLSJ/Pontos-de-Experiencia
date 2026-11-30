import java.util.Scanner; 

public class Uber 
{
    public static void main(String[] args) 
    {
        Scanner leia = new Scanner(System.in);
        double[] p = {4.00, 2.50};
        double d = 0.00;
        int n = 0;
        double[] total = {0.00, 0.00}; // total[1] = p[1] + d(p[2]) ; total[2] = total[1] / n

        System.out.println("Qual a distäncia da viagem? (Km)");
        d = leia.nextDouble();

        System.out.println("Quantidade de passageiros?");
        n = leia.nextInt();

        total[1] = p[1] + d * (p[2]);
        total[2] = total[1] / n;
        

    }
}