package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ResizableContainer;

public interface DynVector<T extends DynVector<T, Data>, Data> extends ResizableContainer<T>, InsertableAtSequence<T, Data>, RemovableAtSequence<T, Data>, Vector<T, Data> {
    // Must extend ResizableContainer, InsertableAtSequence, RemovableAtSequence, and Vector.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Override specific member functions from InsertableAtSequence             */
    /* ************************************************************************ */

    // InsertAt
    @Override
    default void InsertAt(Data dat, Natural pos) {
        if (pos == null) throw new NullPointerException("Natural can't be null");
        if (pos.compareTo(Size()) > 0) throw new IndexOutOfBoundsException("Index out of bounds of the sequence");

        Expand();
        ShiftRight(pos);
        SetAt(dat, pos);
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence              */
    /* ************************************************************************ */

    // AtNRemove
    @Override
    default Data AtNRemove(Natural pos) {
        Data dat = GetAt(pos);

        ShiftLeft(pos.Increment());
        SetAt(null, Size().Decrement());
        Reduce(Natural.ONE);
        
        return dat;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    // Size
    @Override
    abstract Natural Size();

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // SubSequence
    @Override
    default T SubSequence(Natural from, Natural to) {
        return InsertableAtSequence.super.SubSequence(from, to);
    }

}
