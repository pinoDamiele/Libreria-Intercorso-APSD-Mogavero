package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;

/**
 * Interface: IterableContainer con supporto alla lettura e ricerca tramite posizione.
 */
public interface Sequence<T extends Sequence<T, Data>, Data> extends IterableContainer<T, Data> {
    // Must extend IterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Sequence                                    */
    /* ************************************************************************ */

    // GetAt
    default Data GetAt(Natural pos) {
        Long idx = ExcIfOutOfBound(pos);
        ForwardIterator<Data> itr = FIterator();
        itr.Next(idx);
        return itr.GetCurrent();
    }

    // GetFirst
    default Data GetFirst() {
        return GetAt(Natural.ZERO);
    }

    // GetLast
    default Data GetLast() {
        return GetAt(IsEmpty() ? Natural.ZERO : Size().Decrement());
    }

    // Search
    default Natural Search(Data dat) {
        final Box<Long> idx = new Box<>(-1L);
        if (TraverseForward(elm -> {
            idx.Set(idx.Get() + 1);
            return (elm == null && dat == null || elm != null && elm.equals(dat));
        })) {
            return Natural.Of(idx.Get());
        }
        return null;
    }

    // IsInBound
    default boolean IsInBound(Natural num) {
        return num != null && num.compareTo(Size()) < 0;
    }

    // ExcIfOutOfBound
    default long ExcIfOutOfBound(Natural num) {
        if (!IsInBound(num)) {
            throw new IndexOutOfBoundsException("Index out of bounds of the sequence");
        } else {
            return num.ToLong();
        }
    }

    // IsEqual
    default boolean IsEqual(Sequence<?, Data> seq) {
        if (seq == null) return false;
        if (this == seq) return true;

        ForwardIterator<Data> itr1 = FIterator();
        ForwardIterator<Data> itr2 = seq.FIterator();

        while (itr1.IsValid() && itr2.IsValid()) {
            if (!itr1.DataNNext().equals(itr2.DataNNext())) return false;
        }
        return !(itr1.IsValid() || itr2.IsValid());
    }

    // SubSequence
    abstract T SubSequence(Natural from, Natural to);
}
