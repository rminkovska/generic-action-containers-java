public interface Set2I<D extends Store<K, E>, K, E> extends java.lang.Iterable<D> {

    /**
     * Diese Methode fügt d in den Container ein, nur wenn der Container noch kein identisches, mit add eingefügtes d Objekt enthält.
     * Wenn es nicht der Fall ist, passiert nichts (d wird nicht in den Container eingefügt)
     */
    void add (D d);

    /**
     * Diese Methode fügt k in den Container ein, nur wenn der Container noch kein identisches, mit add2 eingefügtes k Objekt enthält.
     * Wenn es nicht der Fall ist, passiert nichts (k wird nicht in den Container eingefügt)
     */
    void add2(K k);

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle Einträge die durch add eingefügt wurden (= wird durch nur D Elemente durchgehen)
     */
    java.util.Iterator<D> iteratorAll();

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge d (!) im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle d, die mittels add eingefügt wurden
     * - für alle d, d.stored(k) NICHT null zurückliefert
     */
    java.util.Iterator<D> iterator(K k);

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge d (!) im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle d, die mittels add eingefügt wurden
     * - für alle d, d.stored(k) NULL zurückliefert
     */
    java.util.Iterator<D> iteratorNull(K k);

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
    java.util.Iterator<D> iterator();

    /**
     * Gibt ein iterator zurück, der
     * - durch alle Einträge im Container lauft
     * - in einer beliebigen Reihenfolge
     * - für alle Einträge die durch add2 eingefügt wurden (= wird durch nur K Elemente durchgehen)
     */
    java.util.Iterator<K> second();

    /*
    Die Methode remove in jedem der Iteratoren muss so implementiert sein, dass der zuletzt von next zurückgegebene Eintrag aus dem Container entfernt wird.
    Was is für uns bedeutet: Wir müssen es selbst implementieren in Klassen Set2 und ESet.
     */

}
