package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.traits.Predicate;

public interface Collection<T extends Collection<T, Data>, Data> extends ClearableContainer<T>, InsertableContainer<T, Data>, RemovableContainer<T, Data>, IterableContainer<T, Data> {
    // Must extend ClearableContainer, InsertableContainer, RemovableContainer, and IterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Collection                                  */
    /* ************************************************************************ */

    // InsertIfAbsent
    default boolean InsertIfAbsent(Data dat) {
        return (dat != null && !Exists(dat) && Insert(dat));
    }

    // RemoveOccurrences
    default void RemoveOccurrences(Data dat) {
        if (dat != null) Filter(curr -> curr != dat);
    }

    // Filter
    default boolean Filter(Predicate<Data> pred) {
        if (pred == null) return false;

        boolean flag = false;
        while (TraverseForward(dat -> !pred.Apply(dat) && Remove(dat))) {
            flag = true;
        }
        return flag;
    }

    // Union
    default void Union(Collection<?, Data> col) {
        AllInserted(col);
    }

    // Difference
    default void Difference(Collection<?, Data> col) {
        AllRemoved(col);
    }

    // Intersection
    default void Intersection(Collection<?, Data> col) {
        Filter(dat -> Multiplicity(dat).compareTo(col.Multiplicity(dat)) <= 0);
    }
    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer               */
    /* ************************************************************************ */

    // Clear
    default void Clear(Collection<?, Data> col) {
        Filter(dat -> false);
    }


}
