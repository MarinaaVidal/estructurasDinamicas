package estructurasDinamicas;

public class Pruebas {
	
	public static void main (String args[]) {
	
	Node nodo1 = new Node(8);
	Node nodo2 = new Node(9);
	

	
	MiLinkedList lista = new MiLinkedList ();
   
	lista.add(nodo1);
	lista.add(nodo2);
	lista.add(19);
	lista.addFirst(4);
	System.out.println(lista.contains(8));
	System.out.println(lista.contains(25));
	System.out.println(lista.get(3).getValue());
	lista.printList();
	
	}
	
	
}
