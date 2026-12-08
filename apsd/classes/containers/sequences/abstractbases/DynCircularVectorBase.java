package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic circular vector base implementation. */
abstract public class DynCircularVectorBase<T extends DynCircularVectorBase<T, Data>, Data>
        extends CircularVectorBase<T, Data> implements DynVector<T, Data> {
    // Must extend CircularVectorBase.
    // Must implement DynVector.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // protected long size = 0L;
    protected long size = 0L;

    // DynCircularVectorBase()
    protected DynCircularVectorBase() {
        super();
    }

    // DynCircularVectorBase(Natural inicapacity)
    protected DynCircularVectorBase(Natural inicapacity) {
        super(inicapacity);
    }

    // DynCircularVectorBase(TraversableContainer<?, Data> con)
    protected DynCircularVectorBase(TraversableContainer<?, Data> con) {
        super(con);
        if (con != null)
            size = con.Size().ToLong();
    }

    /* ************************************************************************ */
    /* Specific member functions of DynCircularVectorBase */
    /* ************************************************************************ */

    // ArrayAlloc
    @Override
    protected void ArrayAlloc(Natural dim) {
        super.ArrayAlloc(dim);
        size = 0L;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Size
    @Override
    public Natural Size() {
        return Natural.Of(size);
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer */
    /* ************************************************************************ */

    // Clear
    @Override
    public void Clear() {
        super.Clear();
    }

    /* ************************************************************************ */
    /* Override specific member functions from ReallocableContainer */
    /* ************************************************************************ */

    // Realloc
    @Override
    public void Realloc(Natural newsize) {
        if (newsize == null)
            throw new NullPointerException("Containers can't be null");

        Data tmp[] = arr;
        long tmpstart = start;
        int tmpsize = (int) size;
        ArrayAlloc(newsize);
        int min = Math.min(arr.length, tmpsize);

        for (int i = 0; i < min; i++) {
            arr[i] = tmp[(int) ((tmpstart + i) % tmp.length)];  
        }
        size = min;
    }

    /* ************************************************************************ */
    /* Override specific member functions from ResizableContainer */
    /* ************************************************************************ */

    // Expand
    @Override
    public void Expand(Natural num) {
        Grow(num);
        size += num.ToLong();
    }

    // Reduce
    @Override
    public void Reduce(Natural num) {
        if (num == null)
            throw new NullPointerException("Containers can't be null");
        long lnum = num.ToLong();

        if (lnum > size)
            throw new ArithmeticException("Size can't be negative");
        size -= lnum;

        Shrink();
    }
}
