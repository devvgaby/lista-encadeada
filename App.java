public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("Hello, World!");

        fila();
        pilha();
        listaSimples();
    }

    public static void fila() {
        System.out.println("\n*Fila* enqueue(x) e dequeue()");

        Fila minhaFila = new Fila();

        System.out.println("Criando a fila...");
        minhaFila.criaFila();

        System.out.println("Adicionando elementos...");
        minhaFila.enqueue(3);
        minhaFila.enqueue(4);
        minhaFila.enqueue(5);
        minhaFila.enqueue(8);

        System.out.println("Fila atual:");
        minhaFila.print(minhaFila.getHead());

        System.out.println("Removendo elemento da fila...");
        minhaFila.dequeue();

        System.out.println("Fila após dequeue:");
        minhaFila.print(minhaFila.getHead());
    }

    public static void pilha() {
        System.out.println("\n*Pilha*");

        Pilha minhaPilha = new Pilha();

        System.out.println("Criando a pilha...");
        minhaPilha.criaPilha();

        System.out.println("Adicionando elementos...");
        minhaPilha.push(23);
        minhaPilha.push(20);
        minhaPilha.push(12);

        System.out.println("Removendo elementos...");
        minhaPilha.pop(); // tira 12
        minhaPilha.pop(); // tira 20
        minhaPilha.pop(); // tira 23
        minhaPilha.pop(); // teste

        System.out.println("Estado final da pilha:");
        minhaPilha.print();
    }

    public static void listaSimples() {
        System.out.println("\n*Lista Encadeada Ordenada*");

        Lista objLista = new Lista();

        System.out.println("Criando a lista...");
        objLista.criaLista();

        System.out.println("Adicionando elementos ordenados...");
        objLista.addOrdenado(30);
        objLista.addOrdenado(17);
        objLista.addOrdenado(13);
        objLista.addOrdenado(22);

        System.out.println("Imprimindo a lista em ordem decrescente...");
        objLista.printDecrescente();

        System.out.println("Imprimindo a lista em ordem crescente...");
        objLista.printCrescente(objLista.getPrim());
    }
}