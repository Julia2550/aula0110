package Atividades;
public class ObjetoContaBancaria {
	
	public static void main(String[] args) {
	ContaBancaria conta= new ContaBancaria(100000.00);
	// SALDO INICIAL
	System.out.println(conta.getSaldo());
	//DEPÓSITOS
    conta.depositar(500);
	conta.depositar(1000);
	//MOSTRAR SALDO APÓS 2 DEPÓSITOS
    System.out.println(conta.getSaldo());
	//SAQUE
	conta.sacar(1500);
	//MOSTRAR PÓS SAQUE
	System.out.println(conta.getSaldo());
	}
    }