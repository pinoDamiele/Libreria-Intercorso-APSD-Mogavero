package apsd.interfaces.containers.base.ordered;

import apsd.interfaces.containers.base.MembershipContainer;

// import apsd.interfaces.containers.base.MembershipContainer;

/** Interface: MembershipContainer con dati ordinati. */
public interface OrderedContainer<T extends OrderedContainer<T, Data>, Data extends Comparable<? super Data>>
        extends MembershipContainer<T, Data> {
    // Must extend MembershipContainer.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Specific member functions of OrderedContainer */
    /* ************************************************************************ */

    // Min
    abstract Data Min();

    // Max
    abstract Data Max();

    // Predecessor
    abstract Data Predecessor(Data dat);

    // Successor
    abstract Data Successor(Data dat);
}
