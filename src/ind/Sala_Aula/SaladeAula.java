package ind.Sala_Aula;

public class SaladeAula {
        private String nomeTurma;
        private int [][] notaAluno;

        public SaladeAula(){
            nomeTurma = "Turma des conhecida";
            this.notaAluno = new int[5][3];
        }

    public SaladeAula(String nomeTurma, int[][] notaAluno) {
        this.nomeTurma = nomeTurma;
        this.notaAluno = notaAluno;
    }

    public void imprimirInformacoes() {
        System.out.println("Turma: " + nomeTurma);
        for (int i = 0; i < notaAluno.length; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            for (int j = 0; j < notaAluno[i].length; j++) {
                System.out.print(notaAluno[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean verificarNotasAcima(int valorMinimo) {
        for (int i = 0; i < notaAluno.length; i++) {
            for (int j = 0; j < notaAluno[i].length; j++) {
                if (notaAluno[i][j] < valorMinimo) {
                    return false;
                }
            }
        }
        return true;
    }



    public String getNomeTurma() {
            return nomeTurma;
        }

        public void setNomeTurma(String nomeTurma){

            this.nomeTurma= nomeTurma;
        }

        public int[][] getNotaAlunos(){

            return notaAluno;
        }

        public void setNotaAluno(int [][] notaAluno){

            this.notaAluno= notaAluno;
        }


    }
