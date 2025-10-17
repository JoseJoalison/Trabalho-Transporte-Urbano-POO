package br.com.urban.transporte;

public abstract class Transporte implements Manutenivel{
	
	private String Modelo;
	private int Capacidade;
	
	
	public Transporte(String modelo, int capacidade) {
		super();
		Modelo = modelo;
		Capacidade = capacidade;
		
	}
	public String getModelo() {
		return Modelo;
	}
	public void setModelo(String modelo) {
		Modelo = modelo;
	}
	public int getCapacidade() {
		return Capacidade;
	}
	
	public void setCapacidade(int capacidade) {
		if (capacidade >= 1) {
		Capacidade = capacidade;
		} else {
			System.out.println("Capacidade inválida!!");
		}
		
	}
	
	public abstract double CalcularTarifa(double Distancia);
	
	public void ExibirInformacoes(){
		System.out.println("Veiculo possui a capacidade de: " + getCapacidade());
		System.out.println("Modelo: " + getModelo());
		
	};
	
	

}
