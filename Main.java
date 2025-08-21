package com.minimarket.app;

import com.minimarket.app.Produto;
import com.minimarket.app.Alimento;
import com.minimarket.app.Eletronico;

public class Main {

	public static void main(String[] args) {
		
	System.out.println("\n---------- Produto Genérico ----------");
	Produto produtoGenerico = new Produto("Caderno", 15.00, "12345");
	produtoGenerico.exibirInformacoes();
	System.out.println("Imposto a pagar: R$" + String.format("%.2f"), produtoGenerico.calcularImposto()));
		
	System.out.println("\n---------- Produto Eletrônico ----------");
	
	Eletronico smartphone - new Eletronico("Iphone 15", 5000.00, "98554", 12);
	produto smartphone.exibirInformacoes();
	System.out.println("Imposto a pagar: R$" + String.format("%.2f", smartphone.calcularImposto()));
	
	System.out.println("\n---------- Produto Alimento ----------");
	
	Alimento feijao = new Alimento("Feijão", 8.50, "5498894, "30/08/2025);
	feijao.exibirInformacoes();
	System.out.println("Imposto a pagar: R$" + String.format("%.2f", feijao.calcularImposto()));
	
	}

}
