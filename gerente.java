class Gerente extends Funcionario {
    private double bonusPercentual;
    public Gerente (String nome, double salarioBase, double bonusPercentual){
        super (nome, salarioBase);
        this.bonusPercentual = bonusPercentual;
    }
    

    @Override
    public double calcularPagamento() {
        return getSalarioBase() * (1.0 + bonusPercentual);
    }
}