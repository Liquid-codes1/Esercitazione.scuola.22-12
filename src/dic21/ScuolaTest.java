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
		ArrayList<Socio> soci = new ArrayList<>();
		boolean torna = true;
		
		do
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
			if(!mioStudente.setAnno(inputNumeri.nextInt()))
				{
					break;
				}
			System.out.println("Inserisci la classe dello studente (da 1 a 5): ");
			mioStudente.setClasse(inputNumeri.nextInt());
			System.out.println("Inserisci la sezione della classe dello studente (dalla A alla D, rispettare la maiuscola): ");
			mioStudente.setSezione(inputTesto.nextLine().toUpperCase().charAt(0));
			System.out.println("Dati inseriti correttamente! Generazione della matricola in corso...");
			System.out.println("");
			mioStudente.setMatricola();
			System.out.println("Matricola -" + mioStudente.getMatricola() + "- generata correttamente!");
			System.out.println("Inserire la data del certificato medico (non più vecchio di 2 anni, siamo nel 2026): ");
			mioStudente.setAnnoCertificato(inputNumeri.nextInt());
			System.out.println("Inserire il cognome del medico refertante (lunghezza minima 2 caratteri, lunghezza massima 12 caratteri): ");
			mioStudente.setMedico(inputTesto.nextLine());
			System.out.println("Certificato datato: " + mioStudente.getAnnoCertificato() + " e refertato dal Dott. " + mioStudente.getMedico() + " inserito correttamente!");
			System.out.println("Studente " + mioStudente.getNome() + " " +  mioStudente.getCognome() + ", nato/a nel " + mioStudente.getAnno() + " della classe: " + mioStudente.getClasse() + mioStudente.getSezione() + " con certificato medico datato " + mioStudente.getAnnoCertificato() + " rilasciato dal Dott/ssa. " + mioStudente.getMedico() + " inserito/a correttamente!");
			studenti.add(mioStudente);
			break;
		case 2:
			Docente mioDocente = new Docente();
			System.out.println("Inserire il nome del/la docente(lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioDocente.setNome(inputTesto.nextLine());
			System.out.println("Inserire il cognome del/la docente(lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioDocente.setCognome(inputTesto.nextLine());
			System.out.println("Inserisci l'anno di nascita del/la docente: ");
			if(!mioDocente.setAnno(inputNumeri.nextInt()))
			{
				break;
			}
			System.out.println("Inserire la materia da abbinare al/la docente (Inserire l'intero corrispondente: 1 = Scienze, 2 = Italiano, 3 = Matematica, 4 = Storia, 5 = Geografia, 6 = Inglese, 7 = Arte, 8 = Religione, 9 = Educazione Fisica): ):");
			mioDocente.setMateria(inputTesto.nextLine());
			System.out.println("Docente " + mioDocente.getNome() + " " + mioDocente.getCognome() + ", nato/a nel " + mioDocente.getAnno() + " che insegna: " + mioDocente.getMateria() + " inserito/a correttamente!");
			docenti.add(mioDocente);
			break;
		case 3: 
			Socio mioSocio = new Socio();
			System.out.println("Inserire il nome del socio del club (lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioSocio.setNome(inputTesto.nextLine());
			System.out.println("Inserire il cognome del socio del club(lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri):");
			mioSocio.setCognome(inputTesto.nextLine());
			System.out.println("Inserire la data del certificato medico (non più vecchio di 2 anni, siamo nel 2026): ");
			mioSocio.setAnnoCertificato(inputNumeri.nextInt());
			System.out.println("Inserire il cognome del medico refertante (lunghezza minima 2 caratteri, lunghezza massima 12 caratteri): ");
			mioSocio.setMedico(inputTesto.nextLine());
			System.out.println("Certificato datato: " + mioSocio.getAnnoCertificato() + " e refertato dal Dott. " + mioSocio.getMedico() + " inserito correttamente!");
			soci.add(mioSocio);
			System.out.println("Socio " + mioSocio.getNome() + " " +  mioSocio.getCognome() + ", con certificato medico datato " + mioSocio.getAnnoCertificato() + " rilasciato dal Dott/ssa. " + mioSocio.getMedico() + " inserito/a correttamente!");
			break;
		case 4:
			System.out.println("Stampa dell'elenco studenti in corso...");
			for(Studente stu  : studenti)
			{
				System.out.println("<<NOME STUDENTE>> -- " +  stu.getNome());
				System.out.println("<<COGNOME STUDENTE>> -- " +  stu.getCognome());
				System.out.println("<<ANNO DI NASCITA>> -- " +  stu.getAnno());
				System.out.println("<<CLASSE>> -- " +  stu.getSezione() + stu.getClasse());
				System.out.println("<<MATRICOLA>> -- " +  stu.getMatricola());
				System.out.println("<<CERTIFICATO MEDICO>> -- Rilasciato il " +  stu.getAnnoCertificato() + " dal Dott./ssa " + stu.getMedico());
				System.out.println("---------------------------------------------------------------------");
			}
			break;
		case 5:
			System.out.println("Stampa dell'elenco docenti in corso...");
			for(Docente doc  : docenti)
			{
				System.out.println("<<NOME DOCENTE>> -- " +  doc.getNome());
				System.out.println("<<COGNOME DOCENTE>> -- " +  doc.getCognome());
				System.out.println("<<ANNO DI NASCITA>> -- " +  doc.getAnno());
				System.out.println("<<MATERIA INSEGNATA>> -- " +  doc.getMateria());
				System.out.println("---------------------------------------------------------------------");
			}
			break;
		case 6:
			System.out.println("Stampa dell'elenco dei soci del club pallavolo in corso...");
			for(Socio soc  : soci)
			{
				System.out.println("<<NOME SOCIO>> -- " +  soc.getNome());
				System.out.println("<<COGNOME SOCIO>> -- " +  soc.getCognome());
				System.out.println("<<CERTIFICATO MEDICO>> -- Rilasciato il " +  soc.getAnnoCertificato() + " dal Dott./ssa " + soc.getMedico());
				System.out.println("---------------------------------------------------------------------");
			}
			break;
		case 7:
			System.out.println("Grazie per aver utilizzato il nostro gestionale!");
			torna = false;
			break;
		default:
			System.out.println("Input inserito non valido!");
			break;
		}
		}while(torna);
		inputTesto.close();
		inputNumeri.close();
		System.exit(0);
	}

}
