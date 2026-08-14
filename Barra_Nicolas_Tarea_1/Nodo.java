public class Nodo {
    Coordenada c;
    int tiempo;
    Nodo anterior;
    Nodo siguiente;

    public Nodo(Coordenada c, int t, Nodo a, Nodo s){
        this.c=c;
        this.tiempo=t;
        this.anterior=a;
        this.siguiente=s;
    }
}
