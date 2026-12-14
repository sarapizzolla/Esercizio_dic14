package dic14;

import java.util.Scanner;

public class SalaCinemaTest {

	public static void main(String[] args) {
		SalaCinema sala = new SalaCinema(); //istanzio la Sala
		Scanner inputNumeri = new Scanner(System.in); //Scanner per i numeri 
		
		System.out.print("Inserisci il numero di spettatori (minimo 1): ");
		sala.setSpettatori(inputNumeri.nextInt()); //invoco setSpettatori()
		
		sala.assegnaPosti();  //assegno i biglietti alle tre zone
		sala.stampaRiepilogo(); //stampo il riepilogo
		
		inputNumeri.close();
		System.exit(0);
	}
}
