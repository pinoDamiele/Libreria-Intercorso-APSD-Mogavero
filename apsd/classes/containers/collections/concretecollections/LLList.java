package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Concrete list implementation on linked-list. */
public class LLList<Data> extends LLChainBase<LLList<Data>, Data> implements List<LLList<Data>, Data> {
    // Must extend LLChainBase.
    // Must implement List.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // LLList()
    public LLList() {
        super();
    }

    // LLList(TraversableContainer<?, Data> con)
    public LLList(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Empty
    @Override
    public LLList<Data> Empty() {
        return new LLList<>();
    }

    /* ************************************************************************ */
    /* Override specific member functions from MutableIterableContainer */
    /* ************************************************************************ */

    // FIterator
    @Override
    public MutableForwardIterator<Data> FIterator() {
        return new ListFIterator();
    }

    // BIterator
    @Override
    public MutableBackwardIterator<Data> BIterator() {
        return new ListBIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from MutableSequence */
    /* ************************************************************************ */

    // SetAt
    @Override
    public void SetAt(Data dat, Natural pos) {
        if (dat == null)
            return;
        List.super.SetAt(dat, pos);
    }

    // SetFirst
    @Override
    public void SetFirst(Data dat) {
        if (dat == null)
            return;
        if (headref.IsNull()) {
            throw new IndexOutOfBoundsException("Head can't be null");
        }

        headref.Get().Set(dat);
    }

    // SetLast
    @Override
    public void SetLast(Data dat) {
        if (dat == null)
            return;
        if (tailref.IsNull()) {
            throw new IndexOutOfBoundsException("Tail can't be null");
        }

        tailref.Get().Set(dat);
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableAtSequence */
    /* ************************************************************************ */

    // InsertAt
    @Override
    public void InsertAt(Data dat, Natural pos) {
        if (dat == null)
            return;
        if (pos == null)
            throw new NullPointerException("Naturals can't be null");

        long lpos = pos.ToLong();
        if (lpos > size.ToLong())
            throw new IndexOutOfBoundsException("Index out of bounds");

        if (lpos == size.ToLong()) {
            InsertLast(dat);
        } else if (lpos == 0L) {
            InsertFirst(dat);
        } else {
            ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
            itr.Next(lpos);
            Box<LLNode<Data>> curr = itr.GetCurrent();
            curr.Set(new LLNode<>(dat, curr.Get()));
            size.Increment();
        }

    }

    // InsertFirst
    @Override
    public void InsertFirst(Data dat) {
        if (dat == null)
            return;
        LLNode<Data> newnode = new LLNode<>(dat, headref.Get());
        headref.Set(newnode);
        if (tailref.IsNull()) {
            tailref.Set(newnode);
        }
        size.Increment();
    }

    // InsertLast
    @Override
    public void InsertLast(Data dat) {
        if (dat == null)
            return;
        LLNode<Data> newnode = new LLNode<>(dat, null);
        if (tailref.IsNull()) {
            headref.Set(newnode);
        } else {
            tailref.Get().SetNext(newnode);
        }

        tailref.Set(newnode);
        size.Increment();
    }

}
