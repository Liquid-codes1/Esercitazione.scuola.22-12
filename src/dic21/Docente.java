package dic21;

public class Docente extends Persona
{
	public Docente(String nome, String cognome, int anno, String materia)
	{
		super(nome, cognome);
		setAnno(anno);
		setMateria(materia);
	}
	
	
	
	private String materia;
	private int anno;
	
	public Docente() {}
	
	public void setMateria(String materia)
	{
		boolean ripeti = true;
		
		do
		{
		switch(materia)
		{
		case "1":
			this.materia = "Scienze";
			ripeti = false;
			break;
		case "2":
			this.materia = "Italiano";
			ripeti = false;
			break;
		case "3":
			this.materia = "Matematica";
			ripeti = false;
			break;
		case "4":
			this.materia = "Storia";
			ripeti = false;
			break;
		case "5":
			this.materia = "Geografia";
			ripeti = false;
			break;
		case "6":
			this.materia = "Inglese";
			ripeti = false;
			break;
		case "7":
			this.materia = "Arte";
			ripeti = false;
			break;
		case "8":
			this.materia = "Religione";
			ripeti = false;
			break;
		case "9":
			this.materia = "Educazione Fisica";
			ripeti = false; 
			break;
		default:
			System.out.println("Materia inserita non valida, si prega di attenersi alle indicazioni fornite!");
			System.out.println("Inserire la materia da abbinare al/la docente (Inserire l'intero corrispondente: 1 = Scienze, 2 = Italiano, 3 = Matematica, 4 = Storia, 5 = Geografia, 6 = Inglese, 7 = Arte, 8 = Religione, 9 = Educazione Fisica): ");
			materia = inputTesto.nextLine();
		}
		}while(ripeti);
	}
	
	
	public String getMateria()
	{
		return materia;
	}
	
	
	
	
	@Override
	
	public boolean setAnno(int anno)
	{
		
			if(anno > 1996 || anno < 1966)
			{
				System.out.println("Anno di nascita inserito non valido. Inserimento del docente annullato!");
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
}
