package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<T extends LLChainBase<T, Data>, Data> implements Chain<T, Data> {
    // Must implement Chain.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // protected final MutableNatural size = new MutableNatural();
    protected final MutableNatural size = new MutableNatural();

    // protected final Box<LLNode<Data>> headref = new Box<>();
    protected final Box<LLNode<Data>> headref = new Box<>();

    // protected final Box<LLNode<Data>> tailref = new Box<>();
    protected final Box<LLNode<Data>> tailref = new Box<>();

    // LLChainBase()
    protected LLChainBase() {
        size.Zero();
    }

    // LLChainBase(TraversableContainer<?, Data> con)
    protected LLChainBase(TraversableContainer<?, Data> con) {
        AllInserted(con);
    }

    /* ************************************************************************ */
    /* Specific member functions of LLChainBase */
    /* ************************************************************************ */

    // ListFRefIterator
    protected class ListFRefIterator implements ForwardIterator<Box<LLNode<Data>>> {
        protected Box<LLNode<Data>> cur = headref;

        public ListFRefIterator() {
        }

        public ListFRefIterator(Box<LLNode<Data>> ref) {
            cur = ref;
        }

        @Override
        public boolean IsValid() {
            return !cur.IsNull();
        }

        @Override
        public void Reset() {
            cur = headref;
        }

        @Override
        public Box<LLNode<Data>> GetCurrent() {
            if (!IsValid())
                throw new NullPointerException("Puntatore a null");

            return cur;
        }

        @Override
        public Box<LLNode<Data>> DataNNext() {
            if (!IsValid())
                throw new NullPointerException("Puntatore a null");
            Box<LLNode<Data>> box = cur;
            cur = cur.Get().GetNext();
            return box;
        }
    }

    // FRefIterator
    protected ForwardIterator<Box<LLNode<Data>>> FRefIterator() {
        return new ListFRefIterator();
    }

    // ListBRefIterator
    protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>> {
        protected long cur = -1L;
        protected Vector<Box<LLNode<Data>>> arr = null;

        public ListBRefIterator() {
            Reset();
        }

        public ListBRefIterator(ListBRefIterator ref) {
            cur = ref.cur;
            arr = (ref.arr != null) ? new Vector<>(ref.arr) : null;
        }

        @Override
        public boolean IsValid() {
            return cur >= 0 && cur < Size().ToLong();
        }

        @Override
        public void Reset() {
            cur = -1L;
            if (Size().IsZero()) {
                arr = null;
                return;
            }
            arr = new Vector<>(Size());
            ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
            while (itr.IsValid()) {
                arr.SetAt(itr.DataNNext(), Natural.Of(++cur));
            }
        }

        @Override
        public Box<LLNode<Data>> GetCurrent() {
            if (!IsValid())
                throw new NullPointerException("Pointers can't be null");

            return arr.GetAt(Natural.Of(cur));
        }

        @Override
        public Box<LLNode<Data>> DataNPrev() {
            if (!IsValid())
                throw new NullPointerException("Pointers can't be null");
            return arr.GetAt(Natural.Of(cur--));
        }
    }

    // BRefIterator
    protected BackwardIterator<Box<LLNode<Data>>> BRefIterator() {
        return new ListBRefIterator();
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
        size.Zero();
        headref.Set(null);
        tailref.Set(null);
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableContainer */
    /* ************************************************************************ */

    // Remove
    @Override
    public boolean Remove(Data dat) {
        if (dat == null) {
            return false;
        }

        final Box<LLNode<Data>> prev = new Box<>();
        return FRefIterator().ForEachForward(box -> {
            LLNode<Data> node = box.Get();

            if (node.Get().equals(dat)) {
                box.Set(node.GetNext().Get());
                if (tailref.Get() == node) {
                    tailref.Set(prev.Get());
                }
                size.Decrement();
                return true;
            }
            prev.Set(node);
            return false;
        });
    }

    /* ************************************************************************ */
    /* Override specific member functions from IterableContainer */
    /* ************************************************************************ */

    // ListFIterator
    protected class ListFIterator implements MutableForwardIterator<Data> {
        protected final ForwardIterator<Box<LLNode<Data>>> itr;

        public ListFIterator() {
            itr = FRefIterator();
        }

        public ListFIterator(ListFIterator itr1) {
            itr = itr1.itr;
        }

        @Override
        public boolean IsValid() {
            return itr.IsValid();
        }

        @Override
        public void Reset() {
            itr.Reset();
        }

        @Override
        public Data GetCurrent() {
            return itr.GetCurrent().Get().Get();
        }

        @Override
        public Data DataNNext() {
            return itr.DataNNext().Get().Get();
        }

        @Override
        public void SetCurrent(Data dat) {
            if (dat == null)
                throw new NullPointerException("Datas can't be null");
            itr.GetCurrent().Get().Set(dat);
        }
    }

    // FIterator
    @Override
    public ForwardIterator<Data> FIterator() {
        return new ListFIterator();
    }

    // ListBIterator
    protected class ListBIterator implements MutableBackwardIterator<Data> {
        protected final BackwardIterator<Box<LLNode<Data>>> itr;

        public ListBIterator() {
            itr = BRefIterator();
        }

        public ListBIterator(ListBIterator itr1) {
            itr = itr1.itr;
        }

        @Override
        public boolean IsValid() {
            return itr.IsValid();
        }

        @Override
        public void Reset() {
            itr.Reset();
        }

        @Override
        public Data GetCurrent() {
            return itr.GetCurrent().Get().Get();
        }

        @Override
        public Data DataNPrev() {
            return itr.DataNPrev().Get().Get();
        }

        @Override
        public void SetCurrent(Data dat) {
            if (dat == null)
                throw new NullPointerException("Datas can't be null");
            itr.GetCurrent().Get().Set(dat);
        }
    }

    // BIterator
    @Override
    public BackwardIterator<Data> BIterator() {
        return new ListBIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // GetFirst
    @Override
    public Data GetFirst() {
        ExcIfOutOfBound(Natural.ZERO);
        return headref.Get().Get();
    }

    // GetLast
    @Override
    public Data GetLast() {
        ExcIfOutOfBound(Natural.ZERO);
        return tailref.Get().Get();
    }

    // SubSequence
    @Override
    public T SubSequence(Natural from, Natural to) {
        long lfrom = ExcIfOutOfBound(from);
        long lto = ExcIfOutOfBound(to);

        T sub = Empty();

        if (lfrom <= lto) {
            Box<Long> curIdx = new Box<>(0L);
            TraverseForward(dat -> {
                long i = curIdx.Get();
                if (i > lto)
                    return true;
                if (i >= lfrom)
                    sub.Insert(dat);
                curIdx.Set(i + 1);
                return false;
            });
        }

        return sub;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence */
    /* ************************************************************************ */

    // RemoveFirst
    @Override
    public void RemoveFirst() {
        FirstNRemove();
    }

    // RemoveLast
    @Override
    public void RemoveLast() {
        LastNRemove();
    }

    // AtNRemove
    @Override
    public Data AtNRemove(Natural pos) {
        long lpos = ExcIfOutOfBound(pos);

        if (lpos == 0L) {
            return FirstNRemove();
        }
        if (lpos == Size().ToLong() - 1L) {
            return LastNRemove();
        }

        ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
        itr.Next(lpos);

        Box<LLNode<Data>> box = itr.GetCurrent();
        LLNode<Data> node = box.Get();
        Data dat = node.Get();
        box.Set(node.GetNext().Get());
        size.Decrement();

        return dat;
    }

    // FirstNRemove
    @Override
    public Data FirstNRemove() {
        ExcIfOutOfBound(Natural.ZERO);

        LLNode<Data> node = headref.Get();
        Data dat = node.Get();

        if (tailref.Get() == node) {
            headref.Set(null);
            tailref.Set(null);
        } else {
            headref.Set(node.GetNext().Get());
        }

        size.Decrement();
        return dat;
    }

    // LastNRemove
    @Override
    public Data LastNRemove() {
        ExcIfOutOfBound(Natural.ZERO);
        if (headref.Get() == tailref.Get()) {
            return FirstNRemove();
        }
        BackwardIterator<Box<LLNode<Data>>> itr = BRefIterator();
        Box<LLNode<Data>> last = itr.DataNPrev();
        Data dat = last.Get().Get();

        last.Set(null);
        tailref.Set(itr.GetCurrent().Get());
        size.Decrement();

        return dat;
    }
    /* ************************************************************************ */
    /* Override specific member functions from Collection */
    /* ************************************************************************ */

    // Filter
    @Override
    public boolean Filter(Predicate<Data> fun) {
        if (fun == null)
            return false;
        long oldsize = size.ToLong();
        ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
        LLNode<Data> prev = null;

        while (itr.IsValid()) {
            Box<LLNode<Data>> box = itr.GetCurrent();
            LLNode<Data> node = box.Get();

            if (fun.Apply(node.Get())) {
                prev = node;
                itr.Next();
            } else {
                box.Set(node.GetNext().Get());
                if (tailref.Get() == node) {
                    tailref.Set(prev);
                }
                size.Decrement();
            }
        }
        return oldsize != size.ToLong();
    }
}
