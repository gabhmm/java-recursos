import java.util.Scanner;

public class Pitagoras {
    public static void main(String[] args) {

        Scanner lerTeclado = new Scanner(System.in);
        
        System.out.println("Digite o valor do cateto oposto: ");
        double catetoOposto = lerTeclado.nextDouble();
        
        System.out.println("Digite o valor do cateto adjacente: ");
        double cacetoAdjacente = lerTeclado.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(catetoOposto,2) + Math.pow(cacetoAdjacente,2));
        System.out.printf("O valor da hipotenusa é: %.2f", hipotenusa);
        lerTeclado.close();
    }

}