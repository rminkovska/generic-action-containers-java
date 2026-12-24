public class Global<K> extends Action<K> {

    private final String duration;

    public Global(String Beschreibung,  String duration) {
        super(Beschreibung);
        this.duration = duration;
    }

    /**
     * Diese Methode gibt duration eine Zeichenkette zurück, die beschreibt, in welchem Zeitraum die Maßnahme global wirksam sein wird.
     */
    public String duration(){
        return this.duration;
    }

    @Override
    public String toString(){
        return super.toString() + " + duration: " + this.duration + " ;";
    }

}
