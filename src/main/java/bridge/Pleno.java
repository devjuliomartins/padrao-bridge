package bridge;

public class Pleno extends Cargo {

    private int numDemandas;

    public Pleno(float salarioBase) {
        super(salarioBase);
    }

    public void setPontosDemandas(int numDemandas) {
        this.numDemandas = numDemandas;
    }

    public float calcularSalario() {
        return this.salarioBase * this.numDemandas * (1 + this.escolaridade.percentualAumento());
    }
}
