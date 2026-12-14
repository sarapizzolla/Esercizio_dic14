package dic14;

import java.util.Scanner;

public class SalaCinema {
	
	//ogni zona ha 100 posti, la sala ne ha 300
	private final int POSTI_ZONA = 100;
	private final int CAPIENZA = 300;
	
	private int spettatori; //spettatori totali
	private int[] biglietti; //biglietti numerati
	
	private int[] sinistra = new int[POSTI_ZONA]; //biglietti della zona sinistra
	private int[] centro = new int[POSTI_ZONA]; //...zona centrale
	private int[] destra = new int[POSTI_ZONA]; //...zona destra 
	
	private int postiSinistra = 0; //posti occupati a sinistra
	private int postiCentro = 0; //...al centro
	private int postiDestra = 0; //...a destra 
	
	Scanner inputNumeri = new Scanner(System.in);
	
	public void setSpettatori(int spettatori) {
		//regola: spettatori da 1 a 300
		boolean ancora = true;
		do {
			if (spettatori > 0 && spettatori <= CAPIENZA) {
				this.spettatori = spettatori;
				ancora = false;
			} else {
				System.out.println("Gli spettatori devono essere da 1 a " + CAPIENZA);
				System.out.print("Inserisci il numero di spettatori: ");
				spettatori = inputNumeri.nextInt();
			}
		} while (ancora);
	} 
		
	
	public int getSpettatori() { 
		return spettatori;
	}
	//1. genero i biglietti numerati
	public void generaBiglietti() {
		biglietti = new int[getSpettatori()];
		for (int i = 0; i < getSpettatori(); i++) {
			biglietti[i] = i+1;
		}
	}
	
	//2.assegno i biglietti a rotazione 
	public void assegnaPosti() {
		int turno = 0;
		
		for (int i = 0; i < biglietti.length; i++) {
			if (turno == 0) {
				centro[postiCentro] = biglietti[i];
				postiCentro++;
			}
			if (turno == 1) {
				sinistra[postiSinistra] = biglietti[i];
				postiSinistra++;
			}
			if (turno == 2) {
				destra[postiDestra] = biglietti[i];
				postiDestra++;
			}
			
			turno++;
			if (turno == 3) {
				turno = 0;
			}
		}
	}
	
	//3. stampo il riepilogo
	public void stampaRiepilogo() {
		System.out.print("Zona sinistra:  ");
		for (int i = 0; i < postiSinistra; i++) {
			System.out.print(sinistra[i] + " ");
		}
		System.out.println(); //vado a capo
		
		System.out.print("Zona centrale:  ");
		for (int i = 0; i < postiCentro; i++) {
			System.out.print(centro[i] + " ");
		}
		System.out.println();
		
		System.out.print("Zona destra:    ");
		for (int i = 0; i < postiDestra; i++) {
			System.out.print(destra[i] + " ");
		}
		System.out.println();
		
		System.out.println("Assegnati " + postiSinistra + " posti a sinistra, " + postiCentro + " posti al centro, " + postiDestra + " posti a destra;");
		System.out.println("totale " + getSpettatori() + " spettatori.");
	}
}
