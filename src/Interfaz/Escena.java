package Interfaz;

import Geometrías.Camara;
import Geometrías.Cuerpos.Cubo;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;

import java.awt.*;
import java.util.ArrayList;

public class Escena {

    private final ArrayList<Geometria> listaGeometrias = new ArrayList<>();
    private final Camara camara;

    Escena(){
        this.camara = new Camara(0,0,0);
        Cubo cubo = new Cubo(new Punto(0,0,10), 1.0);
        Cubo cubo2 = new Cubo(new Punto(0,2,10),0.5);

        listaGeometrias.add(cubo);
        listaGeometrias.add(cubo2);
    }

    public void pintate(Graphics2D g2d){
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).proyectate(camara);
        }

        for(int i = 0; i < listaGeometrias.size(); i++){
         listaGeometrias.get(i).pintate(g2d);
        }
    }

    public void muevete(Vector v){
        this.camara.muevete(v);
    }

    public void rota(Vector v) {
       this.camara.rota(v);
    }

    public void reinicia() {
        this.camara.reinicia();
    }
}
