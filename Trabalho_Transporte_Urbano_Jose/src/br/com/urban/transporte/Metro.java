package br.com.urban.transporte;

public class Metro extends Transporte{
	
	private int NumeroDeVagoes;
	private boolean emManutencao;
	private int DiasFuncionando, Viagens;

	public Metro(String modelo, int capacidade, int numeroDeVagoes) {
		super(modelo, capacidade);
		NumeroDeVagoes = numeroDeVagoes;
	}
	
	public int getViagens() {
		return Viagens;
	}

	public void setViagens(int viagens) {
		Viagens = viagens;
	}

	public int getDiasFuncionando() {
		return DiasFuncionando;
	}

	public void setDiasFuncionando(int diasFuncionando) {
		DiasFuncionando = diasFuncionando;
	}

	public int getNumeroDeVagoes() {
		return NumeroDeVagoes;
	}

	public void setNumeroDeVagoes(int numeroDeVagoes) {
		if (numeroDeVagoes >= 1) {
		NumeroDeVagoes = numeroDeVagoes;
		}else {
			
			System.out.println("Numero de vagões invalido!!");
		}
	}

	@Override
	public void ExibirInformacoes() {
		// TODO Auto-generated method stub
		super.ExibirInformacoes();
		
		System.out.println("Numero de vagões: " + getNumeroDeVagoes());
		System.out.println("Funcionando há: " + getDiasFuncionando() + " dias.");
	}

	@Override
	public boolean VerificarManutencao() {
		
		emManutencao = getDiasFuncionando() > 60;
		
		return emManutencao;
	}

	@Override
	public void RealizarManutencao() {
		if(VerificarManutencao()) {
			
			setDiasFuncionando(0);
			emManutencao = false;
			System.out.println("Metro consertado! Já pode voltar aos trilhos.");
			
		}else {
			
			System.out.println("Metro ainda consegue rodar mais! Não é necessário realizar manutenção.");
		}
	}

	@Override
	public double CalcularTarifa(double Distancia) {
		double Tarifa = 5;
		
		Tarifa = Tarifa * getViagens();
		
		return Tarifa;

		
	}

}
