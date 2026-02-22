package serieheritage;

public class execution {
    public static void main(String[] args) {
    	
        Point3D p1 = new Point3D(10, 4, 3);
        Point3D p2 = new Point3D(5, 2, 1);
        Point3D p3 = new Point3D(1, 1, 7);
        
        Brique b = new Brique(10.5, 14.3, 4.6, p1);
        System.out.println("BRIQUE************************************");
        System.out.println(b.toString());
        System.out.println("Surface: " + b.calculerSurface());
        System.out.println("Volume: " + b.calculerVolume());
        System.out.println();
        
        Cube c1 = new Cube(5,p2);
        Cube c2 = new Cube(3,p1);
        Cube c3 = new Cube(3,p3);
        
        System.out.println("CUBE1*************************");
        System.out.println(c1.toString());
        System.out.println("Surface: " + c1.calculerSurface());
        System.out.println("Volume: " + c1.calculerVolume());
        System.out.println();
        
        System.out.println("CUBE2***********************");
        System.out.println(c2.toString());
        System.out.println("Surface: " + c2.calculerSurface());
        System.out.println("Volume: " + c2.calculerVolume());
        System.out.println();
        
        System.out.println("CUBE3***********************");
        System.out.println(c3.toString());
        System.out.println("Surface: " + c3.calculerSurface());
        System.out.println("Volume: " + c3.calculerVolume());
        System.out.println();
        
        
        Boule boule1 = new Boule(2.5, p1);
        Boule boule2 = new Boule(2.5, p1);
        Boule boule3 = new Boule(3.0, p2);
        
        System.out.println("BOULE1 ***********************");
        System.out.println(boule1.toString());
        System.out.println("Surface: " + boule1.calculerSurface());
        System.out.println("Volume: " + boule1.calculerVolume());
        System.out.println();
        System.out.println("BOULE2 ***********************");
        System.out.println(boule2.toString());
        System.out.println("Surface: " + boule2.calculerSurface());
        System.out.println("Volume: " + boule2.calculerVolume());
        System.out.println();
        System.out.println("BOULE3 ***********************");
        System.out.println(boule3.toString());
        System.out.println("Surface: " + boule3.calculerSurface());
        System.out.println("volume: " + boule3.calculerVolume());
        System.out.println();

        
        System.out.println("galite:");
        System.out.println("boule1 egal boule2? " + boule1.equals(boule2));
        System.out.println("boule1 egal boule3? " + boule1.equals(boule3));
        System.out.println();
        
        System.out.println("bouger**********************");
        System.out.println("Point avant: " + p1);
        p1.bouger(100, 200, 300);
        System.out.println("Point après: " + p1);
        
        System.out.println("boule apres bouger " + boule1.toString());
    }
}