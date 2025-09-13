public class OperadorTernario {
    public static void main(String[] args) {

        int num = 5;

        String resultado = (num % 2 == 0) ? "Par" : "ímpar";
        System.out.println("O número é " + resultado);
    }
}
