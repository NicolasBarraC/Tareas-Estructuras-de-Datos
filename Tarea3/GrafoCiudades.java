/*
INTEGRANTES
NICOLÁS IGNACIO GONZÁLEZ CANALES
NICOLÁS IGNACIO BARRA CELEDÓN
 */

import java.util.Arrays;

public class GrafoCiudades {
    private static class Nodo{
        int id, costo;
        Nodo siguiente = null;

        Nodo(int id, int costo){
            this.id = id;
            this.costo = costo;
        }
    }

    private Nodo[] conexiones;
    private String[] ciudades;
    private int size = 0;

    GrafoCiudades(int n){
        conexiones = new Nodo[n];
        ciudades = new String[n];
    }
    //Se instancian los arreglos físicamente en la memoria
    GrafoCiudades(){
        conexiones = new Nodo[1];
        ciudades = new String[1];
    }

    //----------------- MÉTODOS PÚBLICOS -----------------
    public int crearCiudad(String nombre){
        if(buscarPorNombre(nombre) != -1) {
            return -1;
        }
        //Se duplica capacidad dinamicamente
        if(isFull()) duplicateCapacity();

        ciudades[size] = nombre;
        return  size++;
    }

    //-1: no existe A. -2: No existe B. -3: Existe conexión. 1: creado con éxito
    public byte crearConexion(String ciudadA, String ciudadB, int costo){
        int idA = buscarPorNombre(ciudadA);
        int idB = buscarPorNombre(ciudadB);

        if(idA == -1) return -1;
        else if(idB == -1) return -2;
        else if(existeConexion(idA, idB)){
            actualizarPeso(idA, idB, costo);
            return -3;
        }
        else if(idA == idB){return -4;}

        Nodo AtoB = new Nodo(idB, costo);

        if(conexiones[idA] != null){
            AtoB.siguiente = conexiones[idA];
        }
        conexiones[idA] = AtoB;

        return 1;
    }

    public byte crearConexion(int idA, int idB, int costo){
        if(fueraDeRango(idA)) return -1;
        else if(fueraDeRango(idB)) return -2;
        else if(existeConexion(idA, idB)){
            actualizarPeso(idA, idB, costo);
            return -3;
        }
        else if(idA == idB){return -4;}

        Nodo AtoB = new Nodo(idB, costo);

        if(conexiones[idA] != null){
            AtoB.siguiente = conexiones[idA];
        }
        conexiones[idA] = AtoB;

        return 1;
    }

    public String[] menorDistanciaNombre(String nomOrigen, String nomDestino){
        int idOrigen = buscarPorNombre(nomOrigen);
        int idDestino = buscarPorNombre(nomDestino);

        if(idOrigen == -1 || idDestino == -1) return new String[0];

        int[][] resultado = dijkstra(idOrigen, idDestino);
        int[] rutas = resultado[1];

        if(rutas[idDestino] == -1 && idOrigen != idDestino){
            return new String[0];
        }

        Nodo head = extraerRutas(idDestino, rutas);

        return new String[]{
                String.valueOf(resultado[0][idDestino]),
                imprimirRuta(head, true)
        };
    }

    public String[] menorDistanciaId(int origen, int destino){
        int[][] resultado = dijkstra(origen, destino);
        int[] rutas = resultado[1];

        if (rutas[destino] == -1 && origen != destino) {
            return new String[0];
        }

        Nodo head = extraerRutas(destino, rutas);

        return new String[]{
                String.valueOf(resultado[0][destino]),
                imprimirRuta(head, false)
        };
    }

    public String[][] ciudadesGate(int k){
        if(fueraDeRango(k - 1)){
            return new String[0][0];
        }

        //Un coqueto arreglo de frecuencias
        int[] frecuencias = new int[size];

        for(int origen = 0; origen < size; origen++){
            int[][] resultado = dijkstra(origen, -1);
            int[] rutas = resultado[1];

            for (int destino = 0; destino < size; destino++){
                if(destino != origen && rutas[destino] != -1){
                    int intermedio = rutas[destino];

                    while(intermedio != origen && intermedio != -1){
                        frecuencias[intermedio]++;
                        intermedio = rutas[intermedio];
                    }
                }
            }
        }
        String[][] topK = new String[3][k];

        for(int i = 0; i < k; i++){
            int valorMax = -1;
            int idMaxF = -1;

            for(int j = 0; j < size; j++){
                if(frecuencias[j] > valorMax){
                    valorMax = frecuencias[j];
                    idMaxF = j;
                }
            }

            //debo guardar: frecuencia, id, ciudad
            //Para guardar toda esta info, podría usar una matriz...
            topK[0][i] = String.valueOf(valorMax);
            topK[1][i] = String.valueOf(idMaxF);
            topK[2][i] = ciudades[idMaxF];

            frecuencias[idMaxF] = -1; //"ya recogido"
        }
        return topK;
    }

    public String[] getCiudades(){
        return ciudades;
    }
    public String imprimirConexiones(){
        StringBuilder sb = new StringBuilder();

       for(int i = 0; i < size; i++){
           sb.append('[').append(ciudades[i]).append('|').append(i).append(']'); //[ciudad|i]

           Nodo actual = conexiones[i];
           while(actual != null){
               sb.append("-->")
                       .append('[')
                       .append(actual.id)
                       .append('|')
                       .append(ciudades[actual.id])
                       .append('|')
                       .append(actual.costo)
                       .append(']');
               actual = actual.siguiente;
           }
          if(i + 1 != size) sb.append("\n|\n");
       }
       return sb.toString();
    }
    //----------------- MÉTODOS PRIVADOS -----------------
    private boolean isFull(){return size == ciudades.length;}
    private boolean fueraDeRango(int i){
        return i < 0 || i >= size;
    }

    private void duplicateCapacity(){
        int newLength = ciudades.length * 2;
        ciudades = Arrays.copyOf(ciudades, newLength);
        conexiones = Arrays.copyOf(conexiones, newLength);
    }
    private int buscarPorNombre(String nombre){
        for(int i = 0; i < size; i++){
            if(ciudades[i].equalsIgnoreCase(nombre)){
                return i;
            }
        }
        return -1;
    }

    private String imprimirRuta(Nodo head, boolean nombres){
        StringBuilder sb = new StringBuilder();
        Nodo temp = head;

        while(temp != null){
            if(nombres) sb.append(ciudades[temp.id]);
            else sb.append(temp.id);

            //Un pequeño vistazo al futuro para que
            //no se cree una flecha hacia la nada xd
            if(temp.siguiente != null){
                sb.append(" -> ");
            }
            temp = temp.siguiente;
        }

        return sb.toString();
    }

    private boolean existeConexion(int u, int v){
        return buscarNodoEnConexion(u, v) != null;
    }
    private Nodo buscarNodoEnConexion(int u, int v){
        Nodo actual = conexiones[u];

        while(actual != null){
            if(actual.id == v) return actual;
            actual = actual.siguiente;
        }
        return null;
    }

    private void actualizarPeso(int u, int v, int nuevoCosto){
        Nodo AtoB = buscarNodoEnConexion(u, v);

        if(AtoB == null) return;
        AtoB.costo = nuevoCosto;
    }

    private Nodo extraerRutas(int actual, int[] rutas){
        Nodo head = null;

        while(actual != -1){
            Nodo agregar = new Nodo(actual, -1);
            if (head != null) {
                agregar.siguiente = head;
            }
            head = agregar;

            actual = rutas[actual];
        }

        return head;
    }

    private int[][] dijkstra(int A, int B) {
        boolean[] S = new boolean[size];
        int[] D = new int[size];
        int[] rutas = new int[size];
        //fill lo que hace es asignar como si fuera un for un valor a cada elemento del arreglo
        Arrays.fill(D, Integer.MAX_VALUE);
        Arrays.fill(rutas, -1);

        D[A] = 0;

        for(int i = 0; i < size; i++){
            int min = Integer.MAX_VALUE;
            int w = -1;

            //Buscar el nodo no visitado con el menor costo acumulado en D
            for(int j = 0; j < D.length; j++){
                if(D[j] < min && !S[j]){
                    min = D[j];
                    w = j;
                }
            }

            //Si ya no se puede acceder a más nodos o
            //ya pillamos nuestro destino, entonces como dijo mi ex, terminamos.
            if(w == -1 || w == B) break;

            S[w] = true;

            //La parte de relajación ~-~
            Nodo actual = conexiones[w];
            while(actual != null){
                if(!S[actual.id]){
                    int nuevoCosto = D[w] + actual.costo;

                    // Si encontramos un camino más barato, actualizamos distancia y ruta
                    if(nuevoCosto < D[actual.id]){
                        D[actual.id] = nuevoCosto;

                        //Aplicamos la de Hansel y Gretel y guardamos un rastro
                        //de la ciudad con el menor costo definitivo alcanzado
                        //mmmm, migajas :v
                        rutas[actual.id] = w;

                    }
                }
                actual = actual.siguiente;
            }
        }

        //uno nunca sabe cuando se requerirá el costo minimo a cualquier nodo
        //o la ruta como tal, asi que RETORNAMOS AMBOS :v
        //HACK: Si necesitas menor costo a cualquier nodo, solo pones un destino B como -1.
        return new int[][]{
                D,
                rutas
        };
    }
}
