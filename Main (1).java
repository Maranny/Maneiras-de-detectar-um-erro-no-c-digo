import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite seu nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite sua idade: ");
            int idade = scanner.nextInt();

            if (idade <= 0) {
                System.out.println("Erro: Idade deve ser maior que 0.");
                return;
            }

            System.out.print("Digite sua nota final (0 a 10): ");
            double nota = scanner.nextDouble();

            if (nota < 0 || nota > 10) {
                System.out.println("Erro: A nota deve estar entre 0 e 10.");
                return;
            }

            System.out.println("\n--- Dados do Aluno ---");
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Nota: " + nota);

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Digite os dados corretamente.");
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
