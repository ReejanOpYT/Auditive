package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tx5 implements ListIterator, se3 {
    public final /* synthetic */ byte i = 1;
    public final Object m;
    public final /* synthetic */ Object n;

    public tx5(d14 d14Var, int i) {
        this.n = d14Var;
        this.m = ((List) d14Var.m).listIterator(on0.G0(i, d14Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.i) {
            case 0:
                ListIterator listIterator = (ListIterator) this.m;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            case 1:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((ys5) obj).i < ((mw6) this.n).o - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            case 1:
                return ((ListIterator) obj).hasNext();
            default:
                return ((ys5) obj).i >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                ys5 ys5Var = (ys5) obj;
                int i = ys5Var.i + 1;
                mw6 mw6Var = (mw6) this.n;
                j90.a0(i, mw6Var.o);
                ys5Var.i = i;
                return mw6Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        byte b = this.i;
        Object obj = this.n;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((ux5) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((d14) obj).size();
                break;
            default:
                return ((ys5) obj2).i + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                ys5 ys5Var = (ys5) obj;
                int i = ys5Var.i;
                mw6 mw6Var = (mw6) this.n;
                j90.a0(i, mw6Var.o);
                ys5Var.i = i - 1;
                return mw6Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        byte b = this.i;
        Object obj = this.n;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((ux5) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((d14) obj).size();
                break;
            default:
                return ((ys5) obj2).i;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                ((ListIterator) this.m).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.i) {
            case 0:
                ((ListIterator) this.m).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public tx5(ux5 ux5Var, int i) {
        this.n = ux5Var;
        this.m = ux5Var.i.listIterator(on0.G0(i, ux5Var));
    }

    public tx5(ys5 ys5Var, mw6 mw6Var) {
        this.m = ys5Var;
        this.n = mw6Var;
    }
}
