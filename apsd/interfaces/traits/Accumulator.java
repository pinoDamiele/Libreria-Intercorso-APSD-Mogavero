package apsd.interfaces.traits;

/** Trait: È una funziona accumulatrice. */
@FunctionalInterface
public interface Accumulator<Data, Acc> {

  Acc Apply(Data dat, Acc acc);

}
