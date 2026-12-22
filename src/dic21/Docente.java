package dic21;

public abstract class Docente extends Persona
{
	public Docente(String nome, String cognome, int anno)
	{
		super(nome, cognome, anno);
		setAnno(anno);
		setMateria(materia);
	}
	
	
	
	private String materia;
	private int anno;
	
	
	public void setMateria(String materia)
	{
		boolean ripeti = true;
		
		do
		{
		switch(materia)
		{
		case "Scienze":
		case "Italiano":
		case "Matematica":
		case "Geografia":
		case "Storia":
		case "Inglese":
		case "Religione":
		case "Educazione Fisica":
		case "Arte":
			this.materia = materia;
			ripeti = false; 
		default:
			System.out.println("Materia inserita non valida, si prega di attenersi alle indicazioni fornite!");
			System.out.println("Inserire la materia da abbinare al/la docente (Inserire una delle seguenti e rispettare la maiuscola: Scienze, Italiano, Matematica, Geografia, 								Storia, Inglese, Religione, Educazione Fisica, Arte): ");
			materia = inputTesto.nextLine();
		}
		}while(ripeti);
	}
	
	
	public String getMateria()
	{
		return materia;
	}
	
	
	
	
	@Override
	
	public void setAnno(int anno)
	{
		boolean ripeti = true;
		
		do
		{
			if(anno < 1996 || anno > 1966)
			{
				System.out.println("Anno di nascita inserito non valido. Inserimento del docente annullato!");
				System.out.println("");
			}else
			{
				this.anno = anno;
				ripeti = false;
			}
		}while(ripeti);
	}
	
	
	public int getAnno()
	{
		return anno;
	}
}
