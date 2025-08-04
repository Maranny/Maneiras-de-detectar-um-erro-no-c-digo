import java.util.Scanner;

public class Main{
    public static void main(String[]args) {
        Scanner sc =  new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        
        if(sc.hasNextInt()) {
            int numero = sc.nextInt();
            System.out.println("Você digitou: " + numero);
            
        }else{
            System.out.println("Erro: entrada inválida");
    
        }
    
        sc.close();
    }
    
}