package serieheritage;

public class Point3D {
	protected double X;
	protected double Y;
	protected double Z;
	
	public Point3D(double X,double Y,double Z) {
		this.X=X;
		this.Y=Y;
		this.Z=Z;
	}
	public void bouger(double x,double y,double z) {
		this.X=x;
		this.Y=y;
		this.Z=z;
	}
	public boolean Egal(Point3D point2) {
		return this.X==point2.X && this.Y==point2.Y && this.Z==point2.Z ;
	}
	
	public String toString() {
		return ("[poind 3d X="+X+",Y="+Y+",Z="+Z+"]");
	}
	
	
	
}
