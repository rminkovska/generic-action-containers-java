import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Diese Klasse verwaltet zwei verkettete Listen: eine für Objekte vom Typ D und eine für Objekte vom Typ K.
 * Invariante: In jeder Liste kommt jedes Objekt höchstens einmal vor (nach ==).
 * Die Listen enthalten keine Zyklen.
 **/
public class Set2<D extends Store<K, E>, K, E> implements Set2I<D, K, E>{


    private Node<D> firstHead;
    private Node<K> secondHead;


    // Ein Element einer verketteten Liste
    private static class Node<T> {
        final T value;
        Node<T> next;

        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }
    /**
     * Diese Methode fügt d in den Container ein, nur wenn der Container noch kein identisches, mit add eingefügtes d Objekt enthält.
     * Wenn es nicht der Fall ist, passiert nichts (d wird nicht in den Container eingefügt)
     */
    /** Nachbedingung: d ist genau einmal in der D-Liste enthalten.
     * Falls d bereits vorhanden ist, bleibt die Liste unverändert.
     * Die K-Liste bleibt unverändert.*/
    @Override
    public void add(D d) {
        for (Node<D> node = firstHead; node != null; node = node.next) {
            if (node.value == d) {
                return;
            }
        }
        firstHead = new Node<>(d, firstHead);
    }


    /**
     * Diese Methode fügt k in den Container ein, nur wenn der Container noch kein identisches, mit add2 eingefügtes k Objekt enthält.
     * Wenn es nicht der Fall ist, passiert nichts (k wird nicht in den Container eingefügt)
     */

    /** Nachbedingung: Das Objekt k befindet sich genau einmal in der K-Liste.
     * Wenn k bereits vorhanden ist, bleibt die Liste unverändert.
     * Die D-Liste wird nicht verändert.*/
    @Override
    public void add2(K k) {
        boolean vorhanden = false;
        Node<K> current = secondHead;

        while (current != null) {
            if (current.value == k) {
                vorhanden = true;
                break;
            }
            current = current.next;
        }

        if (!vorhanden) {
            secondHead = new Node<>(k, secondHead);
        }
    }

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle Einträge die durch add eingefügt wurden (= wird durch nur D Elemente durchgehen)
     */
    public java.util.Iterator<D> iteratorAll(){
        return new DIterator(0, null);
    }

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge d (!) im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle d, die mittels add eingefügt wurden
     * - für alle d, d.stored(k) NICHT null zurückliefert
     */
    @Override
    public java.util.Iterator<D> iterator(K k) {
        return new DIterator(1, k);
    }


    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge d (!) im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle d, die mittels add eingefügt wurden
     * - für alle d, d.stored(k) NULL zurückliefert
     */
    @Override
    public java.util.Iterator<D> iteratorNull(K k) {
        return new DIterator(2, k);
    }

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge d im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle d, die mittels add eingefügt wurden
     * - für alle d, d.stored(k) für jeden mittels add2 eingefügten Eintrag k NICHT null zurückliefert
     *
     * Unterschied zu iterator(K k):
     * - In iterator(K k) die Methode nimmt d, wenn d für die bestimmte k, d.stored(k) != null zurückliefert
     * - In Gegensatz hier, die Methode nimmt d, nur wenn d für alle k, d.stored(k) != null zurückliefert. Den Moment es gibt ein k, für d.stored(k) == null, es nimmt d nicht.
     */
    @Override
    public java.util.Iterator<D> iterator() {
        return new DIterator(3, null);
    }

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle Einträge die durch add2 eingefügt wurden (= wird durch nur K Elemente durchgehen)
     */
    @Override
    public java.util.Iterator<K> second() {
        return new KIterator();
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Set2{D=[");

        for (Node<D> node = firstHead;
             node != null;
             node = node.next) {

            if (node != firstHead) {
                text.append(", ");
            }
            text.append(node.value);
        }

        text.append("], K=[");

        for (Node<K> node = secondHead;
             node != null;
             node = node.next) {

            if (node != secondHead) {
                text.append(", ");
            }
            text.append(node.value);
        }

        return text.append("]}").toString();
    }

    /**
     * Gemeinsamer Iterator für die D-Objekte.
     * Die Variable mode bestimmt, welche Elemente
     * berücksichtigt werden.
     */
    private class DIterator implements Iterator<D> {

        // 0 = alle D
        // 1 = stored(k) != null
        // 2 = stored(k) == null
        // 3 = stored(k) != null für alle K

        private final int mode;
        private final K key;

        private Node<D> cursor = firstHead;
        private Node<D> prepared;
        private Node<D> lastReturned;
        private boolean canRemove;

        DIterator(int mode, K key) {
            this.mode = mode;
            this.key = key;
        }

        /**
         * Prüft, ob ein D-Objekt zum gewählten
         * Iterator gehört.
         */
        private boolean matches(D d) {
            if (mode == 0) {
                return true;
            }

            if (d == null) {
                return false;
            }

            if (mode == 1) {
                return d.stored(key) != null;
            }

            if (mode == 2) {
                return d.stored(key) == null;
            }

            for (Node<K> node = secondHead;
                 node != null;
                 node = node.next) {

                if (d.stored(node.value) == null) {
                    return false;
                }
            }

            return true;
        }

        /**Nachbedingung: Gibt true zurück, wenn
         * noch ein passendes Element vorhanden ist,
         * sonst false.
         */
        @Override
        public boolean hasNext() {
            if (prepared != null) {
                return true;
            }

            while (cursor != null) {
                Node<D> node = cursor;
                cursor = cursor.next;

                if (matches(node.value)) {
                    prepared = node;
                    return true;
                }
            }

            return false;
        }

        /**
         * Vorbedingung: Für eine normale Rückgabe
         * muss ein weiteres passendes Element existieren.
         *
         * Nachbedingung: Gibt das nächste passende
         * Element zurück.
         * Danach darf remove einmal aufgerufen werden.
         *
         * Falls kein Element vorhanden ist, wird
         * eine NoSuchElementException ausgelöst.
         */
        @Override
        public D next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            lastReturned = prepared;
            prepared = null;
            canRemove = true;

            return lastReturned.value;
        }

        /**
         * Vorbedingung: next wurde bereits aufgerufen
         * und seitdem wurde remove noch nicht aufgerufen.
         *
         * Nachbedingung: Das zuletzt zurückgegebene
         * Element wurde aus der D-Liste entfernt.
         *
         * Ohne gültigen next-Aufruf wird eine
         * IllegalStateException ausgelöst.
         */
        @Override
        public void remove() {
            if (!canRemove) {
                throw new IllegalStateException();
            }

            if (firstHead == lastReturned) {
                firstHead = firstHead.next;
            } else {
                for (Node<D> node = firstHead;
                     node != null;
                     node = node.next) {

                    if (node.next == lastReturned) {
                        node.next = lastReturned.next;
                        break;
                    }
                }
            }

            lastReturned = null;
            canRemove = false;
        }
    }

    /**
     * Iterator für die K-Objekte.
     */
    private class KIterator implements Iterator<K> {

        private Node<K> cursor = secondHead;
        private Node<K> lastReturned;
        private boolean canRemove;

        /** Nachbedingung: Gibt true zurück,
         * wenn noch ein K-Element vorhanden ist,
         * sonst false.
         */
        @Override
        public boolean hasNext() {
            return cursor != null;
        }

        /**
         * Vorbedingung: Für eine normale Rückgabe
         * muss ein weiteres K-Element existieren.
         *
         * Nachbedingung: Gibt das nächste K-Element zurück.
         * Danach darf remove einmal aufgerufen werden.
         *
         * Falls kein Element vorhanden ist, wird
         * eine NoSuchElementException ausgelöst.
         */
        @Override
        public K next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            lastReturned = cursor;
            cursor = cursor.next;
            canRemove = true;

            return lastReturned.value;
        }

        /**
         * Vorbedingung: next wurde bereits aufgerufen
         * und seitdem wurde remove noch nicht aufgerufen.
         *
         * Nachbedingung: Das zuletzt zurückgegebene
         * Element wurde aus der K-Liste entfernt.
         *
         * Ohne gültigen next-Aufruf wird eine
         * IllegalStateException ausgelöst.
         */
        @Override
        public void remove() {
            if (!canRemove) {
                throw new IllegalStateException();
            }

            if (secondHead == lastReturned) {
                secondHead = secondHead.next;
            } else {
                for (Node<K> node = secondHead;
                     node != null;
                     node = node.next) {

                    if (node.next == lastReturned) {
                        node.next = lastReturned.next;
                        break;
                    }
                }
            }

            lastReturned = null;
            canRemove = false;
        }
    }
}

