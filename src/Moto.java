
public class Moto extends Veiculo{
private int cilidrada; 
	@Override
	public double calcularAluguel(int dias) {
		
		return getValorDiaria()*0.95;
	}
	public int getCilidrada() {
		return cilidrada;
	}
	public void setCilidrada(int cilidrada) {
		this.cilidrada = cilidrada;
	}

}
