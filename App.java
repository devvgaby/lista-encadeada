public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Lista objLista = new Lista();

        System.out.println("Lista Encadeada...");

        System.out.println("Criando a lista...");
        objLista.criaLista();

        System.out.println("Adicionando elementos...");
        objLista.addInicio(12);
        objLista.addInicio(7);
        objLista.addInicio(13);
        objLista.addInicio(20);

        System.out.println("Imprimindo a lista em ordem decrescente...");
        objLista.printDecrescente();

        System.out.println("Imprimindo a lista em ordem crescente...");
        objLista.printCrescente(objLista.getPrim());

    }
}