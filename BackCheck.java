/**
 * Invariante: counter >= 0; alle Schlüssel != null; alle Schlüssel sind höchstens einmal per Objektidentität (==) in Speicher gespeichert
 * History-Constraint: counter wird niemals kleiner (erhöht sich nur bei stored- Aufrufen).
 */
public class BackCheck implements Store<BackCheck, Set<BackCheck>> {

    private int counter;
    private Node head;

    /**
     * Nachbedingung: Erster Konstruktor, die counter mit 0 und this.head mit null inizializiert
     */
    public BackCheck() {
        this.counter = 0;
        this.head = null;
    }

    /**
     * Vorbedingung: key != null.
     * Nachbedingung: Zwiter Konstruktor, der direkt ein erstes Paar key-value erzeugt
     */
    public BackCheck(BackCheck key, Set<BackCheck> value) {
        this.counter = 0;
        this.head = new Node(key, value, null);
    }

    /**
     * Vorbedingung: backCheck != null.
     * Nachbedingung: this.counter wird um 1000000 erhöht und backCheck.counter wird um 1 erhöht;
     * läuft durch die verkettete Liste und vergleicht alle Elemente mit dem current.key (nutzt Objektidentität (==) statt .equals())
     */
    @Override
    public Set<BackCheck> stored(BackCheck backCheck) {
        this.counter += 1000000;
        backCheck.counter += 1;
        for (Node current = head; current != null; current = current.next) {
            if (current.key == backCheck) {
                return current.value;
            }
        }
        return null;
    }

    /**
     * Vorbedingung: backCheck != null.
     * Nachbedingung: prüft ob backCheck bereits in der Liste vorkommt- falls ja, überschreibt current.value mit dem neuen Set<BackCheck>,
     * falls nein, hängt einen neuen Node am Beginn (vor head) an
     */
    @Override
    public void store(BackCheck backCheck, Set<BackCheck> backChecks) {
        for (Node current = head; current != null; current = current.next) {
            if (current.key == backCheck) {
                current.value = backChecks;
                return;
            }
        }
        head = new Node(backCheck, backChecks, head);
    }

    /**
     * Nachbedingung: Gibt den Wert als Text zurück
     */
    @Override
    public String toString() {
        return Integer.toString(this.counter);
    }

    private static class Node {
        final BackCheck key;
        Set<BackCheck> value;
        Node next;

        Node(BackCheck key, Set<BackCheck> value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}