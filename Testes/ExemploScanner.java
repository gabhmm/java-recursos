import java.util.Scanner;

public class ExemploScanner {
    public static void main(String[] args) {

        Scanner lerTeclado = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = lerTeclado.nextLine();
        while (true) {
            System.out.println("Digite sua idade");
            int idade = 0;

            try {

                idade = lerTeclado.nextInt();
                lerTeclado.close();
            } catch (Exception e) {

            }

            System.out.println(nome + " - " + idade);
        }
    
    }
}