package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/**
 * Interface: Iteratore all'indietro.
 */
public interface BackwardIterator<Data> extends Iterator<Data> {
    // Must extend Iterator.

    /* ************************************************************************ */
    /* Specific member functions of BackwardIterator                            */
    /* ************************************************************************ */

    // Prev
    default void Prev() {
        DataNPrev();
    }

    default void Prev(Natural step) {
        if (step == null) throw new NullPointerException("The Natural step cannot be null");
        Prev(step.ToLong());
    }

    default void Prev(Long step) {
        for (; step > 0; --step, Prev()) {
        }
    }

    // DataNPrev
    abstract Data DataNPrev();

    // ForEachBackward
    default boolean ForEachBackward(Predicate<Data> pred) {
        if (pred != null) while (IsValid()) if (pred.Apply(DataNPrev())) return true;
        return false;
    }
}
