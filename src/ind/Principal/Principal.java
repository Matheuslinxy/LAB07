package ind.Principal;

import ind.Sala_Aula.SaladeAula;

public class Principal {

        public static void main(String[] args) {


            int[][] notas = {
                    {8, 9, 7},
                    {10, 9, 8},
                    {6, 7, 8},
                    {9, 9, 9},
                    {10, 10, 10}
            };


            SaladeAula sala = new SaladeAula("3º Ano A", notas);


            sala.imprimirInformacoes();

            System.out.println("");


            int valorMinimo = 7;
            boolean resultado = sala.verificarNotasAcima(valorMinimo);


            if (resultado) {
                System.out.println("Todas as notas são maiores ou iguais a " + valorMinimo + ".");
            } else {
                System.out.println("Nem todas as notas são maiores ou iguais a " + valorMinimo + ".");
            }
        }
    }

