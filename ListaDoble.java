import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaDoble<T> implements Iterable<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamano;

    public boolean estaVacia() { return cabeza == null; }
    public int tamaño() { return tamano; }

    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        tamano++;
    }

    public void insertarFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamano++;
    }

    public void insertarEn(int pos, T datos) {
        if (pos < 0 || pos > tamano)
            throw new IndexOutOfBoundsException("Posición inválida: " + pos);
        if (pos == 0) { insertarInicio(datos); return; }
        if (pos == tamano) { insertarFinal(datos); return; }

        Nodo<T> siguiente = nodoEn(pos);
        Nodo<T> anterior = siguiente.anterior;
        Nodo<T> nuevo = new Nodo<>(datos);
        nuevo.anterior = anterior;
        nuevo.siguiente = siguiente;
        anterior.siguiente = nuevo;
        siguiente.anterior = nuevo;
        tamano++;
    }

    public T eliminarInicio() {
        if (estaVacia()) throw new NoSuchElementException("Lista vacía");
        return eliminarNodo(cabeza);
    }

    public T eliminarFinal() {
        if (estaVacia()) throw new NoSuchElementException("Lista vacía");
        return eliminarNodo(cola);
    }

    public boolean eliminar(T dato) {
        for (Nodo<T> n = cabeza; n != null; n = n.siguiente) {
            if (java.util.Objects.equals(n.dato, dato)) {
                eliminarNodo(n);
                return true;
            }
        }
        return false;
    }

    private T eliminarNodo(Nodo<T> n) {
        if (n.anterior != null) {
            n.anterior.siguiente = n.siguiente;
        } else {
            cabeza = n.siguiente;
        }

        if (n.siguiente != null) {
            n.siguiente.anterior = n.anterior;
        } else {
            cola = n.anterior;
        }

        T dato = n.dato;
        n.anterior = n.siguiente = null;
        tamano--;
        return dato;
    }

    public T obtener(int pos) {
        if (pos < 0 || pos >= tamano)
            throw new IndexOutOfBoundsException("Posición inválida");
        return nodoEn(pos).dato;
    }

    public int indice(T dato) {
        int i = 0;
        for (Nodo<T> n = cabeza; n != null; n = n.siguiente) {
            if (java.util.Objects.equals(n.dato, dato)) return i;
            i++;
        }
        return -1;
    }

    public boolean contiene(T dato) { return indice(dato) != -1; }

    public void invertir() {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            Nodo<T> siguiente = actual.siguiente;
            actual.siguiente = actual.anterior;
            actual.anterior = siguiente;
            actual = siguiente;
        }
        Nodo<T> temp = cabeza;
        cabeza = cola;
        cola = temp;
    }

    private Nodo<T> nodoEn(int pos) {
        Nodo<T> n;
        if (pos < tamano / 2) {
            n = cabeza;
            for (int i = 0; i < pos; i++)
                n = n.siguiente;
        } else {
            n = cola;
            for (int i = tamano - 1; i > pos; i--)
                n = n.anterior;
        }
        return n;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
    
    public Iterable<T> reserva() {
        return () -> new Iterator<T>() {
            private Nodo<T> actual = cola;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.dato;
                actual = actual.anterior;
                return dato;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("null");
        for (T dato : this) sb.append(" <-> ").append(dato);
        return sb.append(" <-> null").toString();
    }

    public String tosStringReversa() {
        StringBuilder sb = new StringBuilder("null");
        for (T dato : this.reserva()) sb.append(" <-> ").append(dato);
        return sb.append(" <-> null").toString();
    }

    public static void main(String[] args) {
        ListaDoble<Integer> lista = new ListaDoble<>();
        lista.insertarFinal(20);
        lista.insertarFinal(30);
        lista.insertarInicio(10);
        lista.insertarEn(2, 25);
        System.out.println(lista);
        System.out.println(lista.tosStringReversa());

        lista.eliminar(20);
        lista.eliminarFinal();
        System.out.println(lista);

        lista.invertir();
        System.out.println(lista);
        System.out.println(lista.indice(10));
        System.out.println(lista.contiene(99));
        System.out.println(lista.tamaño());

        lista.eliminarInicio();
        lista.eliminarFinal();
        System.out.println(lista.estaVacia());
        lista.insertarInicio(7);
        System.out.println(lista);

        ListaDoble<String> nombre = new ListaDoble<>();
        nombre.insertarFinal("ana");
        nombre.insertarFinal("luis");
        nombre.insertarFinal("marta");
        for (String s : nombre) {
            System.out.println();

            try {
                nombre.obtener(5);
            } catch (IndexOutOfBoundsException e) {
                System.out.println("No existe el indice");
            }
        }
    }
    
    static class Nodo<T> {
        T dato;
        Nodo<T> anterior;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
        }
    }
}