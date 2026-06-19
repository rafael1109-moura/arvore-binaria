public class Arvore {
    private Folha folha;
    private Arvore esquerda;
    private Arvore direita;

    public Arvore(Folha folha) {
        this.folha = folha;
        this.esquerda = null;
        this.direita = null;
    }

    public Arvore() {
        this.folha = null;
        this.esquerda = null;
        this.direita = null;
    }

    public boolean isEmpty() {
        return this.folha == null;
    }

    
    private int altura(Arvore no) {
        if (no == null || no.isEmpty()) {
            return 0;
        }
        int altEsq = altura(no.esquerda);
        int altDir = altura(no.direita);
        return 1 + Math.max(altEsq, altDir);
    }

    
    private int fatorBalanceamento() {
        return altura(this.esquerda) - altura(this.direita);
    }

    
    private Arvore rotacaoDireita() {
        Arvore novaRaiz = this.esquerda;
        Arvore subArvore = novaRaiz.direita;

        novaRaiz.direita = this;
        this.esquerda = subArvore;

        return novaRaiz;
    }

    private Arvore rotacaoEsquerda() {
        Arvore novaRaiz = this.direita;
        Arvore subArvore = novaRaiz.esquerda;

        novaRaiz.esquerda = this;
        this.direita = subArvore;

        return novaRaiz;
    }

    
    private Arvore balancear() {
        int fb = fatorBalanceamento();

        if (fb > 1) {
            if (this.esquerda != null && this.esquerda.fatorBalanceamento() < 0) {
                this.esquerda = this.esquerda.rotacaoEsquerda();
            }
            return rotacaoDireita();
        }

        if (fb < -1) {
            if (this.direita != null && this.direita.fatorBalanceamento() > 0) {
                this.direita = this.direita.rotacaoDireita();
            }
            return rotacaoEsquerda();
        }

        return this;
    }

    
    public Arvore inserir(Folha novo) {
        if (isEmpty()) {
            this.folha = novo;
            return this;
        }

        if (novo.getValor() < this.folha.getValor()) {
            if (this.esquerda == null) {
                this.esquerda = new Arvore(novo);
            } else {
                this.esquerda = this.esquerda.inserir(novo);
            }
        } else if (novo.getValor() > this.folha.getValor()) {
            if (this.direita == null) {
                this.direita = new Arvore(novo);
            } else {
                this.direita = this.direita.inserir(novo);
            }
        }

        return balancear();
    }

    
    public Arvore remover(int valor) {
        if (isEmpty()) {
            return this;
        }

        if (valor < this.folha.getValor()) {
            if (this.esquerda != null) {
                this.esquerda = this.esquerda.remover(valor);
            }
        } else if (valor > this.folha.getValor()) {
            if (this.direita != null) {
                this.direita = this.direita.remover(valor);
            }
        } else {
            if (this.esquerda == null && this.direita == null) {
                return new Arvore();
            }

            if (this.esquerda == null) {
                return this.direita;
            }

            if (this.direita == null) {
                return this.esquerda;
            }

            Arvore sucessor = encontrarSucessor(this.direita);
            this.folha = sucessor.folha;
            this.direita = this.direita.remover(sucessor.folha.getValor());
        }

        return balancear();
    }

    
    public Arvore atualizar(int valorAntigo, int valorNovo) {
        Arvore novaRaiz = remover(valorAntigo);
        return novaRaiz.inserir(new Folha(valorNovo));
    }

    
    private Arvore encontrarSucessor(Arvore arvore) {
        if (arvore == null) return null;

        while (arvore.esquerda != null) {
            arvore = arvore.esquerda;
        }
        return arvore;
    }

    
    public void imprimirParenteses() {
        if (isEmpty()) return;

        System.out.print(this.folha.getValor());

        boolean hasLeft = this.esquerda != null && !this.esquerda.isEmpty();
        boolean hasRight = this.direita != null && !this.direita.isEmpty();

        if (hasLeft || hasRight) {
            System.out.print("(");

            if (hasLeft) {
                this.esquerda.imprimirParenteses();
            }

            System.out.print(",");

            if (hasRight) {
                this.direita.imprimirParenteses();
            }

            System.out.print(")");
        }
    }
}