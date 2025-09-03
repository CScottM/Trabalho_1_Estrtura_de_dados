
public class Carro extends Veiculo{

	private int quantidadePortas;
	@Override
	public double calcularAluguel(int dias) {
		
		return getValorDiaria()+50;
	}
	public int getQuantidadePortas() {
		return quantidadePortas;
	}
	public void setQuantidadePortas(int quantidadePortas) {
		this.quantidadePortas = quantidadePortas;
	}

}
