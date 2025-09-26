package tp11;


public class Point {
	
		private String nom;
		private int ab;
		private int ord;
		public Point(String nom) {
			this.nom=nom;
		}
		public Point(int ab,int ord) {
			this.ab=ab;
			this.ord=ord;
		}
		public Point(String nom,int ab,int ord) {
			this.ab=ab;
			this.ord=ord;
			this.nom=nom;
		}
		public void affiche() {
			System .out.println(nom+"("+ab+","+ord+")");
		}
		public void TranslHoriz (int x) {
			this.ab=x;
		}
		void TranslVert (int y) {
			this.ord+=y;
		}
		void Translation (int x, int y) {
			this.ab+=x;
			this.ord+=y;
			
		}
		public boolean Coincide (Point p) {
			if(this.ab==p.ab && this.ord==p.ord) {
				return true;
			}
			return false;
		}
		public String getNom() {
			return nom;
		}
		public int getAbscisse() {
			return ab;
			
		}
		public int getOrdonnées() {
			return ord;
		}
		void setNom(String ch) {
			this.nom=ch;
		}
		void setAbscisse(int a) {
			this.ab=a;
		}
		 public void setOrdonnee(int a) {
		        this.ord = a;
	}
	}
	class Test_Point
	{
	/*public static void main (String [] args)
	{
	Point p1;
	p1 = new Point (3, 5);
	Point p2 = new Point ("a");
	Point p3 = new Point ("b", 3,5);
	System.out.println("\n ---------------------------\n");
	System.out.println("les points créés sont :");
	p1.affiche ();
	p2.affiche ();
	p3.affiche ();
	System.out.println("\n ---------------------------\n");
	if (p1.Coincide(p3) == true)
	System.out.println("Les 2 points p1 et p3 coïncident");
	else
	System.out.println("Les 2 points ne coïncident pas");
	System.out.println("\n ---------------------------\n");
	System.out.println("translation des point ");
	p1.TranslHoriz (4);
	p2.TranslVert (3);
	p3.Translation (5,2);
	p1.affiche ();
	p2.affiche ();
	p3.affiche ();
	System.out.println("\n ---------------------------\n");
	System.out.println("modification des attributs des points") ;
	p1.setNom("SRI21");
	//p2.setAbscisse(25);
	p3.setOrdonnee(50);
	p1.affiche ();
	p2.affiche ();
	p3.affiche ();
	System.out.println("\n ---------------------------\n");
	System.out.println("utilisation des méthodes get");
	String x=p1.getNom();
	int y=p1.getAbscisse();
	int z=p1.getOrdonnées();
	System.out.println(" le nom du point p1 est : " + x);
	System.out.println(" son abscisse est : " + y);
	System.out.println(" son ordonnée est : " + z);
	}*/
	}
