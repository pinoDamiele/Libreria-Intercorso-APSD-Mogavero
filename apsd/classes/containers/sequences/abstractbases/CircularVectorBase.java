package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/**
 * Object: Abstract (static) circular vector base implementation.
 */
abstract public class CircularVectorBase<T extends CircularVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
    // Must extend VectorBase.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // protected long start = 0L;
    protected long start = 0L;

    // CircularVectorBase()
    public CircularVectorBase() {
        super();
    }

    // CircularVectorBase(Natural inisize)
    public CircularVectorBase(Natural inisize) {
        super(inisize);
    }

    // CircularVectorBase(TraversableContainer<?, Data> con)
    public CircularVectorBase(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Specific member functions of CircularVectorBase */
    /* ************************************************************************ */

    // ArrayAlloc
    @Override
    protected void ArrayAlloc(Natural dim) {
        super.ArrayAlloc(dim);
        start = 0L;
    }

    /* ************************************************************************ */
    /* Override specific member functions from ReallocableContainer */
    /* ************************************************************************ */

    // Realloc
    @Override
    public void Realloc(Natural newsize) {
        if (newsize == null)
            throw new NullPointerException("Naturals can't be null");

        Data tmp[] = arr;
        long tmpstart = start;
        ArrayAlloc(newsize);
        int min = Math.min(arr.length, tmp.length);

        for (int i = 0; i < min; i++) {
            arr[i] = tmp[(int) ((tmpstart + i) % tmp.length)];
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // GetAt
    @Override
    public Data GetAt(Natural pos) {
        return arr[(int) ((start + ExcIfOutOfBound(pos)) % arr.length)];
    }

    /* ************************************************************************ */
    /* Override specific member functions from MutableSequence */
    /* ************************************************************************ */

    // SetAt
    @Override
    public void SetAt(Data dat, Natural pos) {
        arr[(int) ((start + ExcIfOutOfBound(pos)) % arr.length)] = dat;
    }

    /* ************************************************************************ */
    /* Specific member functions of Vector */
    /* ************************************************************************ */

    // ShiftLeft
    @Override
    public void ShiftLeft(Natural pos, Natural num) {
        if (num.IsNotZero()) {
            long lpos = pos.ToLong();
            long step = num.ToLong();
            long size = Size().ToLong();

            if (lpos >= size || step >= size || lpos > step && lpos - step >= size - lpos) {
                super.ShiftLeft(pos, num);
                return;
            }

            long newstart = (start + step + arr.length) % arr.length;
            long count = Math.max(0L, lpos - step);
            long rdr = (start + count - 1 + arr.length) % arr.length;
            long wrt = (newstart + count - 1 + arr.length) % arr.length;

            for (long i = 0; i < count; i++) {
                arr[(int) wrt] = arr[(int) rdr];
                rdr = (rdr - 1 + arr.length) % arr.length;
                wrt = (wrt - 1 + arr.length) % arr.length;
            }

            start = newstart;

            wrt = (start - step + size) % arr.length;
            for (long i = 0; i < step; i++) {
                arr[(int) wrt] = null;
                wrt = (wrt + 1) % arr.length;
            }
        }
    }

    // ShiftRight
    @Override
    public void ShiftRight(Natural pos, Natural num) {
        if (num.IsNotZero()) {
            long lpos = pos.ToLong();
            long step = num.ToLong();
            long size = Size().ToLong();

            if (lpos >= size || step >= size - lpos || lpos >= size - lpos - step) {
                super.ShiftRight(pos, num);
                return;
            }

            long newstart = (start - step + arr.length) % arr.length;
            long rdr = start;
            long wrt = newstart;

            for (long i = 0; i < lpos; i++) {
                arr[(int) wrt] = arr[(int) rdr];
                rdr = (rdr + 1) % arr.length;
                wrt = (wrt + 1) % arr.length;
            }

            while (wrt != rdr) {
                arr[(int) wrt] = null;
                wrt = (wrt + 1) % arr.length;
            }

            start = newstart;
        }
    }
}
