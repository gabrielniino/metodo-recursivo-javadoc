import java.util.Scanner;

/**
 * Programa que lê números inteiros do usuário e calcula estatísticas básicas.
 * O programa processa um array de 5 números inteiros e determina:
 * - O menor valor encontrado
 * - A quantidade de números positivos
 * - A quantidade de números negativos ou zero
 * 
 * @author Gabriel G. Pereira
 * @version 1.0
 */
public class Main {

    /**
     * Método recursivo que imprime todos os elementos de um array de inteiros.
     * Percorre o array do índice inicial até o final, imprimindo cada elemento
     * em uma linha separada.
     * 
     * @param a Array de inteiros a ser impresso
     * @param b Índice atual do array (posição a ser impressa)
     */
    public static void x(int [] a, int b) {
        if(b == a.length) {
            return;
        }
        System.out.println(a[b]);
        x(a, b+1);
    }

    /**
     * Método recursivo que analisa um array de números inteiros e calcula estatísticas.
     * O método processa cada elemento do array original e atualiza um array de resultados
     * com as seguintes informações:
     * - Posição 0: menor valor encontrado no array
     * - Posição 1: contador de números positivos (> 0)
     * - Posição 2: contador de números negativos ou zero (<= 0)
     * 
     * @param a Array de inteiros a ser analisado (array original)
     * @param b Array de resultados com 3 posições [menor_valor, positivos, negativos_zero]
     * @param c Índice atual do array sendo processado
     * @return Array de inteiros com as estatísticas calculadas
     */
    public static int [] y(int [] a, int [] b, int c) {
        if(c == a.length) {
            return b;
        }
        if(a[c] > 0) {
            b[1]++;
        } else {
            b[2]++;
        }
        if(a[c] < b[0]) {
            b[0] = a[c];
        }
        return y(a, b, c+1);
    }

    /**
     * Método recursivo que lê números inteiros do usuário via Scanner.
     * Preenche um array de inteiros solicitando entrada do usuário para
     * cada posição, do índice inicial até o final do array.
     * 
     * @param a Array de inteiros a ser preenchido
     * @param b Índice atual do array (posição a ser preenchida)
     * @param v Scanner para leitura da entrada do usuário
     */
    public static void z(int [] a, int b, Scanner v) {
        if(b == a.length) {
            return;
        }
        a[b] = v.nextInt();
        z(a, b+1, v);
    }

    /**
     * Método principal que coordena a execução do programa.
     * Sequência de operações:
     * 1. Cria um array de 5 inteiros
     * 2. Lê 5 números do usuário usando o método z()
     * 3. Inicializa array de resultados com o primeiro elemento como menor valor inicial
     * 4. Calcula estatísticas usando o método y()
     * 5. Exibe os resultados usando o método x()
     * 
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        /** Array principal que armazena os 5 números inteiros fornecidos pelo usuário */
        int []a = new int[5];
        
        /** Contador/índice inicializado em zero para controle das operações recursivas */
        int c = 0;
        
        /** Scanner para leitura da entrada do usuário */
        Scanner s = new Scanner(System.in);
        
        // Lê os 5 números do usuário
        z(a, c, s);
        
        /** 
         * Array de resultados com 3 posições:
         * [0] = menor valor (inicializado com o primeiro elemento do array)
         * [1] = contador de números positivos (inicializado em 0)
         * [2] = contador de números negativos/zero (inicializado em 0)
         */
        int []b = {a[0], 0, 0};
        
        // Calcula as estatísticas
        b = y(a, b, c);
        
        // Exibe os resultados
        x(b, c);
    }
}