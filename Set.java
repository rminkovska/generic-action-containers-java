import java.util.Iterator;

public class Set<D> implements Entity<D, Set<D>>, java.lang.Iterable<D> {

    private final Node<D> head; //weil wir immer neues Set erstellen für jede Anderung, wir können es zu final setzten

    public Set(){
        this.head = null;
    }

    private Set(Node<D> head){
        this.head = head;
    }

    /**
     * Diese Methode fügt den Parameter als erstens Listeneintrag hinzu, wenn der Parameter noch nicht identisch vorkommt.
     *
     * NACHBEDINGUNG: Wenn d nicht identisch in this vorkommt, wird an erste Stelle addiert
     * NACHBEDINGUNG: Wenn d identisch in this vorkommt, nichts wird passieren
     * NACHBEDINGUNG: This bleibt unverändert und einem neuen Set wird als result zurückgibt, wenn d sollte addiert werden, in andere Fälle this wird zurückgibt
     *
     */
    @Override
    public Set<D> plus(D d) {
        java.util.Iterator<D> it = this.iterator();
        while (it.hasNext()) {
            D current = it.next();
            if (current == d){
                return this; //d wird nicht addiert, weil d identisch vorkommt
            }
        }

        //d wird addiert an erste Stelle, weil d kommt nicht als identisch vor
        return new Set<D>(new Node<D>(d, this.head));
    }

    /**
     * Diese Methode entfernt den Parameter aus der Liste, falls er identisch vorkommt.
     *
     * NACHBEDINGUNG: Wenn d nicht identisch in this vorkommt, wird nichts passieren
     * NACHBEDINGUNG: Wenn d identisch in this vorkommt, wird es gelöscht werden
     * NACHBEDINGUNG: This bleibt unverändert und einem neuen Set wird als result zurückgibt, welches d wird nicht inkludieren, in andere Fälle this wird zurückgibt
     *
     */
    @Override
    public Set<D> minus(D d) {

        boolean found = false;

        java.util.Iterator<D> it = this.iterator();
        while (it.hasNext()) {
            D current = it.next();
            if (current == d){
                //d wird gelöscht "werden" = neue Set ohne d zurückgibt
                found = true;
                break;
            }
        }

        if (!found){
            return this; //this wird zurückgibt, weil d kommt nicht als identisch vor
        }

        Node<D> newHead = null;
        Node<D> newTail = null;
        boolean alreadyRemoved = false;

        java.util.Iterator<D> it2 = this.iterator();
        while (it2.hasNext()) {
            D current = it2.next();
            if (current == d && !alreadyRemoved){
                alreadyRemoved = true;
                continue;
            }
            Node<D> nextNode = new Node<D>(current, null);
            if (newHead == null) {
                newHead = nextNode;
                newTail = nextNode;
            } else {
                newTail.next = nextNode;
                newTail = nextNode;
            }
        }

        return new Set<D>(newHead);
    }

    /**
     * Der Iterator iteriert von vorne nach hinten über die Liste.
     */
    @Override
    public Iterator<D> iterator() {
        return new SetIterator();
    }


    private static class Node<D>{
        D value;
        Node<D> next;

        Node (D value, Node<D> next){
            this.value = value;
            this.next = next;
        }
    }

    private class SetIterator implements java.util.Iterator<D> {
        private Node<D> current = head;

        public boolean hasNext() {
            return current != null;
        }

        public D next() {
            if (!hasNext()){
                throw new java.util.NoSuchElementException();
            }
            D result = current.value;
            current = current.next;
            return result;
        }
    }
    /**
     * Nachbedingung: Gibt den Wert als Text mit Klammern zurück
     */
    @Override
    public String toString() {
        String result = "[";
        boolean first = true;
        for (D elem : this) {
            if (!first) {
                result += ", ";
            }
            result += elem;
            first = false;
        }
        return result + "]";
    }

}
