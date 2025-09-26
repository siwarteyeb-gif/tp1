package tp11;

public class Personne {
    private String nom;
    private String prenom;
    private int age;
    private String sexe;
    public Personne() {
        this.nom = "Ben ALI";
        this.prenom = "Med";
        this.age =30;
        this.sexe ="masculin";
    }
    public Personne(String nom, String prenom, int age, String sexe) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.sexe = sexe;
    }
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public String getSexe() {
        return sexe;
    }
    public void affiche() {
        System.out.println("le nom est: " + nom);
        System.out.println("prénom: " + prenom);
        System.out.println("Âge: " + age);
        System.out.println("sexe: " + sexe);
    }
    public boolean sameLastName(Personne p) {
    	if(this.nom.compareTo(p.getNom()) == 0) {
    		return true;
    	}
    	return false;
    }
    public Personne plusAgee(Personne p) {
        if (this.age > p.getAge()) {
            return this;
        } else if (p.getAge() > this.age) {
            return p;}
        return null;
    }  
    }
class DeuxPer{
	public static void main(String[] args) {
	Personne p1=new Personne();;
	Personne p2=new Personne("teyeb","amal",24,"f");
	System.out.println("persone1------------");
	p1.affiche();
	System.out.println("persone2------------");
	p2.affiche();
	System.out.println("\n Vérification du nom de famille ---");
	if (p1.sameLastName(p2)==true) {
		System.out.println("\n le deux personnes ont le meme nom de famille ");
	}
	else {
		System.out.println("\n le deux personnes n'ont le meme nom de famille ");
	}
	Personne perPlusage=p1.plusAgee(p2);
	if( perPlusage !=null) {
		System.out.println("persone le plus agé est:  "+perPlusage.getPrenom());
	
	
	
		
	}
}}
