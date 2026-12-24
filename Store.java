public interface Store <K, V> {

    /**
     * Ein Aufruf von stored gibt ein Objekt zurück, das in this identisch zum Schlüssel k abgelegt ist, oder null, wenn der Schlüssel nicht abgelegt ist.
     * Das Ergebnis hängt nur von Werten in this und k ab.
     *
     * NACHBEDINGUNG = k ist nicht stored, dann null ist zurückgibt
     * NACHBEDINGUNG = k ist stored, dann wird der zu einem mit k identischen (==) Schlüssel in this gespeicherte Wert vom Typ V zurückgegeben
     */
    V stored (K k);

    /**
     * Ein Aufruf dieser Methode assoziiert in this den Schlüssel k mit dem Wert v.
     * Nach einem Aufruf von s.store(k, v) geben Aufrufe von s.stored(k) den Wert v zurück, Aufrufe von s.stored(x) mit x ̸= k werden nicht beeinflusst.
     *
     * @param k kann nicht gleich null sein
     * @param v kann gleich null sein
     *
     * VORBEDINGUNG: k != null
     * NACHBEDINGUNGEN: Nach s.store(k, v), muss s.stored(k) Wert v zurückliefert.
     *                  Aufrufe von s.stored(x) für x!= k werden nicht beeinflusst.
     */
    void store (K k, V v);
}
