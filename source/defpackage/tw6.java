package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tw6 implements Collection, se3 {
    public final /* synthetic */ byte i = 0;
    public final Object m;

    public tw6() {
        int i = nz4.a;
        this.m = new cm4(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.i) {
            case 0:
                return ((cm4) this.m).a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.i) {
            case 0:
                ((cm4) this.m).b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.i;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return ((cm4) obj2).c(obj);
            default:
                return ((jm4) obj2).d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((cm4) obj).c(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                collection.getClass();
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        if (!((jm4) obj).d(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((cm4) obj).g == 0;
            default:
                return ((jm4) obj).i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.i) {
            case 0:
                return new uk2(new em4((cm4) this.m));
            default:
                return ad1.B(new fv1(this, null, (byte) 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.i) {
            case 0:
                return ((cm4) this.m).g(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.i) {
            case 0:
                return ((cm4) this.m).g(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.i) {
            case 0:
                return ((cm4) this.m).i(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((cm4) obj).g;
            default:
                return ((jm4) obj).e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.i) {
            case 0:
                break;
            default:
                objArr.getClass();
                break;
        }
        return ua3.u0(this, objArr);
    }

    public tw6(jm4 jm4Var) {
        this.m = jm4Var;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.i) {
            case 0:
                break;
        }
        return ua3.t0(this);
    }
}
