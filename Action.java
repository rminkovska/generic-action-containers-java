public class Action<K> implements Store<K, Set<Action<K>>> {

    private final String beschreibung;
    private KeyValue<K> head; //Bedeutet ein Key-Value pair zusammen

    public Action(String Beschreibung) {
        this.beschreibung = Beschreibung;
    }

    /**
     * Ein Aufruf von stored gibt ein Objekt zurück, das in this identisch zum Schlüssel k abgelegt ist, oder null wenn der Schlüssel nicht abgelegt ist.
     * Das Ergebnis hängt nur von Werten in this und k ab.
     *
     * Bedeutet: Diese Methode gibt die gesetzten Werte zurück
     */
    @Override
    public Set<Action<K>> stored(K k) {
        KeyValue<K> current = head;
        while (current != null) {
            if (current.key == k) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }


    /**
     * Ein Aufruf dieser Methode assoziiert in this den Schlüssel k mit dem Wert v.
     *
     *  VORBEDINGUNGEN: k != null (actions kann gleich null sein)
     *  NACHBEDINGUNGEN: Nach s.store(k, actions), muss s.stored(k) den Wert actions zurückliefert.
     *                   Aufrufe von s.stored(x) für x!= k werden nicht beeinflusst.
     *
     * Bedeutet: Diese Methode setzt Werte
     */
    @Override
    public void store(K k, Set<Action<K>> actions) {
        KeyValue<K> current = head;
        while (current != null) {
            if (current.key == k) {
                current.value = actions;
                return;
            }
            current = current.next;
        }
        head = new KeyValue<>(k, actions, head);
    }

    /**
     * Diese Methode gibt eine textuelle Beschreibung der Maßnahme zurück
     */
    @Override
    public String toString() {
        return "Beschreibung: " + this.beschreibung;
    }

    private static class KeyValue<K> {
        final K key;
        Set<Action<K>> value;
        KeyValue<K> next;

        KeyValue(K key, Set<Action<K>> value, KeyValue<K> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
