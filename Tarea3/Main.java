/*
INTEGRANTES
NICOLÁS IGNACIO GONZÁLEZ CANALES
NICOLÁS IGNACIO BARRA CELEDÓN
 */

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in)
            .useDelimiter("[\\t\\n]+");

    static GrafoCiudades GC;

    public static void main(String[] args){
        iniciarGrafo();
    }

    //--------------- MÉTODOS PRINCIPALES-------------------------
    private  static void iniciarGrafo(){
        int tInicial;

        System.out.println("""
                   ___________________________
                 /  _________________________ \\
                 | |Menú de creación de grafo| |
                 | |_________________________| |
                 \\____________________________/
                 """);

        tInicial = validaEntrada(
                "Ingrese un tamaño inicial [0 para cargar datos de prueba]: ",
                new int[]{0, Integer.MAX_VALUE}
        );

        if(tInicial > 0){
            System.out.println("Grafo iniciado con tamaño: " + tInicial);
            GC = new GrafoCiudades(tInicial);
            menu();
        } else {
            GC = new GrafoCiudades();
            test();
        }
    }

    private static void menu(){
        int opcion = 0;

        while(opcion != 7){
            System.out.print("""
                   \n
                   -------------- MENÚ --------------
                   1. Agregar una ciudad
                   2. Crear una conexion
                   3. Ver la mejor ruta a una ciudad
                   4. Listar ciudades GATE
                   5. Listar ciudades
                   6. Mostrar grafo de ciudades
                   
                   7. Salir       x_x
                   
                   """);

            opcion = validaEntrada(
                    "Ingrese su opción: ",
                    new int[]{1,7}
            );

            switch(opcion){
                case 1 -> crearNuevaCiudad();
                case 2 -> crearConexion();
                case 3 -> mostrarRutaCorta();
                case 4 -> listarCiudadesGate();
                case 5 -> listarCiudades();
                case 6 -> mostrarGrafo();
                case 7 -> System.out.println("Saliendo...");
            }
        }
    }

    private static void crearNuevaCiudad(){
        System.out.print("""
                
                --------------------------
                AGREGANDO UNA NUEVA CIUDAD
                --------------------------
                Ingrese un nombre:\s""");
        String nombre = sc.next();
        int resultado = GC.crearCiudad(nombre);

        if(resultado != -1){
            System.out.println("Ciudad creada con éxito || ID: " + resultado);
        } else {
            System.out.println("La ciudad ya existe");
        }
    }

    private static void crearConexion(){
        System.out.print("""
                
                ----------------------
                CREANDO NUEVA CONEXIÓN
                ----------------------
                1. Crear mediante ID's
                2. Crear mediante nombres
                \t\t\t\touo
                """);
        int respuesta = validaEntrada(
                "Respuesta: ",
                new int[]{1,2}
        );

        System.out.println();
        byte resultado = 0;

        if(respuesta == 1){
            int idA = validaEntrada(
                    "ID Ciudad de origen: ",
                    new int[]{0, Integer.MAX_VALUE}
            );
            int idB = validaEntrada(
                    "ID Ciudad de destino: ",
                    new int[]{0, Integer.MAX_VALUE}
            );
            int costo = validaEntrada(
                    "Distancia entre las ciudades: ",
                    new int[]{0, Integer.MAX_VALUE}
            );

            resultado = GC.crearConexion(idA, idB, costo);
        }
        else {
            System.out.print("Nombre de la ciudad de origen: ");
            String nombreA = sc.next();
            System.out.print("Nombre de la ciudad de destino: ");
            String nombreB = sc.next();
            int costo = validaEntrada(
                    "Distancia entre las ciudades: ",
                    new int[]{0, Integer.MAX_VALUE}
            );

            resultado = GC.crearConexion(nombreA, nombreB, costo);
        }

        System.out.println();
        switch(resultado){
            case -1 -> {
                System.out.println("ERROR: No se encontró la ciudad de origen.");
            }
            case -2 -> {
                System.out.println("ERROR: No se encontró la ciudad de destino.");
            }
            case -3 -> {
                System.out.println("""
                            Ya existe una conexión entre las dos ciudades.
                            -> Se ACTUALIZÓ el valor de la ruta.
                            """);
            }
            case -4 -> {
                System.out.println("ERROR: El destino y el origen no pueden ser iguales.");
            }
            case 1 -> {
                System.out.println("Conexión creada con éxito.");
            }

            default -> {
                System.out.println("No se ejecutó bien el código...");
            }
        }
    }

    private static void mostrarRutaCorta(){
        System.out.print("""
                
                ------------------------
                BUSCAR LA RUTA MÁS CORTA
                ------------------------
                1. Buscar por nombres
                2. Buscar por IDs
                \t\t\t\tÒwÔ
                """);
        int respuesta = validaEntrada(
                "Respuesta: ",
                new int[]{1,2}
        );
        System.out.println();
        String[] resultado;

        if(respuesta == 1){
            System.out.print("Ingrese nombre de la ciudad de origen: ");
            String nomA = sc.next();
            System.out.print("Ingrese nombre de la ciudad de destino: ");
            String nomB = sc.next();

            resultado = GC.menorDistanciaNombre(nomA, nomB);
        } else {
            int idA = validaEntrada(
                    "ID Ciudad de origen: ",
                    new int[]{0, Integer.MAX_VALUE}
            );
            int idB = validaEntrada(
                    "ID Ciudad de destino: ",
                    new int[]{0, Integer.MAX_VALUE}
            );

            resultado = GC.menorDistanciaId(idA, idB);
        }

        if(resultado.length == 0){
            System.out.println("NO SE ENCONTRÓ UNA RUTA VÁLIDA ENTRE LAS CIUDADES");
        } else {
            System.out.printf("""
                    Distancia mínima de la ruta: %s km
                    %s
                    """, resultado[0], resultado[1]);
        }
    }

    private static void listarCiudadesGate(){
        System.out.print("""
                
                -----------------
                CIUDADES GATE UwU
                -----------------
                """);
        int k = validaEntrada(
                "Ingrese su top de ciudades gate: ",
                new int[]{0, Integer.MAX_VALUE}
        );

        String[][] resultado = GC.ciudadesGate(k);


        if(resultado.length == 0){
            System.out.println("\nNO HAY SUFICIENTES CIUDADES PARA LISTAR u_u'...");
        } else {
            System.out.print("""
                
                _______________________________
                LISTADO DE CIUDADES GATE .n_o.|
                ---------------------------------------
                FRECUENCIA  |ID     | NOMBRE DE LA CIUDAD
                ---------------------------------------
                """);
            for(int i = 0; i < k; i++){
                System.out.printf(
                        "%s\t\t\t|%s  \t| %s\n",
                        resultado[0][i],
                        resultado[1][i],
                        resultado[2][i]
                );
            }
        }
    }

    private static void listarCiudades(){
        System.out.println("""
                
                _______________________
                LISTADO DE CIUDADES .-.|
                ----------------------------------------
                ID  | Nombre
                ----------------------------------------""");
        String[] ciudades = GC.getCiudades();

        for(int i = 0; i < ciudades.length && ciudades[i] != null; i++){
            System.out.printf("%d\t| %s\n", i, ciudades[i]);
        }
    }

    private static void mostrarGrafo(){
        String grafo = GC.imprimirConexiones();

        System.out.printf("""
                -------------
                \tGRAFO
                -------------
                -------------
                %s""", grafo);
    }
    //------------------------MÉTODOS AUXILIARES----------------------
    private static int validaEntrada(String mensaje, int[] rango){
        int opcion = Integer.MIN_VALUE;

        while(opcion < rango[0] || opcion > rango[1]){
            try{
                System.out.print(mensaje);
                opcion = sc.nextInt();

                if (opcion < rango[0] || opcion > rango[1]) {
                    System.out.println("\nERROR: Ingrese una opción válida.\n");
                }
            } catch (Exception e) {
                System.out.println("\nERROR: Por favor, ingrese una entrada válida\n");
                sc.next();
            }
        }
        return opcion;
    }

    private static void test(){
        //CREANDO CIUDADES
        GC.crearCiudad("Chillán");
        GC.crearCiudad("Linares");
        GC.crearCiudad("Concepción");
        GC.crearCiudad("Talca");
        GC.crearCiudad("Santiago");
        GC.crearCiudad("Rancagua");
        GC.crearCiudad("Puerto Montt");

        //CREANDO CONEXIONES
        GC.crearConexion("Chillán", "Concepción", 98);
        GC.crearConexion("Chillán", "Linares", 102);
        GC.crearConexion("Chillán", "Talca", 151);
        GC.crearConexion("Concepción", "Chillán", 98);
        GC.crearConexion("Concepción", "Linares", 198);
        GC.crearConexion("Concepción", "Puerto Montt", 646);
        GC.crearConexion("Concepción", "Santiago", 502);
        GC.crearConexion("Concepción", "Talca", 247);
        GC.crearConexion("Linares", "Chillán", 102);
        GC.crearConexion("Linares", "Talca", 51);
        GC.crearConexion("Puerto Montt", "Concepción", 646);
        GC.crearConexion("Rancagua", "Santiago", 88);
        GC.crearConexion("Rancagua", "Talca", 171);
        GC.crearConexion("Santiago", "Concepción", 502);
        GC.crearConexion("Santiago", "Rancagua", 88);
        GC.crearConexion("Talca", "Chillán", 151);
        GC.crearConexion("Talca", "Rancagua", 171);

        System.out.println("""
                ------------------------------
                ¡¡¡DATOS DE PRUEBA CARGADOS!!!
                ------------------------------
                """);

        mostrarGrafo();
        menu();
    }
}
