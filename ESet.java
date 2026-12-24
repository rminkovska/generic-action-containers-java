import java.util.Iterator;

public class ESet<D extends Store<K, E>, K, E extends Entity<? super D, E>> extends Set2<D, K, E> {

    /**
     * Diese Methode führt für jedes von einem Iterator second zurückgegebene k, und jedes von einem iterator(k) zurückgegebene d die folgende Operation aus:
     * d.store(k, d.stored(k).plus(d));
     */
    public void plus() {
        java.util.Iterator<K> iteratorK = second();
        while (iteratorK.hasNext()) {
            K k = iteratorK.next();
            java.util.Iterator<D> iteratorD = iterator(k);
            while (iteratorD.hasNext()) {
                D d = iteratorD.next();
                d.store(k, d.stored(k).plus(d));
            }

        }
    }

    /**
     * Diese Methode führt für jedes von einem Iterator second zurückgegebene k, und jedes von einem iterator(k) zurückgegebene d die folgende Operation aus:
     * d.store(k, d.stored(k).minus(d));
     */
    public void minus() {
        java.util.Iterator<K> iteratorK = second();
        while (iteratorK.hasNext()) {
            K k = iteratorK.next();
            java.util.Iterator<D> iteratorD = iterator(k);
            while (iteratorD.hasNext()) {
                D d = iteratorD.next();
                d.store(k, d.stored(k).minus(d));
            }

        }
    }
}
