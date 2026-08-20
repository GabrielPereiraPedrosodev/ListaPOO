package pctCarros;

public class Main {
	  public static void main(String[] args) {

	        Carros carro = new Carros("toyota","corolla",2025,4
	        );

	        Motos moto = new Motos("honda","cb 500",2024,500
	        );

	        System.out.println("carro ");
	        carro.exibirInfo();

	        System.out.println();

	        System.out.println(" moto ");
	        moto.exibirInfo();
	    }

}
