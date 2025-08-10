abstract class Funcionario {
    private String nome;
    private double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    public abstract double calcularSalario();
}

class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + bonus;
    }
}

class Desenvolvedor extends Funcionario {
    private int horasExtras;
    private static final double VALOR_HORA_EXTRA = 50.0;

    public Desenvolvedor(String nome, double salarioBase, int horasExtras) {
        super(nome, salarioBase);
        this.horasExtras = horasExtras;
    }

    public int getHorasExtras() { return horasExtras; }
    public void setHorasExtras(int horasExtras) { this.horasExtras = horasExtras; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (horasExtras * VALOR_HORA_EXTRA);
    }
}

public class Empresa {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Ana", 5000.0, 1500.0);
        Funcionario dev = new Desenvolvedor("Carlos", 4000.0, 10);

        System.out.println(gerente.getNome() + " - Salário: " + gerente.calcularSalario());
        System.out.println(dev.getNome() + " - Salário: " + dev.calcularSalario());
    }

