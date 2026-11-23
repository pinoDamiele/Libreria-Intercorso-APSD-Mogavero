package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/**
 * Interface: Sequence & MutableIterableContainer con supporto alla scrittura tramite posizione.
 */
public interface MutableSequence<T extends MutableSequence<T, Data>, Data> extends Sequence<T, Data>, MutableIterableContainer<T, Data> {
    // Must extend Sequence and MutableIterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of MutableSequence                             */
    /* ************************************************************************ */

    // SetAt
    default void SetAt(Data dat, Natural pos) {
        Long idx = ExcIfOutOfBound(pos);
        MutableForwardIterator<Data> itr = FIterator();
        itr.Next(idx);
        itr.SetCurrent(dat);
    }

    // GetNSetAt
    default Data GetNSetAt(Data newdat, Natural pos) {
        Data dat = GetAt(pos);
        SetAt(newdat, pos);
        return dat;
    }

    // SetFirst
    default void SetFirst(Data dat) {
        SetAt(dat, Natural.ZERO);
    }

    // GetNSetFirst
    default Data GetNSetFirst(Data newdat) {
        return GetNSetAt(newdat, Natural.ZERO);
    }

    // SetLast
    default void SetLast(Data dat) {
        SetAt(dat, IsEmpty() ? Natural.ZERO : Size().Decrement());
    }

    // GetNSetLast
    default Data GetNSetLast(Data newdat) {
        return GetNSetAt(newdat, IsEmpty() ? Natural.ZERO : Size().Decrement());
    }

    // Swap
    default void Swap(Natural fst, Natural snd) {
        Data tmp = GetAt(fst);
        tmp = GetNSetAt(tmp, snd);
        SetAt(tmp, fst);

    }
}
