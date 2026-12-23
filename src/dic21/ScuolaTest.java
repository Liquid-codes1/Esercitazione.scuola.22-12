package dic21;

import java.util.ArrayList;
import java.util.Scanner;

public class ScuolaTest 
{

	public static void main(String[] args) 
	{
		Scanner inputTesto = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		ArrayList<Studente> studenti = new ArrayList<>();
		ArrayList<Docente> docenti = new ArrayList<>();
		//ArrayList<Pallavolo> pallavolo = new ArrayList<>();
		boolean torna = true;
		
		while(torna)
		{
		System.out.println("Benvenuto nella scuola JAVITA156!");
		System.out.println("");
		System.out.println("Selezionare una voce del menu: ");
		System.out.println("");
		System.out.println("1. Inserisci uno studente.");
		System.out.println("2. Inserisci un/a docente.");
		System.out.println("3. Inserisci un membro club pallavolo.");
		System.out.println("4. Stampa elenco studenti.");
		System.out.println("5. Stampa elenco docenti.");
		System.out.println("6. Stampa elenco membri club pallavolo.");
		System.out.println("7. Esci dal programma.");
		System.out.println("");
		
		
		int ciclo = inputNumeri.nextInt();
		
		switch(ciclo)
		{
		case 1:
			Studente mioStudente = new Studente();
			
			System.out.println("Inserire il nome dello studente(lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioStudente.setNome(inputTesto.nextLine());
			System.out.println("Inserire il cognome dello studente(lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioStudente.setCognome(inputTesto.nextLine());
			System.out.println("Inserisci l'anno di nascita dello studente: ");
			mioStudente.setAnno(inputNumeri.nextInt());
			System.out.println("Inserisci la classe dello studente (da 1 a 5): ");
			mioStudente.setClasse(inputNumeri.nextInt());
			System.out.println("Inserisci la sezione della classe dello studente (dalla A alla D, rispettare la maiuscola): ");
			mioStudente.setSezione(inputTesto.nextLine().toUpperCase().charAt(0));
			
			break;
		case 2:
			Docente mioDocente = new Docente();
			break;
		case 3:
			break;
		case 4:
			break;
		case 5:
			break;
		case 6:
			break;
		case 7:
			break;
		default:
		}
		}

	}

}
