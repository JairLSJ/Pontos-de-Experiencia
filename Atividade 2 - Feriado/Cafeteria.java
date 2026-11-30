import java.util.Scanner; 

public class Cafeteria
{
    public static void main(String[] args) 
    {
        Scanner leia = new Scanner(System.in);
        
        // cardapio[0] = Taxa de Serviço, Café, Salgado
        double[] cardapio = {3.50, 6.00, 8.00};
        int cafe = 0;
        int salgado = 0;
        int i = 0;
        int q = 0;
        int n = 10; // Valor inicial para entrar no loop
        double total = 0.00;
        total += cardapio[0];

        System.out.println("");
        System.out.println("    ##############################mm        ");
        System.out.println("    ##################################      ");
        System.out.println("    ###                      ###..@@####    ");
        System.out.println("    ###        CAFÉ          ###    ####    ");
        System.out.println("    ###         COM          ###    ..##..  ");
        System.out.println("    ###       AROMA          ###    ::##..  ");
        System.out.println("    ###          DE          ###    ####    ");
        System.out.println("    ###      MULHER          #########MM    ");
        System.out.println("    ###                      #######++      ");
        System.out.println("    ############################            ");
        System.out.println("    ############################            ");
        System.out.println("    MM########################              ");
        
        while (n != 0)
        {                                             
            System.out.println("################################################    ");
            System.out.println("##############################################..    ");
            System.out.println("");
            System.out.printf("       Qual o seu pedido? ");
            System.out.println("");
            System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("");
            System.out.println(" 0. Finalizar Pedido e Total a pagar");
            System.out.println(" 1. Café ................................ R$ 6,00 ");
            System.out.println(" 2. Salgado ............................. R$ 8,00 ");
            System.out.print(" Opção: ");
            n = leia.nextInt();
            
           
                
            if (n == 1) 
            {   
                System.out.print("Quantidade? ");
                q = leia.nextInt();
                cafe += q;
                total += (cardapio[1] * q);
                System.out.println("");
                System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
                System.out.println("");
                System.out.println(q + "Café(s) adicionado ao pedido.");
            } 
            else if (n == 2) 
            {   
                System.out.print("Quantidade? ");
                q = leia.nextInt();
                salgado += q;
                total += (cardapio[2] * q);
                System.out.println("");
                System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
                System.out.println("");
                System.out.println(q + "Salgado(s) adicionado ao pedido.");
            } 
            else 
            {
                System.out.println("Opção inválida.");
            }
            
            i += q;
            System.out.println("");
        
        }
       
        // Fechando a conta
        System.out.println("");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Pedido                                  Quantidade");
        System.out.println("");
        System.out.printf("Café                                        %d", cafe);
        System.out.println("");
        System.out.printf("Salgado                                     %d", salgado);
        System.out.println("");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("");
        // um desconto especial de R$ 5,00 caso o cliente compre mais de 3 itens.
        if (i > 3) 
        {
            total -= 5.00;
            System.out.println("Desconto de R$ 5,00 aplicado (mais de 3 itens) !!!!!!!! ");
        }
        System.out.printf("TOTAL A PAGAR ................................ R$ %.2f", total);
        System.out.println("");
        System.out.println("");
        System.out.println("    ##############################mm        ");
        System.out.println("    ##################################      ");
        System.out.println("    ###                      ###..@@####    ");
        System.out.println("    ###        CAFÉ          ###    ####    ");
        System.out.println("    ###         COM          ###    ..##..  ");
        System.out.println("    ###       AROMA          ###    ::##..  ");
        System.out.println("    ###          DE          ###    ####    ");
        System.out.println("    ###      MULHER          #########MM    ");
        System.out.println("    ###                      #######++      ");
        System.out.println("    ############################            ");
        System.out.println("    ############################            ");
        System.out.println("    MM########################              ");

        leia.close();
    }
}