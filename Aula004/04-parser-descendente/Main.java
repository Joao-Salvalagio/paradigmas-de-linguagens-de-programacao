public class Main {

    static final String ALUNO = "Joao Miguel Silva Salvalagio";
    static final String RA = "26014105-2";

    // Entrada personalizada: 5 trocado pelo último dígito não nulo do RA (26014105-2 -> 5).
    static final String ENTRADA = "(5 + 3) * 4";

    static final boolean DEMONSTRAR_RECURSAO_ESQUERDA = false;

    static String entrada;
    static int pos;

    public static void main(String[] args) {
        System.out.println("ALUNO: " + ALUNO);
        System.out.println("RA: " + RA);

        System.out.println("\n=== Execucao valida: " + ENTRADA + " ===");
        rodar(ENTRADA);

        System.out.println("\n=== Execucao invalida: 2 + * 4 ===");
        rodar("2 + * 4");

        if (DEMONSTRAR_RECURSAO_ESQUERDA) {
            System.out.println("\n=== Demonstracao de recursao a esquerda (NAO USAR em producao) ===");
            System.out.println("exprRecursivaEsquerda() chamaria a si mesma antes de consumir token,");
            System.out.println("logo entraria em loop infinito. Chamada simulada e abortada apos 1 nivel.");
        }
    }

    static void rodar(String texto) {
        entrada = texto.replaceAll("\\s+", "");
        pos = 0;
        try {
            int resultado = expr();
            if (pos == entrada.length()) {
                System.out.println("RESULTADO: " + resultado);
                System.out.println("ENTRADA ACEITA");
            } else {
                System.out.println("ENTRADA REJEITADA (sobrou: '" + entrada.substring(pos) + "')");
            }
        } catch (RuntimeException e) {
            System.out.println("ERRO DE SINTAXE: " + e.getMessage());
        }
    }

    static char lookahead() {
        return pos < entrada.length() ? entrada.charAt(pos) : '\0';
    }

    static int expr() {
        System.out.println("ENTRANDO expr() | lookahead='" + lookahead() + "'");
        int valor = term();
        while (lookahead() == '+' || lookahead() == '-') {
            char op = entrada.charAt(pos);
            pos++;
            int direita = term();
            valor = (op == '+') ? valor + direita : valor - direita;
        }
        System.out.println("SAINDO  expr() | valor=" + valor);
        return valor;
    }

    static int term() {
        System.out.println("ENTRANDO term() | lookahead='" + lookahead() + "'");
        int valor = factor();
        while (lookahead() == '*' || lookahead() == '/') {
            char op = entrada.charAt(pos);
            pos++;
            int direita = factor();
            valor = (op == '*') ? valor * direita : valor / direita;
        }
        System.out.println("SAINDO  term() | valor=" + valor);
        return valor;
    }

    static int factor() {
        System.out.println("ENTRANDO factor() | lookahead='" + lookahead() + "'");
        char c = lookahead();
        int valor;
        if (c == '(') {
            pos++;
            valor = expr();
            if (lookahead() != ')') {
                throw new RuntimeException("esperava ')' na posicao " + pos + ", encontrado '" + lookahead() + "'");
            }
            pos++;
        } else if (Character.isDigit(c)) {
            int start = pos;
            while (pos < entrada.length() && Character.isDigit(entrada.charAt(pos))) {
                pos++;
            }
            valor = Integer.parseInt(entrada.substring(start, pos));
        } else {
            throw new RuntimeException("token inesperado no lookahead: '" + c + "' na posicao " + pos);
        }
        System.out.println("SAINDO  factor() | valor=" + valor);
        return valor;
    }
}
