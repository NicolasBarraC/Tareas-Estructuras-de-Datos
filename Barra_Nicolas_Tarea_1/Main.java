import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("INTEGRANTES: NICOLAS IGNACIO BARRA CELEDÓN\n");

System.out.println("INICIANDO PRUEBAS\n");

movingObject objeto1 = new movingObject(1);

// Coordenadas de prueba
Coordenada c1 = new Coordenada(0, 0);
Coordenada c2 = new Coordenada(3, 4);
Coordenada c3 = new Coordenada(6, 8);
Coordenada c4 = new Coordenada(10, 10);

// PROBANDO INSERCIÓN
        System.out.println("PROBANDO INSERCIÓN");
        System.out.println("insertar tiempo 15 coord 10,10 insertar tiempo 2 coord 0,0 insertar tiempo 10 coord 6,8 insertar tiempo 5 coord 3,4 ");
        objeto1.insertar(15, c4);
        objeto1.insertar(2, c1);
        objeto1.insertar(10, c3);
        objeto1.insertar(5, c2);

        objeto1.imprimir();
        System.out.println();

        //Probamos el metodo distancia
            System.out.println("PROBANDO DISTANCIA");
        System.out.println(objeto1.distancia()+"\n");

        //PROBANDO ELIMINAR
            System.out.println("PROBANDO ELIMINAR");

            System.out.println("Estado actual de la lista:");
            objeto1.imprimir();

            System.out.println("\nEliminando un nodo en el MEDIO, tiempo 10");
            objeto1.eliminar(10, c3);
            objeto1.imprimir();

            System.out.println("\nEliminando la CABEZA");
            objeto1.eliminar(2, c1);
            objeto1.imprimir();

            System.out.println("\nEliminando la COLA");
            objeto1.eliminar(15, c4);
            objeto1.imprimir();

            System.out.println("\nIntentando eliminar un elemento INEXISTENTE");
            objeto1.eliminar(99, new Coordenada(0,0));

            System.out.println("\nEliminando el ÚLTIMO elemento restante");
            objeto1.eliminar(5, c2);
            objeto1.imprimir(); // Aquí debería no imprimir nada o indicar que está vacía

            System.out.println("\nIntentando eliminar de una LISTA VACÍA:");
            objeto1.eliminar(5, c2);
            System.out.println();

            //PROBANDO INTERSECTAN
            System.out.println("PROBANDO INTERSECTAN");

            movingObject objeto2 = new movingObject(2);
            objeto2.insertar(1, new Coordenada(0, 10));
            objeto2.insertar(2, new Coordenada(10, 0)); // Diagonal de (0,0) a (10,10)

            movingObject objeto3= new movingObject(3);
            objeto3.insertar(1, new Coordenada(0, 0));
            objeto3.insertar(2, new Coordenada(10, 10));  // Diagonal de (0,10) a (10,0)
        System.out.println("objeto2");
            objeto2.imprimir();
        System.out.println("objeto3");
            objeto3.imprimir();
            System.out.println("Intersecta o no");
            if (objeto2.intersectan(objeto3)) {
                    System.out.println("Intersecta");
            } else {
                    System.out.println("No intersecta");
            }
            movingObject objeto4 = new movingObject(4);
            objeto4.insertar(1, new Coordenada(0, 5));
            objeto4.insertar(2, new Coordenada(10, 5)); // Línea horizontal en Y=5

            movingObject objeto5 = new movingObject(5);
            objeto5.insertar(1, new Coordenada(0, 8));
            objeto5.insertar(2, new Coordenada(10, 8)); // Línea horizontal en Y=8
            System.out.println();
        System.out.println("objeto4");
            objeto4.imprimir();
        System.out.println("objeto5");
            objeto5.imprimir();
            System.out.println("Intersecta o no");
            if (objeto4.intersectan(objeto5)) {
                    System.out.println("Intersecta");
            } else {
                    System.out.println("No intersecta");
            }
        System.out.println();
            //PROBANDO INTERSECTAN RANGE ST

        Coordenada esquina1 = new Coordenada(2, 2); // Inferior izquierda
        Coordenada esquina2 = new Coordenada(8, 8); // Superior derecha
        System.out.println("Rectangulo creado con esquinas 2,2 y 8,8");
        int tiempoBusquedaInicio = 10;
        int tiempoBusquedaFin = 20;
        System.out.println("rango de tiempo es de 10 a 20");
        movingObject objeto6= new movingObject(6);
        objeto6.insertar(5, new Coordenada(0, 0));   // Empieza lejos y temprano
        objeto6.insertar(15, new Coordenada(5, 5));  // A las 15 hrs entra exactamente al centro de la zona
        System.out.println("objeto6");
        objeto6.imprimir();
        boolean resultado1 = objeto6.intersectaRangeST(esquina1, esquina2, tiempoBusquedaInicio, tiempoBusquedaFin);
        System.out.println("Intersecta objeto6 con rectangulo?");
        System.out.println(resultado1);

        movingObject objeto7 = new movingObject(7);
        objeto7.insertar(25, new Coordenada(4, 4));  // Está justo en el medio de la zona
        objeto7.insertar(30, new Coordenada(6, 6));  // Se mueve dentro de la zona
        System.out.println("objeto7");
        objeto7.imprimir();
        boolean resultado2 = objeto7.intersectaRangeST(esquina1, esquina2, tiempoBusquedaInicio, tiempoBusquedaFin);
        System.out.println("Intersecta objeto7 con rectangulo?");
        System.out.println(resultado2);

        movingObject objeto8 = new movingObject(8);
        objeto8.insertar(12, new Coordenada(0, 5));
        objeto8.insertar(18, new Coordenada(10, 5));
        System.out.println("Objeto8");
        objeto8.imprimir();
        boolean resultado3 = objeto8.intersectaRangeST(esquina1, esquina2, tiempoBusquedaInicio, tiempoBusquedaFin);
        System.out.println("Intersecta objeto8 con rectangulo?");
        System.out.println(resultado3);


        System.out.println("\nFIN DE LAS PRUEBAS");
}}
