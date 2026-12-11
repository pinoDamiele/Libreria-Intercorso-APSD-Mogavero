package apsd.interfaces.containers.collections;

import apsd.interfaces.containers.base.TraversableContainer;

public interface Set<T extends Set<T, Data>, Data> extends Collection<T, Data> {
    // Must extend Collection.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Set                                         */
    /* ************************************************************************ */

    // IsEqual
    default boolean IsEqual(Set<T, Data> set) {
        if (set == null) return false;
        return set == this || (set.Size().compareTo(this.Size())) == 0 && !TraverseForward(dat -> !set.Exists(dat));
    }

    /* ************************************************************************ */
    /* Override specific member functions from TraversableContainer             */
    /* ************************************************************************ */

    //
    @Override
    default boolean IsEqual(TraversableContainer<?, Data> con) {
        if (con == null) return false;
        if (con == this) return true;   
        return (con.Size().compareTo(this.Size()) == 0) && !TraverseForward(dat -> !con.Multiplicity(dat).IsOne());
    }

    /* ************************************************************************ */
    /* Override specific member functions from Collection                       */
    /* ************************************************************************ */

    // Intersection
    @Override
    default void Intersection(Collection<?, Data> col) {
        if (col != this) Filter(dat -> col.Exists(dat));
    }
}
