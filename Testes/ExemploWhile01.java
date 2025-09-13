public class ExemploWhile01 {
    public static void main(String[] args) {
        char opcao = 'N';

        while (opcao == 'N') {
            System.out.println("Digite S se deseja permanecer aqui");
        }

        do {
            System.out.println("Digite S se deseja permanecer aqui");
        } while (opcao == 'N');
    }
}