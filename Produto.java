public class Produto {
    public String nome;
    public double preco;
    public int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public double calcularValorTotalEmEstoque() {
        return preco * quantidadeEmEstoque;
    }

    public boolean estaDisponivel() {
        return quantidadeEmEstoque > 0;
    }

    public static void main(String[] args) {
        Produto p = new Produto("Teclado", 150.0, 10);
        System.out.println("Valor total em estoque: R$ " + p.calcularValorTotalEmEstoque());
        System.out.println("Disponível? " + p.estaDisponivel());

        p.preco = 200.0;
        p.quantidadeEmEstoque = 0;
        System.out.println("Após atualização:");
        System.out.println("Disponível? " + p.estaDisponivel());
    }
}
