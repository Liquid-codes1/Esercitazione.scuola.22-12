package dic21;

public class Studente extends Persona
{
	public Studente(String nome, String cognome, int anno)
	{
		super(nome, cognome); 
		setAnno(anno);
		setClasse(classe);
		setSezione(sezione);
	}
	
	
	
	private int classe;
	private char sezione;
	private int anno;
	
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
	public void setAnno(int anno)
	{
		
		if(anno < 2014 || anno > 2021)
		{
			System.out.println("Anno inserito non valido. Inserimento dello studente annullato!");
			System.out.println("");
			return;
		}else
		{
			this.anno = anno;
		}
	}
	
	
	public int getAnno()
	{
		return anno;
	}
	
	
	
	public void certificato()
	{
		
	}
	
}
