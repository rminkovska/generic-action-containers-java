/**
 * Invariante: counter >= 0; alle Schlüssel != null
 * History- Constraint: counter erhöht sich oder bleibt das gleiche
 */
public class Check<V> implements Store<Check<V>, V> {

    private int counter;
    private Node<V> head;

    /**
     * Nachbedingung: Erzeugt ein Check-Objekt mit counter == 0 und leerem Speicher
     */
    public Check() {
        this.counter = 0;
        this.head = null;
    }

    /**
     * Vorbedingung: key != null
     * Nachbedingung: Erzeugt ein Check-Objekt mit counter == 0, bei dem key (per ==)
     * mit value assoziiert ist
     */
    public Check(Check<V> key, V value) {
        this.counter = 0;
        this.head = new Node<>(key, value, null);
    }

    /**
     * Vorbedingung: vCheck != null
     * Nachbedingung: Erhöht this.counter um 1000000 und vCheck.counter um 1
     * Gibt den gespeicherten Wert zurück, oder null falls nicht gefunden
     */
    @Override
    public V stored(Check<V> vCheck) {
        this.counter += 1000000;
        vCheck.counter += 1;
        for (Node<V> current = head; current != null; current = current.next) {
            if (current.key == vCheck) {
                return current.value;
            }
        }
        return null;
    }

    /**
     * Vorbedingung: vCheck != null
     * Nachbedingung: die Schleife sucht ob vCheck (mit ==) in der Liste ist- falls ja, wird sein Wert zurückgegeben,
     * falls nein, wird ein neuer Node erzeugt und am Anfang der Liste gehängt;
     * die Zähler von this und vCheck bleiben unverändert
     */
    @Override
    public void store(Check<V> vCheck, V v) {
        for (Node<V> current = head; current != null; current = current.next) {
            if (current.key == vCheck) {
                current.value = v;
                return;
            }
        }
        head = new Node<>(vCheck, v, head);
    }

    /**
     * Nachbedingung: Gibt den Wert als Text zurück
     */
    @Override
    public String toString() {
        return Integer.toString(this.counter);
    }

    private static class Node<V> {
        final Check<V> key;
        V value;
        Node<V> next;

        Node(Check<V> key, V value, Node<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
