import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Aufteilung der Arbeit:
 *
 * Zusammen: Wir haben ein Teammeeting abgehalten, um die Aufgabenstellung klar zu machen, die Aufteilung und Deadlines für jedes Task zu erstellen
 *
 * - Borbala: Basis-Interfaces, Set<D>, Domänenklassen (Action, Local, Global): Entity, Store, Set<D>, Action<K>, Local<K> und Global<K>; Kommentare in ihre Teil schreiben
 * - Alex: Set2I, Set2, ESet, alle 5 Iteratoren, Kommentare in ihre Teil schreiben
 * - Rada: Check, BackCheck, Untertyp-Analyse, Test.java; Kommentare wo nötig hinfügen/ löschen
 *
 *
 * KI-Nutzung
 * - Borbala: Einzelne kurze Code-Stücke mit Gemini generiert- maximal ca. 10 Programmzeilen am Stück; Google Translate benutzt, um Text in Ungarisch zu übersetzen
 * - Alex: Einzelne kurze Code-Stücke mit ChatGPT generiert- maximal ca. 10 Programmzeilen am Stück; Google Translate benutzt, um Text in Bulgarisch zu übersetzen
 * - Rada: Einzelne kurze Code-Stücke mit Gemini generiert- maximal ca. 10 Programmzeilen am Stück; Google Translate benutzt, um Text in Bulgarisch zu übersetzen
 *
 * Untertypbeziehungen (Begründungen):
 *   1) Set, Set2, ESet:
 *     - ESet ist ein Untertyp von Set2- ESet extends Set2: ESet erbt alle Methoden von Set2 und mit plus(), minus() es erweitert
 *     - Set2- KEIN Untertyp von ESet- Set2 hat keine Entity- Schranke auf E; implementiert die Methode plus() und minus() nicht
 *     - Set- KEIN Untertyp von Set2 & ESet (auch in Gegenrichtung wahr)- Set<D> hat nur einen Typparameter und ist eine einfache unveränderliche Liste, wo Set2 und ESet
 *     haben drei Typparameter und haben zwei getrennte Mengen D und K => Diese Klassen können nicht einander ersetzen
 *   2) Check und BackCheck:
 *     - Check<V>- KEIN Untertyp von BackCheck- Check<V> erlaubt beliebige Werttypen V, wo BackCheck nur Set<BackCheck> als Rückgabetyp von stored bietet an
 *     - BackCheck- KEIN Untertyp von Check<V>- BackCheck implementiert bereits Store<BackCheck und Set<BackCheck>> und nicht Store<Check<Set<BackCheck>> und Set<BackCheck>>
 *         (in Java ist es nicht erlaubt eine Klasse das gleiche Interface zweimal mit unterschiedlichen Typargumentenen zu implementieren)
 */


public class Test {

    /**
     * Vorbedingung: source != null; target != null
     * Nachbedingung: alle Elemente aus source werden mit add in target eineingefügt
     */
    private static <D extends Store<K, E>, K, E> void copyD(Iterable<? extends D> source, Set2I<D, K, E> target) {
        for (D item : source) {
            target.add(item);
        }
    }

    /**
     * Vorbedingung: source != null; target != null
     * Nachbedingung: alle Elemente aus source werden mit add2 in target eineingefügt
     */
    private static <D extends Store<K, E>, K, E> void copyK(Iterable<? extends K> source, Set2I<D, K, E> target) {
        for (K key : source) {
            target.add2(key);
        }
    }

    public static void main(String[] args) {
        System.out.println("PUNKT 1: Container der 11 geforderten Typen erzeugen und befüllen");

        // 1. Set2<Check<String>, Check<String>, String>
        Set2<Check<String>, Check<String>, String> sCheckStr = new Set2<>();
        Check<String> cs1 = new Check<>();
        Check<String> cs2 = new Check<>();
        cs1.store(cs2, "Wert-CS");
        List<Check<String>> listCS = new ArrayList<>();
        listCS.add(cs1);
        listCS.add(cs2);
        copyD(listCS, sCheckStr);
        copyK(listCS, sCheckStr);

        // 2. Set2<Check<Integer>, Check<Integer>, Integer>
        Set2<Check<Integer>, Check<Integer>, Integer> sCheckInt = new Set2<>();
        Check<Integer> ci1 = new Check<>();
        Check<Integer> ci2 = new Check<>();
        ci1.store(ci2, 42);
        List<Check<Integer>> listCI = new ArrayList<>();
        listCI.add(ci1);
        listCI.add(ci2);
        copyD(listCI, sCheckInt);
        copyK(listCI, sCheckInt);

        // 3. Set2<Check<Set<String>>, Check<Set<String>>, Set<String>>
        Set2<Check<Set<String>>, Check<Set<String>>, Set<String>> sCheckSet = new Set2<>();
        Check<Set<String>> css1 = new Check<>();
        Check<Set<String>> css2 = new Check<>();
        Set<String> strSet = new Set<String>().plus("Alpha").plus("Beta");
        css1.store(css2, strSet);
        List<Check<Set<String>>> listCSS = new ArrayList<>();
        listCSS.add(css1);
        listCSS.add(css2);
        copyD(listCSS, sCheckSet);
        copyK(listCSS, sCheckSet);

        // 4. Set2<BackCheck, BackCheck, Set<BackCheck>>
        Set2<BackCheck, BackCheck, Set<BackCheck>> sBackCheck = new Set2<>();
        BackCheck bc1 = new BackCheck();
        BackCheck bc2 = new BackCheck();
        bc1.store(bc2, new Set<BackCheck>().plus(bc2));
        List<BackCheck> listBC = new ArrayList<>();
        listBC.add(bc1);
        listBC.add(bc2);
        copyD(listBC, sBackCheck);
        copyK(listBC, sBackCheck);

        // 5. Set2<Action<String>, String, Set<Action<String>>>
        Set2<Action<String>, String, Set<Action<String>>> sAction = new Set2<>();
        String kHitze = "Hitze";
        String kKlima = "Klima";
        Action<String> act1 = new Action<>("Baumpflanzung");
        Action<String> act2 = new Action<>("Fassadenbegrünung");
        act1.store(kHitze, new Set<Action<String>>().plus(act2));
        act2.store(kHitze, new Set<Action<String>>());
        List<Action<String>> listAct = new ArrayList<>();
        listAct.add(act1);
        listAct.add(act2);
        List<String> keys = new ArrayList<>();
        keys.add(kHitze);
        keys.add(kKlima);
        copyD(listAct, sAction);
        copyK(keys, sAction);

        // 6. Set2<Local<String>, String, Set<Action<String>>>
        Set2<Local<String>, String, Set<Action<String>>> sLocal = new Set2<>();
        Local<String> loc1 = new Local<>("Außenrollos montieren", 45.5);
        Local<String> loc2 = new Local<>("Dachgarten anlegen", 120.0);
        loc1.store(kHitze, new Set<Action<String>>());
        List<Local<String>> listLoc = new ArrayList<>();
        listLoc.add(loc1);
        listLoc.add(loc2);
        copyD(listLoc, sLocal);
        copyK(keys, sLocal);

        // 7. Set2<Global<String>, String, Set<Action<String>>>
        Set2<Global<String>, String, Set<Action<String>>> sGlobal = new Set2<>();
        Global<String> glob1 = new Global<>("CO2-Zertifikate verknappen", "2026-2050");
        Global<String> glob2 = new Global<>("Methan-Abkommen", "30 Jahre");
        glob1.store(kKlima, new Set<Action<String>>());
        List<Global<String>> listGlob = new ArrayList<>();
        listGlob.add(glob1);
        listGlob.add(glob2);
        copyD(listGlob, sGlobal);
        copyK(keys, sGlobal);

        // 8. ESet<BackCheck, BackCheck, Set<BackCheck>>
        ESet<BackCheck, BackCheck, Set<BackCheck>> eBackCheck = new ESet<>();
        BackCheck ebc1 = new BackCheck();
        BackCheck ebc2 = new BackCheck();
        ebc1.store(ebc2, new Set<BackCheck>());
        ebc2.store(ebc2, new Set<BackCheck>());
        List<BackCheck> listEBC = new ArrayList<>();
        listEBC.add(ebc1);
        listEBC.add(ebc2);
        copyD(listEBC, eBackCheck);
        copyK(listEBC, eBackCheck);

        // 9. ESet<Action<String>, String, Set<Action<String>>>
        ESet<Action<String>, String, Set<Action<String>>> a = new ESet<>();
        copyD(listAct, a);
        copyK(keys, a);

        // 10. ESet<Local<String>, String, Set<Action<String>>>
        ESet<Local<String>, String, Set<Action<String>>> b = new ESet<>();
        copyD(listLoc, b);
        copyK(keys, b);

        // 11. ESet<Global<String>, String, Set<Action<String>>>
        ESet<Global<String>, String, Set<Action<String>>> c = new ESet<>();
        copyD(listGlob, c);
        copyK(keys, c);

        System.out.println("Alle 11 Container erfolgreich angelegt und befüllt.\n");

        System.out.println("PUNKT 2: Local & Global aus b und c auslesen, area()/duration() aufrufen und in a einfügen");
        Iterator<Local<String>> itLocal = b.iteratorAll();
        while (itLocal.hasNext()) {
            Local<String> l = itLocal.next();
            System.out.println("Local: " + l + " -> area() = " + l.area() + " m2");
            a.add(l);
        }

        Iterator<Global<String>> itGlobal = c.iteratorAll();
        while (itGlobal.hasNext()) {
            Global<String> g = itGlobal.next();
            System.out.println("Global: " + g + " -> duration() = " + g.duration());
            a.add(g);
        }
        System.out.println("Inhalt von ESet a nach Übernahme: " + a + "\n");

        System.out.println("PUNKT 3: Untertypbeziehung ESet -> Set2 überprüfen");
        Set2<Action<String>, String, Set<Action<String>>> subCheck = a;
        System.out.println("ESet als Set2 angesprochen (iteratorAll über Subtyp-Referenz):");
        Iterator<Action<String>> subAll = subCheck.iteratorAll();
        while (subAll.hasNext()) {
            System.out.println("  Eintrag über Set2-Referenz: " + subAll.next());
        }
        act1.store(kKlima, new Set<Action<String>>());
        for (Action<String> act : subCheck) {
            System.out.println("  Vollständig belegter Eintrag (für alle Schlüssel): " + act);
        }
        System.out.println();

        System.out.println("PUNKT 4: Löschen, erneutes Einfügen & alle Methoden/Daten ausgeben");
        eBackCheck.plus();
        System.out.println("BackCheck Zähler nach stored/plus: ebc1=" + ebc1 + ", ebc2=" + ebc2);
        System.out.println("ebc1.stored(ebc2): " + ebc1.stored(ebc2));
        eBackCheck.minus();
        System.out.println("ebc1.stored(ebc2) nach eBackCheck.minus(): " + ebc1.stored(ebc2));

        a.plus();
        System.out.println("act1.stored(kHitze) nach a.plus(): " + act1.stored(kHitze));
        a.minus();
        System.out.println("act1.stored(kHitze) nach a.minus(): " + act1.stored(kHitze));

        System.out.println("Check<Integer> ci1.stored(ci2): " + ci1.stored(ci2) + " | Zähler ci1=" + ci1 + ", ci2=" + ci2);

        System.out.println("Einträge in a mit stored(kHitze) != null:");
        Iterator<Action<String>> itHitze = a.iterator(kHitze);
        while (itHitze.hasNext()) {
            Action<String> current = itHitze.next();
            System.out.println("  " + current);
            if (current == act2) {
                itHitze.remove();
                System.out.println("  -> act2 per iterator.remove() gelöscht.");
            }
        }

        System.out.println("Einträge in a mit stored(kHitze) == null:");
        Iterator<Action<String>> itNullHitze = a.iteratorNull(kHitze);
        while (itNullHitze.hasNext()) {
            System.out.println("  " + itNullHitze.next());
        }

        // Note: second().remove() testen
        a.add(act2);
        System.out.println("act2 erneut in a eingefügt.");
        Iterator<String> itKeys = a.second();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            if (k == kKlima) {
                itKeys.remove();
                System.out.println("  -> Schlüssel kKlima per second().remove() entfernt.");
            }
        }
        a.add2(kKlima);
        System.out.println("kKlima erneut in a eingefügt. Finaler Zustand von a: " + a);

        //Note: Set<D> plus, minus, iterator testen
        Set<String> menge = new Set<>();
        menge = menge.plus("Eins").plus("Zwei").plus("Eins"); // "Eins"-Duplikat => wird ignoriert
        menge = menge.minus("Zwei");
        System.out.print("Set<String> Elemente nach plus/minus: ");
        for (String s : menge) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}