import java.util.Scanner;

public class MediaAritmetica {
    public static void main(String[] args) {

        Scanner lerTeclado = new Scanner(System.in);

        System.out.print("Digite sua nota G1: ");
        double notaG1 = lerTeclado.nextDouble();
        lerTeclado.nextLine();

        System.out.print("Digite sua nota G2: ");
        double notaG2 = lerTeclado.nextDouble();
        lerTeclado.nextLine();

        System.out.print("Digite seu nome: ");
        String nome = lerTeclado.nextLine();

        double mediaGeral = (notaG1 + notaG2) / 2;

        System.out.println(nome + " sua média é: " + mediaGeral);


        lerTeclado.close();

        if (mediaGeral >= 7) {

            System.out.println("Parabens! Você está aprovado. :-)");
        } else if (mediaGeral >= 3)
            System.out.println("Você está em recuperação!");
          else
            System.out.println("Infelizmente não foi dessa vez. :-(");

    }
}
