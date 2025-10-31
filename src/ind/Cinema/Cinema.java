package ind.Cinema;

public class Cinema {

        private String nomeCinema;
        private boolean[][] assentos;


        public Cinema() {
            this.nomeCinema = "Cinema Desconhecido";
            this.assentos = new boolean[5][5];
        }


        public Cinema(String nomeCinema, boolean[][] assentos) {
            this.nomeCinema = nomeCinema;
            this.assentos = assentos;
        }

        public void imprimirAssentos() {
            System.out.println("Cinema: " + nomeCinema);
            System.out.println("Mapa de assentos (O = ocupado | L = livre):");

            for (int i = 0; i < assentos.length; i++) {
                System.out.print("Fileira " + (i + 1) + ": ");
                for (int j = 0; j < assentos[i].length; j++) {
                    if (assentos[i][j]) {
                        System.out.print("O ");
                    } else {
                        System.out.print("L ");
                    }
                }
                System.out.println();

            }
        }

        public boolean verificarLotacaoFileira(int numeroFileira, int limiteOcupacao) {
            if (numeroFileira < 1 || numeroFileira > assentos.length) {
                System.out.println(" Fileira inválida!");
                return false;
            }

            int ocupados = 0;
            for (int j = 0; j < assentos[numeroFileira - 1].length; j++) {
                if (assentos[numeroFileira - 1][j]) {
                    ocupados++;
                }
            }

            return ocupados > limiteOcupacao;
        }

    public String getNomeCinema() {

        return nomeCinema;
    }

    public void SetnomeCinema(String nomeCinema){

        this.nomeCinema = nomeCinema;
    }

    public boolean[][] getAssentos(){

        return assentos;
    }



}


