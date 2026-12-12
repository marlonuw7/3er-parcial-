/**
 * Nodo de un árbol binario.
 * Cada nodo guarda un dato y dos referencias: hijo izquierdo e hijo derecho.
 * Tema 4.1 Árboles - Estructura de Datos (ISC, TecNM)
 */


/**
 * Aplicación de árboles binarios: árbol de expresión aritmética.
 * Hojas = operandos, nodos internos = operadores.
 * Ejemplo: ((1 + 2) * (3 - 4))
 * 
 *          *
 *        /   \
 *       +     -
 *      / \   / \
 *     1   2 3   4
 * 
 * Tema 4.1.3 Aplicaciones
 */
public class ArbolExpresion {

    static class NodoExp {
        String valor;
        NodoExp izq, der;

        NodoExp(String valor, NodoExp izq, NodoExp der) {
            this.valor = valor;
            this.izq = izq;
            this.der = der;
        }

        NodoExp(String valor) {
            this(valor, null, null);
        }
    }

    private final NodoExp raiz;

    public ArbolExpresion(NodoExp raiz) {
        this.raiz = raiz;
    }

    // Evaluar = recorrido en POSTORDEN: primero los hijos, luego el operador
    public double evaluar() {
        return evaluar(raiz);
    }

    private double evaluar(NodoExp n) {
        if (n.izq == null && n.der == null) {
            // hoja: es un número
            return Double.parseDouble(n.valor);
        }
        double a = evaluar(n.izq);
        double b = evaluar(n.der);
        switch (n.valor) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return a / b;
            default:  throw new IllegalArgumentException(n.valor);
        }
    }

    // Notación prefija (polaca) = preorden
    public String prefija() {
        StringBuilder sb = new StringBuilder();
        prefija(raiz, sb);
        return sb.toString().trim();
    }

    private void prefija(NodoExp n, StringBuilder sb) {
        if (n == null) return;
        sb.append(n.valor).append(' ');
        prefija(n.izq, sb);
        prefija(n.der, sb);
    }

    // Notación infija = inorden (con paréntesis para conservar la precedencia)
    public String infija() {
        return infija(raiz);
    }

    private String infija(NodoExp n) {
        if (n.izq == null && n.der == null) return n.valor;
        return "(" + infija(n.izq) + " " + n.valor + " " + infija(n.der) + ")";
    }

    // Notación postfija (polaca inversa) = postorden
    public String postfija() {
        StringBuilder sb = new StringBuilder();
        postfija(raiz, sb);
        return sb.toString().trim();
    }

    private void postfija(NodoExp n, StringBuilder sb) {
        if (n == null) return;
        postfija(n.izq, sb);
        postfija(n.der, sb);
        sb.append(n.valor).append(' ');
    }

    // Construye el árbol del ejemplo ((1 + 2) * (3 - 4))
    public static ArbolExpresion ejemplo() {
        NodoExp suma = new NodoExp("+", new NodoExp("1"), new NodoExp("2"));
        NodoExp resta = new NodoExp("-", new NodoExp("3"), new NodoExp("4"));
        return new ArbolExpresion(new NodoExp("*", suma, resta));
    }
}
