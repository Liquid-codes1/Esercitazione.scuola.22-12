package dic21;

import java.util.Scanner;

public abstract class Persona 
{
	Scanner inputTesto = new Scanner(System.in);
	Scanner inputNum = new Scanner(System.in);
	
	
	public Persona(String nome, String cognome, int anno)
	{
		setNome(nome);
		setCognome(cognome);
		setAnno(anno);
	}
	
	
	private String nome;
	private String cognome;
	
	
	public Persona() {}
	
	
	public void setNome(String nome)
	{
		boolean ripeti = true;
		
		do
		{
			if(nome.length() < 1 || nome.length() > 12)
			{
				System.out.println("Nome inserito non valido. Si prega di attenersi alle indicazioni fornite!");
				System.out.println("Inserire il nome (lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri): ");
				nome = inputTesto.nextLine();
			}else
			{
				this.nome = nome;
				ripeti = false;
			}
		}while(ripeti);
	}
	
	
	public String getNome()
	{
		return nome;
	}
	
	
	public void setCognome(String cognome)
	{
		boolean ripeti = true;
		
		do
		{
			if(cognome.length() < 1 || cognome.length() > 12)
			{
				System.out.println("Cognome inserito non valido. Si prega di attenersi alle indicazioni fornite!");
				System.out.println("Inserire il cognome (lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri): ");
				cognome = inputTesto.nextLine();
			}else
			{
				this.cognome = cognome;
				ripeti = false;
			}
		}while(ripeti);
	}
	
	
	public String getCognome()
	{
		return cognome;
	}
	
	
		
	public abstract void setAnno(int anno); //metodo astratto, implementazione delegata alle sottoclassi
	
	public abstract int getAnno();
}
