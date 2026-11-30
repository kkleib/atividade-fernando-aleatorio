public class ListaDuplamenteEncadeada {
    private No inicio;
    private No fim;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirOrdenado(int valor) {
        No novo = new No(valor);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
            return;
        }

        if (valor <= inicio.valor) {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
            return;
        }

        if (valor >= fim.valor) {
            novo.anterior = fim;
            fim.proximo = novo;
            fim = novo;
            return;
        }

        No atual = inicio.proximo;
        while (atual != null && atual.valor < valor) {
            atual = atual.proximo;
        }

        No ant = atual.anterior;
        ant.proximo = novo;
        novo.anterior = ant;
        novo.proximo = atual;
        atual.anterior = novo;
    }

    public void imprimirCrescente() {
        if (inicio == null) {
            System.out.println("[]");
            return;
        }
        No atual = inicio;
        System.out.print("[");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(", ");
            }
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    public void imprimirDecrescente() {
        if (fim == null) {
            System.out.println("[]");
            return;
        }
        No atual = fim;
        System.out.print("[");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.anterior != null) {
                System.out.print(", ");
            }
            atual = atual.anterior;
        }
        System.out.println("]");
    }

    private boolean ehPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        for (int divisor = 3; divisor * divisor <= numero; divisor += 2) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public void removerPrimos() {
        No atual = inicio;

        while (atual != null) {
            No proximoNo = atual.proximo;

            if (ehPrimo(atual.valor)) {
                if (atual == inicio && atual == fim) {
                    inicio = null;
                    fim = null;
                } else if (atual == inicio) {
                    inicio = atual.proximo;
                    inicio.anterior = null;
                } else if (atual == fim) {
                    fim = atual.anterior;
                    fim.proximo = null;
                } else {
                    atual.anterior.proximo = atual.proximo;
                    atual.proximo.anterior = atual.anterior;
                }
            }

            atual = proximoNo;
        }
    }
}