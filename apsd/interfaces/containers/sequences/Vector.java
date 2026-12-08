package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ReallocableContainer;
import apsd.interfaces.containers.base.TraversableContainer;

public interface Vector<T extends Vector<T, Data>, Data> extends ReallocableContainer<T>, MutableSequence<T, Data> {
    // Must extend ReallocableContainer and MutableSequence.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Vector                                      */
    /* ************************************************************************ */

    // ShiftLeft
    default void ShiftLeft(Natural srt, Natural end, Natural num) {
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("Naturals can't be null.");
        }

        if (num.IsNotZero() && srt.compareTo(end) < 0) {
            if (end.compareTo(Size()) <= 0) {
                long lsrt = srt.ToLong();
                long lend = end.ToLong();
                long lnum = num.ToLong();

                long wrt = lsrt - lnum;
                if (wrt < 0) wrt = 0;
                
                long rdr = wrt + lnum;

                for (; rdr < lend; rdr++, wrt++) {
                    SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));
                }
                for (; wrt < lend; wrt++) {
                    SetAt(null, Natural.Of(wrt));
                }
            }
        }
    }

    default void ShiftLeft(Natural pos, Natural num) {
        ShiftLeft(pos, Size(), num);
    }

    default void ShiftLeft(Natural pos) {
        ShiftLeft(pos, Natural.ONE);
    }

    // ShiftFirstLeft
    default void ShiftFirstLeft() {
        ShiftLeft(Natural.ZERO);
    }

    // ShiftLastLeft
    default void ShiftLastLeft() {
        if (IsEmpty()) {
            ShiftLeft(Natural.ZERO);
        } else {
            ShiftLeft(Size().Decrement());
        }
    }

    // ShiftRight
    default void ShiftRight(Natural srt, Natural end, Natural num) {
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("Naturals can't be null.");
        }

        if (num.IsNotZero() && srt.compareTo(end) < 0) {
            Natural size = Size();
            if (end.compareTo(size) <= 0) {
                long lsrt = srt.ToLong();
                long lend = end.ToLong();
                long lnum = num.ToLong();
                long lsize = size.ToLong();

                long wrt = lend + lnum - 1;
                if (wrt >= lsize) wrt = lsize - 1;
                
                long rdr = wrt - lnum;

                for (; rdr >= lsrt; rdr--, wrt--) {
                    SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));
                }
                for (; wrt >= lsrt; wrt--) {
                    SetAt(null, Natural.Of(wrt));
                }
            }
        }
    }

    default void ShiftRight(Natural pos, Natural num) {
        ShiftRight(pos, Size(), num);
    }

    default void ShiftRight(Natural pos) {
            ShiftRight(pos, Natural.ONE);
    }

    // ShiftFirstRight
    default void ShiftFirstRight() {
        ShiftRight(Natural.ZERO);
    }

    // ShiftLastRight
    default void ShiftLastRight() {
        if (IsEmpty()) {
            ShiftRight(Natural.ZERO);
        } else {
            ShiftRight(Size().Decrement());
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    // Size
    @Override
    default Natural Size() {
        return ReallocableContainer.super.Size();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // SubSequence
    @Override
    default T SubSequence(Natural from, Natural to) {
        if (from == null || to == null) {
            throw new NullPointerException("Naturals can't be null");
        }

        T seq = Empty();

        if (from.compareTo(to) <= 0 && to.compareTo(Size()) < 0) {
            long lfrom = from.ToLong();
            long lto = to.ToLong();
            seq.Realloc(Natural.Of(lto - lfrom + 1));
            for (int rdr = (int) lfrom, wrt = 0; rdr <= lto; rdr++, wrt++) {
                seq.SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));
            }
        }
        return seq;
    }
}
