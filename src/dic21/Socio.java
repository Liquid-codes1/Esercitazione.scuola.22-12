package dic21;

public class Socio extends Persona implements Certificato
{
	public Socio(String nome, String cognome, int annoCertificato, String medico)
	{
		super(nome, cognome);
	}
	
	private int annoCertificato;
	private String medico;

	public Socio() {}
	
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

	@Override
	public boolean setAnno(int anno) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getAnno() {
		// TODO Auto-generated method stub
		return 0;
	}


}
