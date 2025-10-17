package br.com.urban.main;

import br.com.urban.transporte.*;

public class Main {

	public static void main(String[] args) {
		
		int capacidadeBase;
		
		capacidadeBase = 10;
		
		Onibus objOnibus = new Onibus( "Caranga veia" , capacidadeBase, false);
		
		System.out.println("------------x Onibus x--------------\n");
		
		objOnibus.setKM_Rodados(300000000);
		objOnibus.ExibirInformacoes();
		System.out.println("Tarifa: "+ objOnibus.CalcularTarifa(2));
		objOnibus.RealizarManutencao();
		
		System.out.println("\n--------------------------\n");
		
		Metro objMetro = new Metro( "Trem DF" , capacidadeBase , 3); 
		
		System.out.println("------------x Metro x--------------\\n");
		
		objMetro.setViagens(3);
		objMetro.ExibirInformacoes();
		System.out.println("Tarifa: "+ objMetro.CalcularTarifa(2));
		objMetro.RealizarManutencao();

		System.out.println("\n--------------------------\n");
		
		Bicicleta objBicicleta = new Bicicleta( "Bike de burguês" , capacidadeBase , true); 
		
		System.out.println("------------x Bicicleta x--------------\\n");
		
		objBicicleta.setMinutoUso(3000);
		objBicicleta.ExibirInformacoes();
		System.out.println("Tarifa: "+ objBicicleta.CalcularTarifa(2));
		objBicicleta.RealizarManutencao();

		System.out.println("\n--------------------------\n");
	}

}
