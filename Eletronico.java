package com.minimarket.app;

public class Eletronico extends Produto {
	
	private int garantiaMeses;
	
	public Eletronico(String nome, double preco, String codigoDeBarras, int GarantiaMeses) {
		//Chama o construtor da classe pai (Produto)
		super(nome, preco, codigoDeBarras);
		this.garantiaMeses = garantiaMeses;
	}
	@Override
	public void exibirInformacoes(){
		//Chama a exibição de informações da classe pai e adiciona a garantia
		super.exibirInformacoes();
		System.out.println("Garantia: " + this.garantiaMeses + "meses");
	}
	
	@Override
	public double calcularImposto() {
		//Usa o método getPreco() da classe pai para calcular o imposto
		return getPreco() * 0.15;
	}
}
