package br.com.urban.transporte;

public class Bicicleta extends Transporte{

	private boolean Eletrica;
	private boolean emManutencao;
	private int MinutoUso;
	
	public Bicicleta(String modelo, int capacidade, boolean eletrica) {
		super(modelo, capacidade);
		Eletrica = eletrica;
	}

	@Override
	public void setCapacidade(int capacidade) {
		
		if (capacidade >= 1 && capacidade < 3) {
		super.setCapacidade(capacidade);

		} else {
			System.out.println("Bike não aguenta isso tudo!!");
		}
	}

	public int getMinutoUso() {
		return MinutoUso;
	}

	public void setMinutoUso(int minutoUso) {
		MinutoUso = minutoUso / 60;
	}

	public boolean isEletrica() {
		return Eletrica;
	}

	public void setEletrica(boolean eletrica) {
		Eletrica = eletrica;
	}

	@Override
	public void ExibirInformacoes() {
		super.ExibirInformacoes();
		
		System.out.println(isEletrica() ? "Essa bike é eletrica!!" : "Essa bike não é eletrica!!");
	}

	@Override
	public boolean VerificarManutencao() {
		
		emManutencao = getMinutoUso() > 10080;
		
		return emManutencao;
	}

	@Override
	public void RealizarManutencao() {
		if(VerificarManutencao()) {
			
			setMinutoUso(MinutoUso);
			emManutencao = false;
			System.out.println("Bike consertada! Já pode voltar as ruas.");
			
		}else {
			
			System.out.println("Bike ainda consegue rodar mais! Não é necessário realizar manutenção.");
		}
	}

	@Override
	public double CalcularTarifa(double Distancia) {
		double tarifa;
		
		tarifa = getMinutoUso() * (isEletrica() ? 0.25 : 0.10);
		
		return tarifa;
		
	}
	
}
