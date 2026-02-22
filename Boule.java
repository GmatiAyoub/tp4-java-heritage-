package serieheritage;

public class Boule extends Forme {
    private double rayon;
    
    public Boule(double rayon, Point3D p1) {
        super(p1);
        this.rayon = rayon;
    }
    
    public double calculerSurface() {
        return 4 * Math.PI * rayon * rayon;
    }
    
    public double calculerVolume() {
        return (4 * Math.PI * rayon * rayon * rayon) / 3;
    }
    
    public boolean equals(Boule b1) {
        if (b1 == null) return false;
        return CG.Egal(b1.CG) && this.rayon == b1.rayon;
    }
	public String toString() {
        return "Centre de gravite : " + CG.toString() + "\n" +
               "Rayon : " + rayon;
    }
}