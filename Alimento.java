package com.minimarket.app;

public class Alimento extends Produto {
	
	private String dataDeValidade;
	
	public Alimento (String nome, double preco, String codigoDeBarras, String dataDeValidade) {
	super(nome, preco, codigoDeBarras);
	this.dataDeValidade = dataDeValidade;
	}
	@Override
	public void exibirInformacoes() {
		super.exibirInformacoes();
		System.out.println("Data de Validade: " + this.dataDeValidade);
	}
	@Override
	public double calcularImposto() {
		return getPreco() *0.05;
	}
}