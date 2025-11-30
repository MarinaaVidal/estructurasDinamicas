package estructurasDinamicas;

public class Node {
	
	int value; // lo que almacena cada nodo
	Node next; // cada nodo sabe qué nodo tiene detrás porque se van a almacenar en una lista enlazada!
	Node prev; // para el caso de la lista doblemente enlazada. 
	
	public Node(int value) {
		this.value=value;
	}
	
	public int getValue() {
		return value;
	}
	public void setValue(int value) {
		this.value = value;
	}
	public Node getNext() {
		return next;
	}
	public void setNext(Node next) {
		this.next = next;
	}

	public Node getPrev() {
		return prev;
	}

	public void setPrev(Node prev) {
		this.prev = prev;
	}
	
	

}
