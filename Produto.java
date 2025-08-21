package com.minimarket.app;

public class Produto {
	private String nome;
	private double preco;
	private String codigoDeBarras;
	
	public Produto(String nome, double preco, String codigoDeBarras) {
		this.nome = nome;
		this.preco = preco;
		this.codigoDeBarras = codigoDeBarras;
	}
	
	public void exibirInformacoes() {
		System.out.println("Nome: " + this.nome);
		System.out.println("Preco: " + this.preco);
		System.out.println("Código de Barras: " + codigoDeBarras);
	}
	
	public double calcularImposto() {
		//Imposto padrão 10% para produtos genéricos
		return this.preco * 0.10;
	}
	
	//Métodos Getters para acessar os atributos privados
	public String getNome() {
		return nome;
	}
	public double getPreco() {
		return preco;
	}
}
