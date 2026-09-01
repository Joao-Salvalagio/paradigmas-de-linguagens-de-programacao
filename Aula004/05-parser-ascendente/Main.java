import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Simulação didática de um parser ascendente (shift-reduce) para a gramática:
 *   E -> E + T | T
 *   T -> T * F | F
 *   F -> id
 * Não implementa a construção da tabela ACTION/GOTO (isso está fora do escopo
 * da aula); apenas mostra, passo a passo, como PILHA / ENTRADA / ACAO evoluem
 * com uma tabela de decisão já pronta e embutida no código.
 */
public class Main {

    static final String ALUNO = "Joao Miguel Silva Salvalagio";
    static final String RA = "26014105-2";

    static final String ENTRADA_VALIDA = "id+id*id";
    static final String ENTRADA_INVALIDA = "id+*id";

    public static void main(String[] args) {
        System.out.println("ALUNO: " + ALUNO);
        System.out.println("RA: " + RA);

        System.out.println("\n=== Entrada valida: " + ENTRADA_VALIDA + " ===");
        rodar(tokenizar(ENTRADA_VALIDA));

        System.out.println("\n=== Entrada invalida: " + ENTRADA_INVALIDA + " ===");
        rodar(tokenizar(ENTRADA_INVALIDA));
    }

    static String[] tokenizar(String texto) {
        java.util.List<String> tokens = new java.util.ArrayList<>();
        int i = 0;
        while (i < texto.length()) {
            if (texto.startsWith("id", i)) {
                tokens.add("id");
                i += 2;
            } else if (texto.charAt(i) == '+' || texto.charAt(i) == '*') {
                tokens.add(String.valueOf(texto.charAt(i)));
                i++;
            } else {
                i++;
            }
        }
        return tokens.toArray(new String[0]);
    }

    static void rodar(String[] tokensEntrada) {
        Deque<String> pilha = new ArrayDeque<>();
        pilha.push("$");
        int i = 0;

        System.out.printf("%-22s | %-16s | %s%n", "PILHA", "ENTRADA", "ACAO");
        System.out.println("-".repeat(60));

        while (true) {
            String proximo = i < tokensEntrada.length ? tokensEntrada[i] : "$";
            String pilhaStr = pilhaComoTexto(pilha);
            String entradaStr = restoEntrada(tokensEntrada, i);

            // Reduz sempre que o topo da pilha formar F, T ou E de acordo com a gramática.
            if (topoIguala(pilha, "id")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "REDUCE F -> id");
                pilha.pop();
                pilha.push("F");
                continue;
            }
            if (topoIguala3(pilha, "T", "*", "F")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "REDUCE T -> T * F");
                pilha.pop(); pilha.pop(); pilha.pop();
                pilha.push("T");
                continue;
            }
            if (topoIguala(pilha, "F")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "REDUCE T -> F");
                pilha.pop();
                pilha.push("T");
                continue;
            }
            if (topoIguala3(pilha, "E", "+", "T") && !proximo.equals("*")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "REDUCE E -> E + T");
                pilha.pop(); pilha.pop(); pilha.pop();
                pilha.push("E");
                continue;
            }
            if (topoIguala(pilha, "T") && !proximo.equals("*")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "REDUCE E -> T");
                pilha.pop();
                pilha.push("E");
                continue;
            }

            if (pilha.size() == 2 && pilha.peek().equals("E") && proximo.equals("$")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "ACCEPT");
                return;
            }

            if (proximo.equals("id") || proximo.equals("+") || proximo.equals("*")) {
                System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "SHIFT " + proximo);
                pilha.push(proximo);
                i++;
                continue;
            }

            System.out.printf("%-22s | %-16s | %s%n", pilhaStr, entradaStr, "ERROR (sem acao valida)");
            return;
        }
    }

    static boolean topoIguala(Deque<String> pilha, String s) {
        return !pilha.isEmpty() && pilha.peek().equals(s);
    }

    static boolean topoIguala3(Deque<String> pilha, String terceiro, String segundo, String primeiro) {
        Object[] a = pilha.toArray();
        if (a.length < 3) return false;
        return a[0].equals(primeiro) && a[1].equals(segundo) && a[2].equals(terceiro);
    }

    static String pilhaComoTexto(Deque<String> pilha) {
        StringBuilder sb = new StringBuilder();
        Object[] a = pilha.toArray();
        for (int k = a.length - 1; k >= 0; k--) {
            sb.append(a[k]);
            if (k > 0) sb.append(' ');
        }
        return sb.toString();
    }

    static String restoEntrada(String[] tokens, int i) {
        StringBuilder sb = new StringBuilder();
        for (int k = i; k < tokens.length; k++) {
            sb.append(tokens[k]);
        }
        sb.append("$");
        return sb.toString();
    }
}
