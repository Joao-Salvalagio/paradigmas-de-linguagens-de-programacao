import java.util.Set;

public class Main {

    static final String ALUNO = "Joao Miguel Silva Salvalagio";
    static final String RA = "26014105-2";

    // Identificador personalizado: iniciais do aluno (jmss).
    static final String IDENTIFICADOR_PERSONALIZADO = "nota_jmss";

    static final Set<String> PALAVRAS_RESERVADAS = Set.of(
            "int", "while", "if", "else", "return", "class", "public", "static", "void"
    );

    static final String TESTE_A = "int total = 10;";
    static final String TESTE_B = "int   total = 10;  // comentario de teste\n";
    static final String TESTE_C = "int inteiro; while (intValor > 0) intValor = intValor - 1;";
    static final String TESTE_D = IDENTIFICADOR_PERSONALIZADO + " = 7; erro_# = 1;";

    public static void main(String[] args) {
        System.out.println("ALUNO: " + ALUNO);
        System.out.println("RA: " + RA);
        System.out.println("IDENTIFICADOR_PERSONALIZADO: " + IDENTIFICADOR_PERSONALIZADO);

        System.out.println("\n=== TESTE A ===");
        analisar(TESTE_A);

        System.out.println("\n=== TESTE B (espacos extras + comentario) ===");
        analisar(TESTE_B);

        System.out.println("\n=== TESTE C (int/while x inteiro/intValor) ===");
        analisar(TESTE_C);

        System.out.println("\n=== TESTE D (identificador personalizado + caractere invalido) ===");
        analisar(TESTE_D);
    }

    static void analisar(String entrada) {
        int i = 0;
        int n = entrada.length();
        while (i < n) {
            char c = entrada.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            // Comentário de linha: ignorado pelo analisador léxico.
            if (c == '/' && i + 1 < n && entrada.charAt(i + 1) == '/') {
                while (i < n && entrada.charAt(i) != '\n') {
                    i++;
                }
                continue;
            }

            if (Character.isLetter(c) || c == '_') {
                int start = i;
                while (i < n && (Character.isLetterOrDigit(entrada.charAt(i)) || entrada.charAt(i) == '_')) {
                    i++;
                }
                String lexema = entrada.substring(start, i);
                String token = PALAVRAS_RESERVADAS.contains(lexema) ? "PALAVRA_RESERVADA" : "IDENTIFICADOR";
                System.out.printf("%-14s | %s%n", lexema, token);
                continue;
            }

            if (Character.isDigit(c)) {
                int start = i;
                while (i < n && Character.isDigit(entrada.charAt(i))) {
                    i++;
                }
                System.out.printf("%-14s | %s%n", entrada.substring(start, i), "NUMERO_INTEIRO");
                continue;
            }

            if ("=+-><;()".indexOf(c) >= 0) {
                System.out.printf("%-14s | %s%n", String.valueOf(c), "SIMBOLO");
                i++;
                continue;
            }

            System.out.printf("%-14s | %s%n", String.valueOf(c), "ERRO_LEXICO");
            i++;
        }
    }
}
