import java.util.Scanner;

public class IFD {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        String[] usuario = {"", "professor", "diretor"};
        String[] senha = {"", "12345", "123"};
        int tentativas = 3;
        String[] aviso = {"Acesso Negado!", "Acesso Liberado!"};
        String[] alunos = new String[4];
        boolean[] presente = new boolean[4];
        double[] nota = new double[4];
        String[] situacao = new String[4];
        final long TEMPO_BLOQUEIO = 10000;

        System.out.println("      ,..........   ..........,      ");
        System.out.println("  ,..,'          '.'          ',..,  ");
        System.out.println(" ,' ,'     INSTITUTO : SISTEMA  ', ', ");
        System.out.println(" ,' ,'      FUTURO   :   DE     ', ', ");
        System.out.println(" ,' ,'      DIGITAL  :  NOTAS   ', ', ");
        System.out.println(" ,' ,'............., : ,.............', ', ");
        System.out.println(",'  '............   '.'   ............'  ', ");
        System.out.println(" '''''''''''''''''';''';'''''''''''''''''' ");
        System.out.println("                    '''                    ");
        System.out.println(" ------------------------------------------- ");

        while (tentativas > 0) {
            System.out.print("USUÁRIO: ");
            usuario[0] = leia.nextLine();
            System.out.println(" ------------------------------------------- ");
            System.out.print("SENHA: ");
            senha[0] = leia.nextLine();
            System.out.println(" ------------------------------------------- ");

            boolean loginProfessor = usuario[0].equals(usuario[1]) && senha[0].equals(senha[1]);
            boolean loginDiretor = usuario[0].equals(usuario[2]) && senha[0].equals(senha[2]);

            if (!loginProfessor && !loginDiretor) {
                System.out.println(aviso[0] + " Usuário ou senha incorreto(s).");
                tentativas = tentativas - 1;
                System.out.println("Tentativas restantes até BLOQUEIO TOTAL do sistema: " + tentativas);
            } else {
                System.out.println(aviso[1]);
                System.out.println(" ------------------------------------------- ");
                System.out.println("      ,..........   ..........,      ");
                System.out.println("  ,..,'          '.'          ',..,  ");
                System.out.println(" ,' ,'     INSTITUTO : SISTEMA  ', ', ");
                System.out.println(" ,' ,'      FUTURO   :   DE     ', ', ");
                System.out.println(" ,' ,'      DIGITAL  :  NOTAS   ', ', ");
                System.out.println(" ,' ,'............., : ,.............', ', ");
                System.out.println(",'  '............   '.'   ............'  ', ");
                System.out.println(" '''''''''''''''''';''';'''''''''''''''''' ");
                System.out.println("                    '''                    ");
                System.out.println(" ------------------------------------------- ");
                System.out.println(" ------------------------------------------- ");


                for (int i = 1; i < 4; i++) 
                {
                    System.out.println(" ------------------------------------------- ");
                    System.out.println("      ,..........   ..........,      ");
                    System.out.println("  ,..,'          '.'          ',..,  ");
                    System.out.println(" ,' ,'     INSTITUTO : SISTEMA  ', ', ");
                    System.out.println(" ,' ,'      FUTURO   :   DE     ', ', ");
                    System.out.println(" ,' ,'      DIGITAL  :  NOTAS   ', ', ");
                    System.out.println(" ,' ,'............., : ,.............', ', ");
                    System.out.println(",'  '............   '.'   ............'  ', ");
                    System.out.println(" '''''''''''''''''';''';'''''''''''''''''' ");
                    System.out.println("                    '''                    ");
                    System.out.println(" ------------------------------------------- ");
                    System.out.print("Nome do Aluno: ");
                    alunos[i] = leia.nextLine();
                    System.out.print("Aluno presente? (true/false): ");
                    presente[i] = leia.nextBoolean();
                    System.out.print("Nota: ");
                    nota[i] = leia.nextDouble();
                    leia.nextLine(); // Limpa o buffer do teclado

                    if (nota[i] >= 7.0) {situacao[i] = "Aprovado";} else {situacao[i] = "Atenção";}
                }

                System.out.println("      __________      ");
                System.out.println("     /         /|     ");
                System.out.println("    /_________/ |     ");
                System.out.println("   |________  | |     ");
                System.out.println("   /_____  /||  |     ");
                System.out.println("  |'.___.'| ||  |     ");
                System.out.println("  |_______|/ |  |     ");
                System.out.println("   || .___.'|| /      ");
                System.out.println("   ||_______||/       ");
                System.out.println("   |_________|/       ");
                System.out.println(" (( --- APRESENTANDO RELATÓRIO --- ))");
                System.out.println("ALUNO\t\tPRESENÇA\tNOTA\tSITUAÇÃO");

                for (int i = 0; i < 4; i++) {
                    System.out.println(alunos[i] + "\t\t" + presente[i] + "\t\t" + nota[i] + "\t" + situacao[i]);
                }
                System.out.println("");
                break; // Sai do while após concluir o relatório
            }
        }

        if (tentativas == 0) {
            System.out.println("\nSISTEMA BLOQUEADO!");
            System.out.println("Aguarde 10 segundos para tentar novamente.");
            try {
                Thread.sleep(TEMPO_BLOQUEIO);
            } catch (InterruptedException e) {
                System.out.println("Tempo de espera interrompido.");
                Thread.currentThread().interrupt();
                leia.close();
                return;
            }
        }

        leia.close();
    }
}
