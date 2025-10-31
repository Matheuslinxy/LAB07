package ind.Principal;

import ind.Cinema.Cinema;

public class Principal3 {
        public static void main(String[] args) {

            boolean[][] assentos = {
                    {true, false, false, true, false},
                    {false, true, false, false, false},
                    {true, true, true, false, false},
                    {false, false, false, false, false},
                    {true, true, false, true, true}
            };


            Cinema cinema = new Cinema("Cine Atlaz", assentos);


            cinema.imprimirAssentos();

            System.out.println();


            int fileira = 3;
            int limite = 2;

            boolean resultado = cinema.verificarLotacaoFileira(fileira, limite);

            if (resultado) {
                System.out.println("A fileira " + fileira + " ultrapassou o limite de " + limite + " assentos ocupados.");
            } else {
                System.out.println(" A fileira " + fileira + " está dentro do limite de ocupação.");
            }
        }

}
