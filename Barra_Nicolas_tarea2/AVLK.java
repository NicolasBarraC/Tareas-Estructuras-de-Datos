class NodoAVLK {
    //atributos de mi nodoAVLK
    int valor;
    int altura;
    int peso;
    NodoAVLK izquierdo;
    NodoAVLK derecho;

    public NodoAVLK(int valor) {
        //constructor de mi nodoAVLK
        this.valor = valor;
        this.altura = 0; // Nodo hoja: su altura es 0
        this.peso = 1;   // Nodo hoja: su peso es 1
        this.izquierdo = null;
        this.derecho = null;
    }
}

public class AVLK {
    //atributos de mi clase ALVK es un nodoAVLK "raiz" valor de raiz es null por defecto
    private NodoAVLK raiz;

    //int getaltura retorna la altura del nodo si es nulo es -1 ya que nodo hoja vale 0
    private int getAltura(NodoAVLK nodo) {
        if (nodo == null) {
            return -1;
        } else {
            return nodo.altura;
        }
    }
    //analogo a getaltura
    private int getPeso(NodoAVLK nodo) {
        if (nodo == null) {
            return 0;
        } else {
            return nodo.peso;
        }
    }
    //calcula el balance restando las alturas del nodo izquierdo y del derecho
    private int getBalance(NodoAVLK nodo) {
        if (nodo == null) {
            return 0;
        } else {
            return getAltura(nodo.izquierdo) - getAltura(nodo.derecho);
        }
    }
    //recalcula la altura y el peso del "nodo", es util cuando se hacen inserciones y eliminaciones para actualizar los
    //valores de los nodos que se "movieron"
    private void recalculador(NodoAVLK nodo) {
        if (nodo != null) {
            nodo.altura = 1 + Math.max(getAltura(nodo.izquierdo), getAltura(nodo.derecho));
            nodo.peso = 1 + getPeso(nodo.izquierdo) + getPeso(nodo.derecho);
        }
        //si es nulo no recalcula nada (void)
    }

    private NodoAVLK rotacionDerecha(NodoAVLK aux) {
        //util para cumplir condicion de ser AVL es decir un arbol balanceado
        NodoAVLK y = aux.izquierdo;
        NodoAVLK x = y.derecho;

        y.derecho = aux;
        aux.izquierdo = x;

        recalculador(aux);
        recalculador(y);
        // por que no recalculamos x
        //ya que lo único que cambió para x fue su padre, si x tuviera hijos, seguirían siendo exactamente los mismos.
        //no como aux e y que los hijos de estos cambiaron
        /*
        EJEMPLO DE ROTACION A LA DERECHA
      [aux]                                [y]
       /                                  /   \
     [y]               ------->         [D]   [aux]
    /   \                                     /
  [D]   [x]                                 [x]
        */
        return y;
    }

    private NodoAVLK rotacionIzquierda(NodoAVLK aux) {
        //analogo a rotacionderecha
        NodoAVLK x = aux.derecho;
        NodoAVLK y = x.izquierdo;

        x.izquierdo = aux;
        aux.derecho = y;

        recalculador(aux);
        recalculador(x);

        return x;
    }


    public void insertar(int valor) {
        //insertar llama al NodoAVLK insertarRec el cual inserta el valor deseado en la raiz, bajando por sus ramas
        //si es menor izq o si es mayor der o no insertando nada si es igual el valor a uno ya que existe
        raiz = insertarRec(raiz, valor);
    }

    private NodoAVLK insertarRec(NodoAVLK nodo, int valor) {
        //insertar recursivamente el "valor" en el "nodo"
        if (nodo == null) {
            //si nodo se nulo creamos el nodo con el valor que se ingresa a la funcion
            return new NodoAVLK(valor);
        }else { //si nodo es distinto de nulo entonces
            if (valor < nodo.valor) {
                //si el valor que quiero insertar en la raiz es menor que el valor que ya tiene mi "nodo" entonces viajo
                //hacia la izquierda y llamo recursivamente a la funcion inicial, notar que si fuera null el nodo.izquierdo
                //se crearia uno nuevo ya que se cumpliria la primera condicion
                nodo.izquierdo = insertarRec(nodo.izquierdo, valor);

            } else if (valor > nodo.valor) {
                //analogo
                nodo.derecho = insertarRec(nodo.derecho, valor);
            } else {
                //si no es mayor ni  menor ie es igual entonces retorno el nodo ie retorno el nodo que ingrese,
                //sin cambios
                return nodo;
            }
        }

        //recalculo el valor de  peso y de altura del nodo SI ES QUE el valor es < nodo.valor o si es que
        //valor > nodo.valor ya que estas dos lineas no tiene return ie pasan hacia abajo siguiendo con el codigo
        //por cada nodo que cumpla la condicion se actualiza
        recalculador(nodo);

        int balance = getBalance(nodo);

        //caso izquierda - izquierda
        if (balance > 1 && valor < nodo.izquierdo.valor) {
            //si el balance es mayor a 1 ie esta cargado a la izquierda roto hacia la derecha SIMPLE debido a que el
            //valor es menor al nodo.izquierdo.valor ie el nuevo nodo se fue a la izquierda del hijo izquierdo.
            return rotacionDerecha(nodo);
        }
        //caso derecha - derecha
        if (balance < -1 && valor > nodo.derecho.valor) {
            //analogo
            return rotacionIzquierda(nodo);
        }
        //caso izquierda - derecha
        if (balance > 1 && valor > nodo.izquierdo.valor) {
            // si el balance es mayor a 1 es decir esta cargado a la izquierda PERO su valor es mayor que el nodo.izquierdo
            //.valor es decir se fue a la derecha del nodo izquierdo tengo caso zig/zag en donde cumple condicion de rotacion
            //izquierda derecha
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }
        //caso derecha - izquierda
        if (balance < -1 && valor < nodo.derecho.valor) {
            //analogo
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
        //retorno el nodo modificado con sus respectivas rotaciones y con las variables peso y altura modificadas
    }

    private NodoAVLK getValorMinimo(NodoAVLK nodo) {
        //util para saber cual es el valor minimo de un nodo considerando que los menores siempre estan a la izquierda
        //en un abb o avl o avlk
        NodoAVLK actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    public void eliminar(int valor) {
        //metodo eliminar llama al metodo recursivo eliminarRec con el"nodo" raiz y el "valor" que se quiere eliminar
        raiz = eliminarRec(raiz, valor);
    }

    private NodoAVLK eliminarRec(NodoAVLK nodo, int valor) {
        if (nodo == null) {
            //si  no hay nodo retorno null
            return null;
        }
//si es que hay nodo entonces
        if (valor < nodo.valor) {
            //si el valor es menor que el valor del nodo entonces viajo hacia la izquierda
            nodo.izquierdo = eliminarRec(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            //analogo
            nodo.derecho = eliminarRec(nodo.derecho, valor);
        } else {
            //si el valor es igual al valor del nodo entonces estoy en el lugar que queria estar
            if (nodo.izquierdo == null || nodo.derecho == null) {
                //si es un nodo hoja o tiene un hijo ya sea izq o derecho entonces guardo una variable temp temporal
                NodoAVLK temp;
                //asigno dependiendo cuál de los dos hijos es el que existe
                if (nodo.izquierdo != null) {
                    temp = nodo.izquierdo; // si el izquierdo existe, lo guardamos
                } else {
                    temp = nodo.derecho;   // si no, guardamos el derecho
                }
                if (temp == null) {
                    // No tiene hijos elimino el nodo y asigno null para eliminar este nodo que contiene el valor de que
                    // le entregue a la funcion
                    nodo = null;
                } else {
                    // Tiene un solo hijo, asigno nodo a temp  para saltarme (eliminar) el valor del nodo que ahora vale temp
                    nodo = temp;
                }
            } else {
                //si tiene 2 hijos entonces
                NodoAVLK temp = getValorMinimo(nodo.derecho);
                //asigno a temp el menor valor del nodo derecho que cumple que si lo ponemos en el valor del nodo
                //se mantiene la regla del árbol (seguirá siendo mayor que toda la rama izquierda y menor que el resto de la derecha)
                nodo.valor = temp.valor;
                nodo.derecho = eliminarRec(nodo.derecho, temp.valor);
                //esta linea es necesaria para borrar el nodo original del sucesor en la rama
                //derecha, eliminando así el valor duplicado que acabamos de copiar hacia el padre.
                //ahora tenemos que ir a la rama derecha y borrar el nodo original que quedó vacío y duplicado abajo
            }
        }
        if (nodo == null) {
            //comprobacion de seguridad no podemos recalcular ni balancear algo nulo
            return null;
        }
        //al igual que en insertar recalculamos el nodo y hacemos las respectivas rotaciones
        //notar que ahora cambia por 0 los valores que se comparan
        recalculador(nodo);

        int balance = getBalance(nodo);

        if (balance > 1 && getBalance(nodo.izquierdo) >= 0) {
            //si esta balanceado hacia la  izquierda y el nodo izquierdo va hacia la izquierda o tiene hermano entonces
            //rotacion simple a la derecha caso  izquierda  izquierda
            return rotacionDerecha(nodo);
        }
        if (balance > 1 && getBalance(nodo.izquierdo) < 0) {
            //zig zag, tenemos que esta cargado del lado izquierdo y el nodo izquierdo b a hacia la derecha entonces
            //tenemos zigzag ie rotacion doble
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }
        if (balance < -1 && getBalance(nodo.derecho) <= 0) {
            return rotacionIzquierda(nodo);
        }
        if (balance < -1 && getBalance(nodo.derecho) > 0) {
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    public boolean buscar(int valor) {
        //buscar llama a buscar recursivo desde la raiz y con el "valor" que se quiere encontrar
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(NodoAVLK nodo, int valor) {
        //si nodo es nulo retornamos false
        if (nodo == null) {
            return false;
        }
        if (valor == nodo.valor) {
            //si el valor es igual al valor del nodo lo encontramos retornamos true
            return true;
        }

        if (valor < nodo.valor) {
            //si el valor es menor que el nodo valor recorremos hacia la izquierda recursivamente
            return buscarRec(nodo.izquierdo, valor);
        } else {
            //analogo
            return buscarRec(nodo.derecho, valor);
        }
    }


    public int iesimo(int k) {
        //asignamos resultado al resultado de buscar iesimorecursivo de raiz y el int k, osea el k menor elemento
        NodoAVLK resultado = iesimoRec(raiz, k);
        if (resultado != null) {
            //si el resultado es distinto de nulo retornamos el valor de resultado
            return resultado.valor;
        } else {
            //si es nulo es por que esta fuera del rango y retornamos -1 para representar esta condicion
            System.out.println("Fuera de rango");
            return -1;
        }
    }

    private NodoAVLK iesimoRec(NodoAVLK nodo, int k) {
        //si el nodo es nulo retornamos nulo
        if (nodo == null) return null;
        //asignamos una variable pesoIzquierdo como el peso del nodo izquierdo
        int pesoIzquierdo = getPeso(nodo.izquierdo);
        //asignamos una variable posicionraiz como el peso del nodo izquierdo +1
        int posicionRaiz = pesoIzquierdo + 1;
/*pesoIzquierdo, nodos totales de la rama izquierda, siempre los valores de la izquierda son menores,
 este numero te dice exactamente cuantos nodos menores que el "nodo" raiz abran. posicionRaiz, Si hay 3 números más
 pequeños que al raiz la raiz sera el 4to número más pequeño*/
        if (k == posicionRaiz) {
            return nodo;
            //si k es igual a la posicionraiz retorno el "nodo" raiz
        } else if (k < posicionRaiz) {
            return iesimoRec(nodo.izquierdo, k);
            //voy hacia la izquierda recursivamente
        } else {
            // Voy hacia la derecha recursivamente. Restamos posicionRaiz a k porque
            // estamos descartando todos los elementos menores e igual a la raíz actual
            return iesimoRec(nodo.derecho, k - posicionRaiz);
        }
    }

    //METODO EXTRA para visualizar el arbol ALVK
    public void imprimirDibujo() {
        System.out.println("ESTRUCTURA DEL ÁRBOL AVL");
        if (raiz == null) {
            System.out.println("El árbol está vacío");
            return;
        }
        System.out.println(raiz.valor);
        imprimirDibujoRec(raiz.izquierdo, "", true);
        imprimirDibujoRec(raiz.derecho, "", false);

    }

    private void imprimirDibujoRec(NodoAVLK nodo, String prefijo, boolean esIzquierdo) {
        if (nodo != null) {
            String nuevoPrefijo;

            if (esIzquierdo) {
                System.out.println(prefijo + "├── " + nodo.valor);
                nuevoPrefijo = prefijo + "│   ";
            } else {
                System.out.println(prefijo + "└── " + nodo.valor);
                nuevoPrefijo = prefijo + "    ";
            }
            imprimirDibujoRec(nodo.izquierdo, nuevoPrefijo, true);
            imprimirDibujoRec(nodo.derecho, nuevoPrefijo, false);
        }
    }
    //Metodo EXTRA para comprobar si se actualizaron bien las alturas y los pesos de los nodos
    public void imprimirAlturasYPesos() {
        System.out.println("ALTURAS Y PESOS DEL ÁRBOL");
        if (raiz == null) {
            System.out.println("El árbol está vacio");
            return;
        }
        imprimirAlturasYPesosRec(raiz);
    }
    private void imprimirAlturasYPesosRec(NodoAVLK nodo) {
        if (nodo != null) {
            imprimirAlturasYPesosRec(nodo.izquierdo);
            System.out.println("Nodo: " + nodo.valor +
                    " | Altura: " + nodo.altura +
                    " | Peso: " + nodo.peso);
            imprimirAlturasYPesosRec(nodo.derecho);
        }
    }
}