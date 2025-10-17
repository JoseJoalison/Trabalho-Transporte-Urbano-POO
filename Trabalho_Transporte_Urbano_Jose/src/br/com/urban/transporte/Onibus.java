package br.com.urban.transporte;

public class Onibus extends Transporte{
	
	private boolean PossuiArCondicionado;
	private boolean emManutencao;
	private int KM_Rodados;
	
	
	public boolean getPossuiArCondicionado() {
		return PossuiArCondicionado;
	}

	public void setPossuiArCondicionado(boolean possuiArCondicionado) {
		PossuiArCondicionado = possuiArCondicionado;
	}

	public int getKM_Rodados() {
		return KM_Rodados;
	}

	public void setKM_Rodados(int kM_Rodados) {
		KM_Rodados = kM_Rodados;
	}

	public Onibus(String modelo, int capacidade, boolean possuiArCondicionado) {
		super(modelo, capacidade);
		PossuiArCondicionado = possuiArCondicionado;
	}
	
	

	@Override
	public double CalcularTarifa(double Distancia) {
		
		double tarifa, acrescimokm; 
		tarifa = 5.5;
		acrescimokm = 1.0;
		
		tarifa = tarifa + (Distancia * acrescimokm);
		
		return tarifa;
		
	}

	@Override
	public void ExibirInformacoes() {

		super.ExibirInformacoes();
		System.out.println(getPossuiArCondicionado() ? "Sim, temos ar geladinho!" : "Não, o calor prevalece.");
	}

	@Override
	public boolean VerificarManutencao() {
			
		emManutencao = getKM_Rodados() > 30000;
		
		return emManutencao;
		}

	@Override
	public void RealizarManutencao() {
		if(VerificarManutencao()) {
			
			setKM_Rodados(0);
			emManutencao = false;
			System.out.println("Onibus consertado! Já pode voltar a pista.");
			
		}else {
			
			System.out.println("Onibus ainda consegue rodar mais! Não é necessário realizar manutenção.");
		}
		
	}
	
	

}
