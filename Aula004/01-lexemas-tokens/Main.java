public class Main {

    static final String ALUNO = "Joao Miguel Silva Salvalagio";
    static final String RA = "26014105-2";

    // Estação 1: entrada personalizada.
    // "mg" trocado pelas iniciais do aluno (jmss) e 25 pelos dois últimos dígitos do RA (05).
    static final String ENTRADA = "total_jmss = valor + 05;";

    public static void main(String[] args) {
        System.out.println("ALUNO: " + ALUNO);
        System.out.println("RA: " + RA);
        System.out.println("ENTRADA: " + ENTRADA);
        System.out.println();
        System.out.printf("%-14s | %s%n", "LEXEMA", "TOKEN");
        System.out.println("-------------------------------");

        int i = 0;
        int n = ENTRADA.length();
        while (i < n) {
            char c = ENTRADA.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            if (Character.isLetter(c) || c == '_') {
                int start = i;
                while (i < n && (Character.isLetterOrDigit(ENTRADA.charAt(i)) || ENTRADA.charAt(i) == '_')) {
                    i++;
                }
                String lexema = ENTRADA.substring(start, i);
                System.out.printf("%-14s | %s%n", lexema, "IDENTIFICADOR");
                continue;
            }

            if (Character.isDigit(c)) {
                int start = i;
                while (i < n && Character.isDigit(ENTRADA.charAt(i))) {
                    i++;
                }
                String lexema = ENTRADA.substring(start, i);
                System.out.printf("%-14s | %s%n", lexema, "NUMERO_INTEIRO");
                continue;
            }

            if (c == '=') {
                System.out.printf("%-14s | %s%n", "=", "ATRIBUICAO");
                i++;
                continue;
            }

            if (c == '+') {
                System.out.printf("%-14s | %s%n", "+", "OPERADOR_ADITIVO");
                i++;
                continue;
            }

            if (c == ';') {
                System.out.printf("%-14s | %s%n", ";", "PONTO_VIRGULA");
                i++;
                continue;
            }

            System.out.printf("%-14s | %s%n", String.valueOf(c), "DESCONHECIDO");
            i++;
        }
    }
}
