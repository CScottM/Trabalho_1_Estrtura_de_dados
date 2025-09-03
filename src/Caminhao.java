
public class Caminhao extends Veiculo {
private double capacidadeCarga;
	@Override
	public double calcularAluguel(int dias) {
		
		return getValorDiaria()+200;
	}
	public double getCapacidadeCarga() {
		return capacidadeCarga;
	}
	public void setCapacidadeCarga(double capacidadeCarga) {
		this.capacidadeCarga = capacidadeCarga;
	}

}
