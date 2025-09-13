public class Aplicacao {

    public static void main(String[] args) {

       Veiculo focus;

       focus = new Veiculo(); // Invoca o metodo construtor veiculo

        focus.setMarca("Ford");
        focus.setModelo("Focus");
        focus.setPlaca("ABC-1234");
        focus.setAno(2018);

        int tempoUsoFocus = focus.calculaTempoUso();
        System.out.println("Tempo de uso do focus" + focus.getModelo() + ": " + tempoUsoFocus);

        Veiculo newFocus = focus.cloneMe();
        newFocus.setAno(2025);

        Veiculo corolla = new Veiculo();

        corolla.marca = "Toyota";
        corolla.modelo = "Corolla";
        corolla.placa = "ABC-1234";
        corolla.ano = 2022;

        Veiculo newCorolla = corolla;
        newCorolla.ano = 2025;

        newCorolla.calculaTempoUso();
        corolla.calculaTempoUso();


        Veiculo fusca = new Veiculo("Volkswagem","Fusca","ABC-1234",1995);



    }
}