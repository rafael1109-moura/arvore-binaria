public class App {
    public static void main(String[] args) {

        Arvore arvore = new Arvore();

        // Inserções
        int[] valores = {10, 20, 30, 40, 50, 25};

        for (int v : valores) {
            arvore = arvore.inserir(new Folha(v));
        }

        System.out.println("Após inserções:");
        arvore.imprimirParenteses();
        System.out.println();

        // Remoções
        arvore = arvore.remover(40);
        arvore = arvore.remover(10);

        System.out.println("Após remoções:");
        arvore.imprimirParenteses();
        System.out.println();

        // Atualização (trocar valor)
        arvore = arvore.atualizar(25, 60);

        System.out.println("Após atualizar (25 -> 60):");
        arvore.imprimirParenteses();
        System.out.println();
    }
}