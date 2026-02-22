package serieheritage;

public abstract class Forme {
	protected Point3D CG;
	
	public Forme(Point3D CG) {
		this.CG=CG;
	}
	
	public void bouger(double x,double y,double z) {
		CG.bouger(x,y,z);
	}
	
	public abstract double calculerSurface();
	public abstract double calculerVolume();
	
	public String toString() {
		return ("forme centre poind 3D  x:"+CG.X+"y :"+CG.Y+"z:"+CG.Z);
	}
	
	
	
	
}
