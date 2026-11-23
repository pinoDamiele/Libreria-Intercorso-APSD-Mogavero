package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.RemovableContainer;

/**
 * Interface: Sequence con supporto alla rimozione di un dato tramite posizione.
 */
public interface RemovableAtSequence<T extends RemovableAtSequence<T, Data>, Data> extends Sequence<T, Data>, RemovableContainer<T, Data> {
    // Must extend Sequence and RemovableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of RemovableAtSequence                         */
    /* ************************************************************************ */

    // RemoveAt
    default void RemoveAt(Natural pos) {
        AtNRemove(pos);
    }

    // AtNRemove
    abstract Data AtNRemove(Natural pos);

    // RemoveFirst
    default void RemoveFirst() {
        RemoveAt(Natural.ZERO);
    }

    // FirstNRemove
    default Data FirstNRemove() {
        Data dat = GetFirst();
        RemoveFirst();
        return dat;
    }

    // RemoveLast
    default void RemoveLast() {
        RemoveAt(IsEmpty() ? Natural.ZERO : Size().Decrement());
    }

    // LastNRemove
    default Data LastNRemove() {
        Data dat = GetLast();
        RemoveLast();
        return dat;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableContainer               */
    /* ************************************************************************ */

    // Remove
    @Override
    default boolean Remove(Data dat) {
        Natural tmp = Search(dat);
        if (tmp == null) {
            return false;
        } else {
            RemoveAt(tmp);
        }
        return true;
    }
}
