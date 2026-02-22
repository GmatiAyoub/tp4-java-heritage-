package serieheritage;

public final class Cube extends Brique {
    private static int nb = 0;
    
    public Cube(double cote, Point3D p) {
        super( cote, cote, cote, p);
        nb++;
    }
    
    public void NombreInstances() {
        System.out.println("nbr d instance cree est "+nb);
    }
    
    public String toString() {
        return "Cube c est un "+super.toString();
    }
    public double calculerSurface() {
    	return super.calculerSurface();
    }
    public double calculerVolume() {
    	return super.calculerVolume();
    }
}