package Atividades;
import java.util.Scanner;
public class Atividade06 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		ContaBancaria conta = new ContaBancaria(100000.00);
		System.out.println("Saldo inicial: R$ " + conta.getSaldo());
		System.out.print("Digite o valor para sacar: ");
		double valorSaque = ler.nextDouble();
		conta.sacar(valorSaque);
		System.out.println("Saldo após saque: R$ " + conta.getSaldo());
		System.out.print("Digite o valor para depositar: ");
		double valorDeposito = ler.nextDouble();
		conta.depositar(valorDeposito);
		System.out.println("Saldo final: R$ " + conta.getSaldo());
		ler.close();
		}
		}