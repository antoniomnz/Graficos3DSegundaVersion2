package Geometrías;

import Geometrías.Cuerpos.Cuerpo;

public class Camara extends Punto{

    private Vector vVertical, vHorizontal, vProfundidad;

    public Camara(double x, double y, double z) {
        super(x, y, z);

        this.vHorizontal = new Vector(1,0,0);
        this.vVertical = new Vector(0,1,0);
        this.vProfundidad = new Vector(0,0,1);
    }

    public void rota(double[] angulos){
        gira(angulos, this);
    }

    public void rota(Vector v){
        rota(new double[]{v.x(), v.y(), v.z()});
    }

    @Override // Sobrescritura
    public void gira(double angulos[], Punto centroGiro){
        // Cambiar espacio coordenado
        vHorizontal.rota(angulos);
        vVertical.rota(angulos);
        vProfundidad.rota(angulos);
    }

    public double[] proyecta(Vector vector) {
        double compHoriz = Vector.productoPunto(vector, this.vHorizontal);
        double compVert = Vector.productoPunto(vector, this.vHorizontal);
        double compProf = Vector.productoPunto(vector, this.vHorizontal);

        return new double[]{compHoriz, compVert, compProf};
    }

    public void reinicia() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.vHorizontal = new Vector(1,0,0);
        this.vVertical = new Vector(0,1,0);
        this.vProfundidad = new Vector(0,0,1);
    }
}
