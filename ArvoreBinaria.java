

public class ArvoreBinaria {
    private Node raiz;

    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    private Node inserir(Node no, int valor) {
        if (no == null) return new Node(valor);
        if (valor < no.info) no.esquerda = inserir(no.esquerda, valor);
        else if (valor > no.info) no.direita = inserir(no.direita, valor);
        return no;
    }

    public void inOrdem(Node no) {
        if (no != null) {
            inOrdem(no.esquerda);
            System.out.print(no.info + " ");
            inOrdem(no.direita);
        }
    }

    public void preOrdem(Node no) {
        if (no != null) {
            System.out.print(no.info + " ");
            preOrdem(no.esquerda);
            preOrdem(no.direita);
        }
    }

    public void posOrdem(Node no) {
        if (no != null) {
            posOrdem(no.esquerda);
            posOrdem(no.direita);
            System.out.print(no.info + " ");
        }
    }

    public void removerMenor() {
        raiz = removerMenor(raiz);
    }

    private Node removerMenor(Node no) {
        if (no == null) return null;
        if (no.esquerda == null) return no.direita;
        no.esquerda = removerMenor(no.esquerda);
        return no;
    }

    public void removerMaior() {
        raiz = removerMaior(raiz);
    }

    private Node removerMaior(Node no) {
        if (no == null) return null;
        if (no.direita == null) return no.esquerda;
        no.direita = removerMaior(no.direita);
        return no;
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    private Node remover(Node no, int valor) {
        if (no == null) return null;

        if (valor < no.info) no.esquerda = remover(no.esquerda, valor);
        else if (valor > no.info) no.direita = remover(no.direita, valor);
        else {
            if (no.esquerda == null) return no.direita;
            if (no.direita == null) return no.esquerda;
            Node sucessor = menor(no.direita);
            no.info = sucessor.info;
            no.direita = remover(no.direita, sucessor.info);
        }
        return no;
    }

    private Node menor(Node no) {
        while (no.esquerda != null) no = no.esquerda;
        return no;
    }

    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();
        int[] valores = {8, 3, 10, 1, 6, 14, 4, 7, 13};

        for (int v : valores) arvore.inserir(v);

        System.out.print("In-ordem: ");
        arvore.inOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pré-ordem: ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pós-ordem: ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();

        arvore.removerMaior();
        System.out.print("Após remover maior: ");
        arvore.inOrdem(arvore.raiz);
        System.out.println();

        arvore.removerMenor();
        System.out.print("Após remover menor: ");
        arvore.inOrdem(arvore.raiz);
        System.out.println();

        arvore.remover(10);
        System.out.print("Após remover 10: ");
        arvore.inOrdem(arvore.raiz);
        System.out.println();
    }
}
