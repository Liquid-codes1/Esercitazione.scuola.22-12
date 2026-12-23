package dic21;

public class Studente extends Persona implements Certificato
{
	public Studente(String nome, String cognome, int anno, int classe, char sezione, String matricola, int annoCertificato, String medico)
	{
		super(nome, cognome); 
		setAnno(anno);
		setClasse(classe);
		setSezione(sezione);
	}
	
	
	
	private int classe;
	private char sezione;
	private int anno;
	private static int contatore;
	private String matricola;
	private int annoCertificato;
	private String medico;
	
	public Studente() {}
	
	public void setClasse(int classe)
	{
		boolean ripeti = true;
		
		do
		{
			if(classe<=0 || classe>5)
			{
				System.out.println("Classe inserita non valida. Si prega di attenersi alle indicazioni fornite!");
				System.out.println("Inserire la classe (dalla classe 1 alla classe 5): ");
				classe = inputNum.nextInt();
			}else
			{
				this.classe = classe;
				ripeti = false;
			}
		}while (ripeti);
	}
	
	
	public int getClasse()
	{
		return classe;
	}
	
	
	public void setSezione(char sezione)
	{
		boolean ripeti = true;
		
		do
		{
			switch(sezione)
			{
			case 'A':
			case 'B':
			case 'C':
			case 'D':
				this.sezione = sezione;
				ripeti = false;
				break;
			default: 
				System.out.println("Sezione inserita non valida, si prega di attenersi alle indicazioni fornite!");
				System.out.println("Inserire la sezione (le sezioni valide vanno dalla A alla D): ");
				sezione = inputTesto.nextLine().toUpperCase().charAt(0);
			}
		}while (ripeti);
		
	}
	
	
	public char getSezione()
	{
		return sezione;
	}
	
	
	@Override
	public boolean setAnno(int anno)
	{
		
		if(anno < 2014 || anno > 2021)
		{
			System.out.println("Anno inserito non valido. Inserimento dello studente annullato!");
			System.out.println("");
			return false;
		}else
		{
			this.anno = anno;
			return true;
		}
	}
	
	
	public int getAnno()
	{
		return anno;
	}
	
	
	
	
	public void setMatricola()
	{
		contatore++;
		int primeDue = getAnno() % 100;
		char s = getSezione();
		String centrale;
			if(contatore < 10)
			{
				centrale = "" + "00" + contatore;
			}else if (contatore>=10 && contatore<100)
			{
				centrale = "" + "0" + contatore;
			}else
			{
				centrale = "" + contatore; 
			}
			matricola = "" + primeDue + centrale + s;
	}
	
	
	public String getMatricola()
	{
		return matricola;
	}
	
	@Override
	public void setAnnoCertificato(int annoCertificato) 
	{
		boolean ripeti = true;
		
		do
		{
			if(annoCertificato < 2024 || annoCertificato > 2026)
			{
				System.out.println("Anno del certificato non valido. Si prega di immettere la data aggiornata.");
				System.out.println("Inserire la data del certificato medico (non più vecchio di 2 anni, siamo nel 2026): ");
				annoCertificato = inputNum.nextInt();
			}else
			{
				this.annoCertificato = annoCertificato;
				ripeti = false;
			}
		}while(ripeti);
		
	}

	@Override
	public int getAnnoCertificato() 
	{
		return annoCertificato;
	}

	@Override
	public void setMedico(String medico) 
	{
		boolean ripeti = true;
		
		do
		{
			if(medico.length() < 1 || medico.length() > 12)
			{
				System.out.println("Cognome del medico inserito non valido. Si prega di attenersi alle indicazioni fornite!");
				System.out.println("Inserire il cognome del medico refertante (lunghezza minima di 2 caratteri, lunghezza massima di 12 caratteri): ");
				medico = inputTesto.nextLine();
			}else
			{
				this.medico = medico;
				ripeti = false;
			}
		}while(ripeti);
		
	}

	@Override
	public String getMedico() 
	{
		return medico;
	}
	
}
