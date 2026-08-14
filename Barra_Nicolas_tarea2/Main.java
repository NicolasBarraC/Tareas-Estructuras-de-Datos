//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Integrantes: Nicolas Ignacio Barra Celedon");
        AVLK arbolprueba = new AVLK();

        int[] valoresAInsertar = {50, 30, 70, 20, 40, 60, 80, 35};

        System.out.println("Insertando elementos");
        for (int i = 0; i < valoresAInsertar.length; i++) {
            int valor = valoresAInsertar[i];
            arbolprueba.insertar(valor);
            System.out.println(valor + " ");
        }


        System.out.println("La forma del arbol queda de la siguiente manera:");
        arbolprueba.imprimirDibujo();
        System.out.println("Las alturas y pesos del arbol son (antes de eliminar)");
        arbolprueba.imprimirAlturasYPesos();


        System.out.println("Buscando iesimo");
        for (int k = 1; k <= valoresAInsertar.length; k++) {
            int resultado = arbolprueba.iesimo(k);
            System.out.println("El " + k + " elemento más pequeño es: " + resultado);
        }

        System.out.println("Agregando un par de valores");
        arbolprueba.insertar(40);
        arbolprueba.insertar(45);
        System.out.println("El arbol queda de la forma:");
        arbolprueba.imprimirDibujo();
        System.out.println("Los valores de peso y altura son:");
        arbolprueba.imprimirAlturasYPesos();

        System.out.println("Eliminando el valor 30 y el 80");
        arbolprueba.eliminar(30);
        arbolprueba.eliminar(80);
        System.out.println("El arbol queda de la forma:");
        arbolprueba.imprimirDibujo();
        System.out.println("Las alturas y pesos del arbol son (despues de eliminar)");
        arbolprueba.imprimirAlturasYPesos();

        System.out.println("PRUEBA: VERIFICANDO EXISTENCIA DE VALORES");
        System.out.println("Existe el 20?"+ arbolprueba.buscar(20));
        System.out.println("Existe el 30?"+ arbolprueba.buscar(30));
        System.out.println("Existe el 15?"+ arbolprueba.buscar(15));
        System.out.println("Existe el 60?"+ arbolprueba.buscar(60));

        System.out.println("Eliminando el valor 50 (la raiz)");
        arbolprueba.eliminar(50);
        System.out.println("El arbol queda de la forma:");
        arbolprueba.imprimirDibujo();
        System.out.println("El peso y la altura actualizado despues de la eliminacion queda de la forma:");
        arbolprueba.imprimirAlturasYPesos();

        System.out.println("Prueba de iesimo fuera de rango");
        arbolprueba.iesimo(100);
    }
}
