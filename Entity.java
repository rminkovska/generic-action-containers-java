public interface Entity<D,E> {
    /**
     * Diese methode gibt ein Objekt zurück, in dem d mit this kombiniert ist
     * Das Ergebnis ist identisch zu this, wenn d nicht mit this kombiniert werden kann
     *
     * NACHBEDINGUNG: Weder this noch d wird nicht verandert durch / nach der Ausführung dieser Methode
     * NACHBEDINGUNG: Wenn d nicht mit this kombiniert werden kann, dann der zurückgegeben E Objekt == this
     *
     */
    E plus(D d);

    /**
     * Diese Methode gibt ein Objekt zurück, in dem d aus this entfernt ist
     * Das Ergebnis ist identisch zu this, wenn d nicht aus this entfernt werden kann
     *
     * NACHBEDINGUNG: Weder this noch d wird nicht verandert durch / nach der Ausführung dieser Methode
     * NACHBEDINGUNG: Wenn d nicht aus this entfernt werden kann, dann der zurückgegeben E Objekt == this
     */
    E minus(D d);
}
