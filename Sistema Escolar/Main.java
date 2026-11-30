import java.util.Scanner;
public class Main {
 // Método utilitário para ler e validar a nota do aluno
 public static double lerNota(Scanner teclado) {
 double nota = -1;
 while (nota < 0 || nota > 10) {
 System.out.print("Digite a nota (0 a 10): ");
 String valor = teclado.nextLine();
 // Uniformiza a entrada tratando ponto e vírgula
 valor = valor.replace(",", ".");
 try {
 nota = Double.parseDouble(valor);
 if (nota < 0 || nota > 10) {
 System.out.println("ERRO: A nota deve estar entre 0 e 10.");
 }
 } catch (NumberFormatException e) {
 System.out.println("ERRO: Digite um número válido.");
 nota = -1; // Força a continuidade do loop em caso de erro
 }
 }
 return nota;
 }
 public static void main(String[] args) {
 Scanner teclado = new Scanner(System.in);
 // CONFIGURAÇÃO DAS CREDENCIAIS (VARIÁVEIS)
 String usuarioCorreto = "professor";
 String senhaCorreta = "12345";
 int tentativas = 0;
 boolean acessoPermitido = false;
 final long TEMPO_BLOQUEIO = 10000; // 10 segundos em milissegundos
 System.out.println("==================================");
 System.out.println(" SISTEMA ACADÊMICO");
 System.out.println("==================================");
 // FLUXO DE AUTENTICAÇÃO (LOGIN)
 while (!acessoPermitido) {
 System.out.print("\nDigite o usuário: ");
 String usuario = teclado.nextLine();
 System.out.print("Digite a senha: ");
 String senha = teclado.nextLine();
 if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
 acessoPermitido = true;
 System.out.println("\n==================================");
 System.out.println(" ACESSO PERMITIDO!");
 System.out.println("==================================");
 System.out.println("Bem-vindo, Professor!");
 } else {
 tentativas++;
 System.out.println("\n==================================");
 System.out.println(" ACESSO NEGADO!");
 System.out.println("==================================");
 System.out.println("Usuário ou senha incorretos!");
 if (tentativas >= 3) {
 System.out.println("\nSISTEMA BLOQUEADO!");
 System.out.println("Aguarde 10 segundos para tentar novamente.");
 try {
 Thread.sleep(TEMPO_BLOQUEIO);
 } catch (InterruptedException e) {
 System.out.println("Tempo de espera interrompido.");
Thread.currentThread().interrupt();
teclado.close();
return;
 }
 System.out.println("\nBloqueio encerrado! Você pode tentar novamente.");
 tentativas = 0; // Reseta o contador pós-bloqueio
 } else {
 System.out.println("Tentativas restantes: " + (3 - tentativas));
 }
 }
 }
 // CADASTRO DOS ALUNOS (ESTRUTURA DE VETORES/ARRAYS)
 String[] nomes = new String[3];
 String[] presencas = new String[3];
 double[] notas = new double[3];
 System.out.println("\n==================================");
 System.out.println(" ÁREA DO PROFESSOR");
 System.out.println("==================================");
 for (int i = 0; i < 3; i++) {
 System.out.println("\nCADASTRO DO ALUNO " + (i + 1));

 System.out.print("Nome do aluno: ");
 nomes[i] = teclado.nextLine();
 // Validação customizada da presença
 do {
    System.out.print("Presença (S = Sim / N = Não): ");
    presencas[i] = teclado.nextLine().trim().toUpperCase();
    if (!presencas[i].equals("S") && !presencas[i].equals("N")) {
        System.out.println("Digite apenas S ou N!");
    }
 } while (!presencas[i].equals("S") && !presencas[i].equals("N"));
 notas[i] = lerNota(teclado);
 System.out.println("Dados registrados com sucesso!");
 }
 // EXIBIÇÃO DO RELATÓRIO E TELA DE SAÍDA
 System.out.println("\n==================================");
 System.out.println(" RELATÓRIO DA TURMA");
 System.out.println("==================================");
 for (int i = 0; i < 3; i++) {
 System.out.println("\nAluno: " + nomes[i]);
 System.out.println("Presença: " + (presencas[i].equals("S") ? "PRESENTE" :
"AUSENTE"));
 System.out.printf("Nota: %.2f%n", notas[i]);
 // Regra de Negócio: Aprovado vs Atenção
 if (notas[i] >= 7 && presencas[i].equals("S")) {
 System.out.println("Situação: APROVADO");
 } else {
 System.out.println("Situação: ATENÇÃO");
 }
 }
 // TELA DE ENCERRAMENTO E AGRADECIMENTO
 System.out.println("\n==================================");
 System.out.println(" ENCERRAMENTO DO SISTEMA");
 System.out.println("==================================");
 System.out.println("Professor, seus registros foram realizados.");
 System.out.println("Obrigado por utilizar o sistema!");
 System.out.println("Até a próxima!");
 teclado.close();
 }
}