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

}
