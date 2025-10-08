package Atividade1;

public class Moto extends Veiculo{
	
  public int getCilindrada() {
		return cilindrada;
     }
		public Moto(int cilindrada) {
	 super(cilindrada);
		}

	public void setCilindrada(int cilindrada) {
		this.cilindrada = cilindrada;
	}

  int cilindrada;

}
