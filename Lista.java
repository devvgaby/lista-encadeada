public class Lista {

    private Nodo prim;

    public void criaLista() {
        this.prim = null;
    }

    public void addInicio(int valor) {
        Nodo novo = new Nodo();
        novo.setValor(valor);
        novo.setProx(prim);
        prim = novo;
    }

    public void printDecrescente() {
        for (Nodo n = prim; n != null; n = n.getProx()) {
            System.out.println(n.getValor());
        }
    }

    public void printCrescente(Nodo n) {
        if (n == null)
            return;

        printCrescente(n.getProx());
        System.out.println(n.getValor());
    }

    public Nodo getPrim() {
        return prim;
    }

    public void addOrdenado(int valor) {

        Nodo novo = new Nodo();
        novo.setValor(valor);

        if (prim == null) {
            prim = novo;
            return;
        }

        if (valor < prim.getValor()) {
            novo.setProx(prim);
            prim = novo;
            return;
        }

        Nodo atual = prim;

        while (atual.getProx() != null &&
                atual.getProx().getValor() < valor) {

            atual = atual.getProx();
        }

        novo.setProx(atual.getProx());
        atual.setProx(novo);
    }

}
