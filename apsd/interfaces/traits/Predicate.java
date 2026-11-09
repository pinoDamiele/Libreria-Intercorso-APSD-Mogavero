package apsd.interfaces.traits;

/** Trait: È una funziona booleana. */
@FunctionalInterface
public interface Predicate<Data> {

  boolean Apply(Data dat);

}
