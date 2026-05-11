public class Nodo {

    private Aviao dado;
    private Nodo proximo;

    public Nodo(Aviao dado) {
        this.dado = dado;
        this.proximo = null;
    }

    public Aviao getDado() {
        return dado;
    }

    public void setDado(Aviao dado) {
        this.dado = dado;
    }

    public Nodo getProx() {
        return proximo;
    }

    public void setProx(Nodo prox) {
        this.proximo = prox;
    }

}
