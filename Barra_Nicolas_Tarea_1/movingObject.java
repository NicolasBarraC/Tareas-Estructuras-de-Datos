public class movingObject {

    //ATRIBUTOS
    int oid;
    private Nodo cabeza;
    private Nodo cola;

    //CONSTRUCTOR
    public movingObject(int oid) {
        cabeza = null;
        cola = null;
        this.oid = oid;
    }

    //METODO ESTAVACIA
    public boolean estaVacia() {
        return this.cabeza == null;
    }

    //METODO INSERTAR
    public void insertar(int tiempo, Coordenada coord) {
        Nodo nuevo = new Nodo(coord, tiempo, null, null);
        //Y si la lista está vacía?
        if (estaVacia()) {
            cabeza = nuevo;
            cola = cabeza;
            //agregar al principio
        } else if (tiempo <= cabeza.tiempo) {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
            //agregar al final
        } else if (tiempo >= cola.tiempo) {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        } else {
            //agregar en medio
            Nodo actual = cabeza;
            while (actual.tiempo < tiempo) {
                actual = actual.siguiente;
            }
//me encuentro en el nodo requerido
            actual.anterior.siguiente = nuevo;
            nuevo.siguiente = actual;
            nuevo.anterior = actual.anterior;
            actual.anterior = nuevo;

        }
    }

    //METODO ELIMINAR
    public void eliminar(int tiempo, Coordenada coord) {
        //Y si la lista está vacía?
        if (estaVacia()) {
            System.out.println("Lista vacía nada que eliminar");
            return;
        }
        Nodo actual = cabeza;
        while (actual != null && actual.tiempo != tiempo) {
            actual = actual.siguiente;
        }
        if (actual == null) {
            System.out.println("Elemento no encontrado");
            return;
        }
        //estoy en donde actual es igual a tiempo

        //si actual es igual a la cabeza
        if (actual == cabeza) {
            //actual es igual a el siguiente de actual
            actual = actual.siguiente;
            //cabeza pasaria a ser actual nuevo
            cabeza = actual;
            //si la cabeza es nula entoneces la cosa es nula es un
            //lista vacia
            if (cabeza == null) {
                cola = null;
                return;
            }
            //cabeza anterior que es actual nuevo que fue actual siguiente
            // pasaria a ser nulo
            //se desvincula de su pasado head
            cabeza.anterior = null;
            return;
        }
        if(actual == cola) {
            actual = actual.anterior;
            cola = actual;
            cola.siguiente = null;
            return;
        }
//si no esta ni en la cola ni en la cabeza entonces esta al medio
        actual.anterior.siguiente = actual.siguiente;
        actual.siguiente.anterior = actual.anterior;
    }

    //METODO DISTANCIA
    public float distancia() {
        // Si esta vacía o hay un solo elemento se retorna 0
        if (estaVacia() || cabeza == cola) {
            return 0;
        }

        Nodo actual = cabeza;
        float distanciaTotal = 0;

        while (actual.siguiente != null) {

            float aux = (float) Math.sqrt(Math.pow((actual.c.x - actual.siguiente.c.x), 2) +
                    Math.pow((actual.c.y - actual.siguiente.c.y), 2));

            distanciaTotal = distanciaTotal + aux;

            // Avanzamos al siguiente nodo
            actual = actual.siguiente;
        }

        // Al final del ciclo, retornamos la suma de todos los tramos
        return distanciaTotal;
    }

    //METODO INTERSECTAN
    public boolean intersectan(movingObject otraTrayectoria) {
        // Si alguna de las trayectorias no tiene segmentos osea es un punto
        // o esta vacío no puede intersectar con nada
        if (this.estaVacia() || this.cabeza == this.cola ||
                otraTrayectoria == null || otraTrayectoria.estaVacia() || otraTrayectoria.cabeza == otraTrayectoria.cola) {
            return false;
        }

        Nodo actual1 = this.cabeza;

        // recorro la lista de mi clase
        while (actual1.siguiente != null) {
            Coordenada p1 = actual1.c;
            Coordenada q1 = actual1.siguiente.c;
            //asigno la coordenada p1 y q1 dentro del while en cada iteracion se guarda la coordenada  actual y la siguiente de mi trayectoria

            Nodo actual2 = otraTrayectoria.cabeza;
            //quiero recorrer la segunda trayectoria
            while (actual2.siguiente != null) {
                Coordenada p2 = actual2.c;
                Coordenada q2 = actual2.siguiente.c;
        //lo mismo pero con la segunda trayectoria

                // Verificamos si el segmento (p1, q1) choca con el segmento (p2, q2)
                if (segmentosIntersectan(p1, q1, p2, q2)) {
                    //si intersectan entonces true
                    return true;
                }

                // avanzamos al siguiente nodo de actual2
                actual2 = actual2.siguiente;
            }
            // Avanzamos al siguiente nodo de actual 1
            actual1 = actual1.siguiente;
        }

        // Si no encontro entonces es false
        return false;
    }

    //METODO SEGMENTOS INTERSECTAN
    private boolean segmentosIntersectan(Coordenada p1, Coordenada q1, Coordenada p2, Coordenada q2) {
        int o1 = orientacion(p1, q1, p2);
        //tengo la orientacion desde p1 apuntando a q1 hacia p2 si este es a la derecha y q2 a la izquierda es evidente
        //que debe existir una recta que pase por estos dos puntos
        int o2 = orientacion(p1, q1, q2);
        //p1 apuntando a q1 hacia q2
        int o3 = orientacion(p2, q2, p1);
        int o4 = orientacion(p2, q2, q1);
        if (o1 != o2 && o3 != o4) {
            return true;
        }
        return false;
    }

    //METODO ORIENTACION
    //orientacion calcula la orientacion con las pendientes de 3 puntos
    private int orientacion(Coordenada p, Coordenada q, Coordenada r) {
        float val = (q.y - p.y) * (r.x - q.x) - (q.x - p.x) * (r.y - q.y);

        if (val == 0) return 0;  // Son colineales
        if (val > 0) {
            return 1; // Sentido Horario
        } else {
            return -1; // Sentido Antihorario
        }
    }

    //METODO INTERSECTA RANGE ST
    public boolean intersectaRangeST(Coordenada esquina1, Coordenada esquina2, int t1, int t2) {
        // Si no hay trayectoria para evaluar o es solo un punto, retornamos falso
        if (estaVacia() || cabeza == cola) {
            return false;
        }

        //calculamos el minimo y maximo debido a que necesitamos asegurar cuáles son los límites absolutos del
        // rectángulo (la pared izquierda, la derecha, el piso y el techo), sin importar en qué orden o
        // dirección el usuario haya ingresado las dos esquinas opuestas. Por ejemplo si ingresa la esquina
        //derecha primero y luego la izquierda con esto aseguramos que se siga un orden a la hora de definir las
        //esquinas del rectángulo
        int minX = Math.min(esquina1.x, esquina2.x);
        int maxX = Math.max(esquina1.x, esquina2.x);
        int minY = Math.min(esquina1.y, esquina2.y);
        int maxY = Math.max(esquina1.y, esquina2.y);

        // Definimos las 4 esquinas del rectángulo
        Coordenada superiorIzq = new Coordenada(minX, maxY);
        Coordenada superiorDer = new Coordenada(maxX, maxY);
        Coordenada inferiorIzq = new Coordenada(minX, minY);
        Coordenada inferiorDer = new Coordenada(maxX, minY);

        Nodo actual = cabeza;

        // Recorremos la trayectoria segmento por segmento
        while (actual.siguiente != null) {
            Nodo nodo1 = actual;
            Nodo nodo2 = actual.siguiente;

            //si el nodo1.tiempo ie actual.tiempo es menor o igual que t2 osea que pasa antes que t2 y el nodo2.tiempo
            //ie actual siguiente es mayor que t1 osea pasa mas allá de t1 podemos decir que este rectángulo se pasa por
            //t1 y t2 osea tenemos el parametro tiempo cubierto, pero ojo nos falta la parte espacial

            if (nodo1.tiempo <= t2 && nodo2.tiempo >= t1) {

                // Llamamos a la funcion puntoEnRectangulo
                // usamos || debido a que no necesitas quetodo el segmento de la trayectoria esté dentro de rectángulo
                // con que al menos uno de los 2 extremos haya estado en el interior del rectangulo podemos decir que
                // si cruzó por este.
                if (puntoSeEncuentraEnRectangulo(nodo1.c, minX, maxX, minY, maxY) ||
                        puntoSeEncuentraEnRectangulo(nodo2.c, minX, maxX, minY, maxY)) {
                    return true;
                }

                //Llamamos al metodo segmentosIntersectan que usa el metodo orientacion para saber si intersecta con alguno
                //de los lados de mi rectangulo si es asi entonces retornamos true, si paso por el rectangulo.
                // Pared Superior
                //esquina superior izquierda esquina superior derecha si se cumple es por que el segmento paso por el lado superior del rectangulo
                if (segmentosIntersectan(nodo1.c, nodo2.c, superiorIzq, superiorDer)) return true;
                // Pared Inferior
                if (segmentosIntersectan(nodo1.c, nodo2.c, inferiorIzq, inferiorDer)) return true;
                // Pared Izquierda
                if (segmentosIntersectan(nodo1.c, nodo2.c, superiorIzq, inferiorIzq)) return true;
                // Pared Derecha
                if (segmentosIntersectan(nodo1.c, nodo2.c, superiorDer, inferiorDer)) return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    //METODO PUNTO SE ENCUENTRA EN RECTANGULO
    //Dada una coordenada p vemos si esta coordenada se encuentar entre los limites de minX maxX minY maxY si se encuentra
    //Dentro de los limites entonces retornamos true, parte espacial abordada
    private boolean puntoSeEncuentraEnRectangulo(Coordenada p, float minX, float maxX, float minY, float maxY) {
        return (p.x >= minX && p.x <= maxX && p.y >= minY && p.y <= maxY);
    }

    //METODO EXTRA IMPRIMIR
    public void imprimir() {
        if (estaVacia()) {
            System.out.println("La lista está vacía");
            return;
        }

        Nodo actual = cabeza;
        System.out.print("Tiempos y Coordenadas:\n");

        while (actual != null) {
            System.out.print("[t:" + actual.tiempo + "]");
            System.out.print("Coord:x:"+actual.c.x+",y:"+actual.c.y);
            if (actual.siguiente != null) {
                System.out.print(" <-> ");
            }
            actual = actual.siguiente;
        }
        System.out.println();
    }
}




