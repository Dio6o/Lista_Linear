public class FilaAviao {
    private Nodo inicio;
    private Nodo fim;
    private int tamanho;

    public FilaAviao() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void enqueue(Aviao a) {
        Nodo novo = new Nodo(a);
        if (vazia()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProx(novo);
            fim = novo;
        }
        tamanho++;
    }

    public Aviao dequeue() {
        if (vazia()) return null;
        Aviao val = inicio.getDado();
        inicio = inicio.getProx();
        if (inicio == null) fim = null;
        tamanho--;
        return val;
    }

    public Aviao peek() {
        if (vazia()) return null;
        return inicio.getDado();
    }

    public Aviao dequeEmergencia() {
        Nodo aux = inicio;
        Nodo prev = null;
        while (aux != null) {
            if (aux.getDado().getCombustivel() <= 0) {
                if (prev == null) inicio = aux.getProx();
                else prev.setProx(aux.getProx());
                if (aux == fim) fim = prev;
                tamanho--;
                return aux.getDado();
            }
            prev = aux;
            aux = aux.getProx();
        }
        return null;
    }

    public boolean temEmergencia() {
        Nodo aux = inicio;
        while (aux != null) {
            if (aux.getDado().getCombustivel() <= 0){
                return true;
            }
            aux = aux.getProx();
        }
        return false;
    }

    public void decrementarCombustivel() {
        Nodo aux = inicio;
        while (aux != null) {
            aux.getDado().setCombustivel(aux.getDado().getCombustivel() - 1);
            aux = aux.getProx();
        }
    }

    public boolean vazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public void mostrar() {
        if (vazia()) {
            System.out.print("Fila vazia");
            return;
        }
        Nodo aux = inicio;
        System.out.print("Frente -> ");
        while (aux != null) {
            System.out.print("ID" + aux.getDado().getId());
            if (aux.getDado().getCombustivel() >= 0) System.out.print("(cb:" + aux.getDado().getCombustivel() + ")");
            System.out.print(" ");
            aux = aux.getProx();
        }
        System.out.print("<- Fim");
    }
}

