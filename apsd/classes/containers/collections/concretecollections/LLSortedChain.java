package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;
import apsd.interfaces.containers.iterators.ForwardIterator;

/** Object: Concrete sorted chain implementation on linked-list. */
public class LLSortedChain<Data extends Comparable<? super Data>> extends LLChainBase<LLSortedChain<Data>, Data>
        implements SortedChain<LLSortedChain<Data>, Data> {
    // Must extend LLChainBase.
    // Must implement SortedChain.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // LLSortedChain()
    public LLSortedChain() {
        super();
    }

    // LLSortedChain(LLSortedChain<Data> chn)
    public LLSortedChain(LLSortedChain<Data> chn) {
        super(chn);
    }

    // LLSortedChain(TraversableContainer<?, Data> con)
    public LLSortedChain(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Empty
    @Override
    public LLSortedChain<Data> Empty() {
        return new LLSortedChain<>();
    }

    /* ************************************************************************ */
    /* Specific member functions of LLSortedChain */
    /* ************************************************************************ */

    // PredFind
    protected LLNode<Data> PredFind(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        LLNode<Data> pred = null;

        while (len > 0) {
            long mid = len / 2;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }
            LLNode<Data> node = next.Get();
            if (node.Get().compareTo(dat) < 0) {
                pred = node;
                cur = node.GetNext();
                len = len - mid - 1;
            } else {
                len = mid;
            }
        }

        return pred;
    }

    // PredPredFind
    protected LLNode<Data> PredPredFind(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        LLNode<Data> prev = null;
        LLNode<Data> predpred = null;

        while (len > 0) {
            long mid = len / 2;
            LLNode<Data> prevNext = prev;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                prevNext = next.Get();
                next = prevNext.GetNext();
            }
            LLNode<Data> node = next.Get();
            if (node.Get().compareTo(dat) < 0) {
                predpred = prevNext;
                prev = node;
                cur = node.GetNext();
                len = len - mid - 1;
            } else {
                len = mid;
            }
        }

        return predpred;
    }

    // PredSuccFind
    protected LLNode<Data> PredSuccFind(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        LLNode<Data> pred = null;

        while (len > 0) {
            long mid = len / 2;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            LLNode<Data> node = next.Get();
            if (node.Get().compareTo(dat) <= 0) {
                pred = node;
                cur = node.GetNext();
                len = len - mid - 1;
            } else {
                len = mid;
            }
        }

        return pred;
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableContainer */
    /* ************************************************************************ */

    // Insert
    @Override
    public boolean Insert(Data dat) {
        if (dat == null)
            return false;
        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> cur = (pred == null ? headref : pred.GetNext());
        LLNode<Data> newnode = new LLNode<>(dat, cur.Get());
        cur.Set(newnode);
        if (tailref.Get() == pred) {
            tailref.Set(newnode);
        }
        size.Increment();
        return true;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableContainer */
    /* ************************************************************************ */

    // Remove
    @Override
    public boolean Remove(Data dat) {
        if (dat == null)
            return false;

        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> cur = (pred == null ? headref : pred.GetNext());
        LLNode<Data> node = cur.Get();

        if (node != null && node.Get().equals(dat)) {
            cur.Set(node.GetNext().Get());
            if (tailref.Get() == node) {
                tailref.Set(pred);
            }
            size.Decrement();
            return true;
        }

        return false;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // Search
    @Override
    public Natural Search(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        long pos = 0;

        while (len > 0) {
            long mid = len / 2;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            Data elm = next.Get().Get();
            int cmp = elm.compareTo(dat);

            if (cmp == 0) {
                return Natural.Of(pos + mid);
            } else if (cmp < 0) {
                cur = next.Get().GetNext();
                pos += mid + 1;
                len -= mid + 1;
            } else {
                len = mid;
            }
        }

        return null;
    }

    /* ************************************************************************ */
    /* Override specific member functions from SortedSequence */
    /* ************************************************************************ */

    // SearchPredecessor
    @Override
    public Natural SearchPredecessor(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        long pos = 0;
        long best = -1L;

        while (len > 0) {
            long mid = len / 2;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            Data elm = next.Get().Get();
            if (elm.compareTo(dat) < 0) {
                best = pos + mid;
                cur = next.Get().GetNext();
                pos += mid + 1;
                len -= mid + 1;
            } else {
                len = mid;
            }
        }
        return (best >= 0 ? Natural.Of(best) : null);
    }

    // SearchSuccessor
    @Override
    public Natural SearchSuccessor(Data dat) {
        if (dat == null)
            return null;

        Box<LLNode<Data>> cur = headref;
        long len = size.ToLong();
        long pos = 0;
        long best = -1L;

        while (len > 0) {
            long mid = len / 2;
            Box<LLNode<Data>> next = cur;
            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            Data elm = next.Get().Get();
            if (elm.compareTo(dat) > 0) {
                best = pos + mid;
                len = mid;
            } else {
                cur = next.Get().GetNext();
                pos += mid + 1;
                len -= mid + 1;
            }
        }
        return (best >= 0 ? Natural.Of(best) : null);
    }

    /* ************************************************************************ */
    /* Override specific member functions from OrderedSet */
    /* ************************************************************************ */

    // Predecessor
    @Override
    public Data Predecessor(Data dat) {
        if (dat == null || headref.IsNull())
            return null;

        LLNode<Data> pred = PredFind(dat);
        return (pred != null ? pred.Get() : null);
    }

    // RemovePredecessor
    @Override
    public void RemovePredecessor(Data dat) {
        PredecessorNRemove(dat);
    }

    // PredecessorNRemove
    @Override
    public Data PredecessorNRemove(Data dat) {
        if (dat == null || headref.IsNull())
            return null;

        LLNode<Data> predpred = PredPredFind(dat);
        Box<LLNode<Data>> cur = (predpred == null ? headref : predpred.GetNext());
        LLNode<Data> node = cur.Get();

        if (node == null || node.Get().compareTo(dat) >= 0)
            return null;

        cur.Set(node.GetNext().Get());
        if (tailref.Get() == node) {
            tailref.Set(predpred);
        }

        size.Decrement();
        return node.Get();
    }

    // Successor
    @Override
    public Data Successor(Data dat) {
        if (dat == null || headref.IsNull())
            return null;

        LLNode<Data> pred = PredSuccFind(dat);
        Box<LLNode<Data>> cur = (pred == null ? headref : pred.GetNext());

        return (!cur.IsNull() ? cur.Get().Get() : null);
    }

    // RemoveSuccessor
    @Override
    public void RemoveSuccessor(Data dat) {
        SuccessorNRemove(dat);
    }

    // SuccessorNRemove
    @Override
    public Data SuccessorNRemove(Data dat) {
        if (dat == null || headref.IsNull())
            return null;

        LLNode<Data> pred = PredSuccFind(dat);
        Box<LLNode<Data>> cur = (pred == null ? headref : pred.GetNext());
        LLNode<Data> node = cur.Get();

        if (node == null)
            return null;

        cur.Set(node.GetNext().Get());
        if (tailref.Get() == node) {
            tailref.Set(pred);
        }

        size.Decrement();
        return node.Get();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Chain */
    /* ************************************************************************ */

    // InsertIfAbsent
    @Override
    public boolean InsertIfAbsent(Data dat) {
        if (dat == null)
            return false;

        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> cur = (pred == null ? headref : pred.GetNext());
        LLNode<Data> node = cur.Get();
        if (node != null && node.Get().equals(dat))
            return false;

        LLNode<Data> newnode = new LLNode<>(dat, node);
        cur.Set(newnode);
        if (tailref.Get() == pred) {
            tailref.Set(newnode);
        }
        size.Increment();

        return true;
    }

    // RemoveOccurrences
    @Override
    public void RemoveOccurrences(Data dat) {
        if (dat == null || headref.IsNull())
            return;

        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> startBox = (pred == null ? headref : pred.GetNext());
        LLNode<Data> first = startBox.Get();
        if (first == null || !first.Get().equals(dat))
            return;

        LLNode<Data> last = PredSuccFind(dat);
        LLNode<Data> after = last.GetNext().Get();
        LLNode<Data> scan = first;

        while (scan != after) {
            size.Decrement();
            scan = scan.GetNext().Get();
        }

        startBox.Set(after);
        if (tailref.Get() == last) {
            tailref.Set(pred);
        }
    }
}
