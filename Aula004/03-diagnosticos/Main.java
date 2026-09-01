public class Main {

    static final String ALUNO = "Joao Miguel Silva Salvalagio";
    static final String RA = "26014105-2";

    public static void main(String[] args) {
        System.out.println("ALUNO: " + ALUNO);  // CORRIGIDO 1: ponto e vírgula adicionado

        int contador = 0;
        while (contador < 3) {                  // CORRIGIDO 2: parêntese da condição fechado
            System.out.println("Contando: " + contador);
            contador = contador + 1;
        }

        System.out.println("Fim da contagem, RA: 26014105-2");  // CORRIGIDO 3: aspas fechadas
    }
}
