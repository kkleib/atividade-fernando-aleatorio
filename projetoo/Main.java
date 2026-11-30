public class Main {
    private static long estadoPseudoAleatorio = System.nanoTime();

    private static int proximoAleatorioIntervalo(int minimo, int maximo) {
        estadoPseudoAleatorio = (estadoPseudoAleatorio * 6364136223846793005L + 1442695040888963407L);
        long positivo = estadoPseudoAleatorio >>> 1;
        int amplitude = maximo - minimo + 1;
        return minimo + (int) (positivo % amplitude);
    }

    public static void main(String[] args) {
        int tamanho = 1000;
        int[] vetor = new int[tamanho];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = proximoAleatorioIntervalo(-9999, 9999);
        }

        System.out.println("Vetor na ordem de geracao:");
        System.out.print("[");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();
        for (int i = 0; i < vetor.length; i++) {
            lista.inserirOrdenado(vetor[i]);
        }

        System.out.println("\nLista em ordem crescente:");
        lista.imprimirCrescente();

        System.out.println("\nLista em ordem decrescente:");
        lista.imprimirDecrescente();

        lista.removerPrimos();

        System.out.println("\nLista apos remocao dos numeros primos (ordem crescente):");
        lista.imprimirCrescente();

        System.out.println("\nLista apos remocao dos numeros primos (ordem decrescente):");
        lista.imprimirDecrescente();
    }
}