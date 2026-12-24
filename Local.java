
public class Local <K> extends Action<K> {

    private final double area;


    public Local(String Beschreibung, double area) {
        super(Beschreibung);
        this.area = area;
    }

    /**
     * Diese Methode gibt die parameterlose Methode area die Größe des Bereichs in m2 vom Typ double zurück, in der sich die Maßnahme auswirkt.
     */
    public double area(){
        return this.area;
    }

    @Override
    public String toString(){
        return super.toString() + " + area: " + this.area + " m2;";
    }
}
