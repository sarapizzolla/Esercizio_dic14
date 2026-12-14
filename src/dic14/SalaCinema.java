package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class SalaCinema {
	
	//ogni zona ha 100 posti, la sala ne ha 300
	private final int POSTI_ZONA = 100;
	private final int CAPIENZA = 300;
	
	private int spettatori; //spettatori che entrano in sala
	
	private ArrayList<Integer> sinistra = new ArrayList<Integer>();
	private ArrayList<Integer> centro = new ArrayList<Integer>();
	private ArrayList<Integer> destra = new ArrayList<Integer>();
	
	
	Scanner inputNumeri = new Scanner(System.in);
	
	public void setSpettatori(int spettatori) {
		//regola: almeno uno spettatore, entrano solo i primi 300, gli altri restano fuori
		boolean ancora = true;
		do {
			if (spettatori > CAPIENZA) {
				this.spettatori = CAPIENZA;
				System.out.println("Sala al completo! Entrano " + CAPIENZA + " spettatori, " + (spettatori - CAPIENZA) + " restano fuori.");
				ancora = false;
			} 
			
			if (spettatori > 0 && spettatori <= CAPIENZA) {
				this.spettatori = spettatori;
				ancora = false;
			}
			
			
			if (spettatori <= 0) { //nessuno spettatore, regola non rispettata
				System.out.println("Deve esserci almeno uno spettatore");
				System.out.print("Inserisci il numero di spettatori: ");
				spettatori = inputNumeri.nextInt();
			}
		} while (ancora);
	} 
		
	public int getSpettatori() { 
		return spettatori;
	}
	
	
	
	public void setSinistra(int biglietto) {
		//regola: la zona non può superare 100 posti
		if (sinistra.size() < POSTI_ZONA) {
			sinistra.add(biglietto);
		}
	}
	
	public ArrayList<Integer> getSinistra() {
		return sinistra;
	}
	
	public void setCentro(int biglietto) {
		//regola: la zona non può superare 100 posti
		if (centro.size() < POSTI_ZONA) {
			centro.add(biglietto);
		}
	}
	
	public ArrayList<Integer> getCentro() {
		return centro;
	}
	
	public void setDestra(int biglietto) {
		//regola: la zona non può superare 100 posti
		if(destra.size() < POSTI_ZONA) {
			destra.add(biglietto);
		}
	}
	
	public ArrayList<Integer> getDestra() {
		return destra;
	}
		
		//assegno i biglietti a rotazione
		public void assegnaPosti() {
			int turno = 0;
			
			for (int biglietto = 1; biglietto <= getSpettatori(); biglietto++) {
				if (turno == 0) {
					setCentro(biglietto);
				}
				if (turno == 1) {
					setSinistra(biglietto);
				}
				if (turno == 2) {
					setDestra(biglietto);
				}
				turno++;
				if (turno == 3) {
					turno = 0;
				}
			}
		}
		//stampo il riepilogo
		public void stampaRiepilogo() {
			System.out.print("Zona sinistra:  ");
				for (int i = 0; i < getSinistra().size(); i++) {
					System.out.print(getSinistra().get(i) + " ");
					}
				System.out.println(); //vado a capo
				
			System.out.print("Zona centrale:  ");
				for (int i = 0; i < getCentro().size(); i++) {
					System.out.print(getCentro().get(i) + " ");
				}
				System.out.println();
				
			System.out.print("Zona destra:    ");
				for (int i = 0; i < getDestra().size(); i++) {
					System.out.print(getDestra().get(i) + " ");
				}
				System.out.println();
				
				System.out.println("Assegnati " + getSinistra().size() + " posti a sinistra, " + getCentro().size() + " posti al centro, " + getDestra().size() + " posti a destra;");
				System.out.println("totale " + getSpettatori() + " spettatori.");
				
	}
}