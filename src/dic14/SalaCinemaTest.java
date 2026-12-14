package dic14;

import java.util.Scanner;

public class SalaCinemaTest {

	public static void main(String[] args) {
		SalaCinema sala = new SalaCinema(); //istanzio la Sala
		Scanner inputNumeri = new Scanner(System.in); //Scanner per i numeri 
		
		System.out.print("Inserisci il numero di spettatori (minimo 1): ");
		sala.setSpettatori(inputNumeri.nextInt()); //invoco setSpettatori()
		
		sala.generaBiglietti(); //1.genero i biglietti
		sala.assegnaPosti(); //2. li assegno alle tre zone
		sala.stampaRiepilogo(); //3. stampo il riepilogo
		
		inputNumeri.close();
		System.exit(0);
	}
}


