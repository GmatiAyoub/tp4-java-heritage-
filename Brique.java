package serieheritage;

public class Brique extends Forme{
	protected double largeur;
	protected double longueur;
	protected double hauteur;
	
	public Brique(double largeur,double longueur,double hauteur,Point3D CG) {
		super(CG);
		this.hauteur=hauteur;
		this.largeur=largeur;
		this.longueur=longueur;
	}
	
	public double calculerSurface() {
		return 2*(longueur*largeur+longueur*hauteur+largeur*hauteur);
	}
	
	public double calculerVolume() {
		return longueur*hauteur*largeur;
	}
	
	public String toString() {
		return ("brique centre de gravite: "+CG.toString()+				
				"largeur"+largeur
				+ "longueur"+ longueur
				+ "hauteur" + hauteur);
	}
	
	
}
