import java.util.ArrayList;
import java.util.List;

public class Principal {
	public static void main(String[] args) {
		
		Carro c1 = new Carro();
		c1.setMarca("Fiat");
		c1.setModelo("Pulse");
		c1.setPlaca("OZZ4879");
		c1.setValorDiaria(130);
		double valorAlugelCarro = c1.calcularAluguel(10);
		
		
		Moto m1 = new Moto();
		m1.setMarca("Honda");
		m1.setModelo("CG160");
		m1.setPlaca("ODY2206");
		m1.setValorDiaria(90);
		double valorAluguelMoto = m1.calcularAluguel(20);
		
		Caminhao cm1 = new Caminhao();
		cm1.setMarca("Volvo");
		cm1.setModelo("FH 560");
		cm1.setPlaca("KTY3687");
		cm1.setValorDiaria(240);
		double valorAluguelCaminhao = cm1.calcularAluguel(15);
		
		List<Veiculo> veiculos = new ArrayList<Veiculo>();
	veiculos.add(c1);
	veiculos.add(m1);
	veiculos.add(cm1);
		
		for (Veiculo veiculo : veiculos) {
			System.out.println(veiculo.getMarca()+veiculo.getModelo()+veiculo.getValorDiaria());
		}
	}
}
