package estructurasDinamicas;

public class Nodo<T>{

	private T elemento;
	private Nodo <T> siguiente;
	
	public Nodo (T elemento, Nodo<T> siguiente){ // las pilas están enlazadas de manera que un elemento sabe cual es su siguiente!!
		this.elemento=elemento;
	}

	public T getElemento() {
		return elemento;
	}

	public void setElemento(T elemento) {
		this.elemento = elemento;
	}

	public Nodo<T> getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(Nodo<T> siguiente) {
		this.siguiente = siguiente;
	}
	
	
	
}
