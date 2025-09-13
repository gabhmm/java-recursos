public class ExemploForEach {
    public static void main(String[] args) {
        
        double[] numeros = {3,4,52,33,22,10};

        for (double d : numeros) {
            System.out.println(d);
        }

        System.out.println("--------------------");
        
        for (int i = 0; i < numeros.length; i += 2) {
            System.out.println(numeros[i]);
        }
    }
}
