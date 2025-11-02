package estacionamento;

public class Carro {

	public int placa;
	public int manobras;
	
	public Carro() {
		
	}
	
	public Carro(int placa, int manobras) {
		super();
		this.placa = placa;
		this.manobras = manobras;
	}

	public int getPlaca() {
		return placa;
	}

	public void setPlaca(int placa) {
		this.placa = placa;
	}

	public int getManobras() {
		return manobras;
	}

	public void setManobras(int manobras) {
		this.manobras = manobras;
	}
	
	@Override
	public String toString() {
		return "Carro: " + placa + " | Manobras: " + manobras + "\n";
	}
	
}
