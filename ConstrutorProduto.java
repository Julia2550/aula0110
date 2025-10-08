package Atividades;

public class ConstrutorProduto {
	
	public static void main(String[] args) {
		Produtoo produto1 = new Produtoo("Arroz", 5.99);
		Produtoo produto2 = new Produtoo("Feijão", 7.49);
		System.out.println(produto1.getNome() + " - R$ " + produto1.getPreco());
		System.out.println(produto2.getNome() + " - R$ " + produto2.getPreco());
		}
		}

