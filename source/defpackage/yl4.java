package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yl4 implements ListIterator, se3 {
    public final /* synthetic */ byte i;
    public final List m;
    public int n;

    public yl4(List list, int i, byte b) {
        this.i = b;
        switch (b) {
            case 1:
                this.m = list;
                this.n = i;
                break;
            default:
                this.m = list;
                this.n = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                int i = this.n + 1;
                this.n = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.n, obj);
                this.n++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                return this.n < list.size() - 1;
            default:
                return this.n < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.i) {
            case 0:
                return this.n >= 0;
            default:
                return this.n > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                int i = this.n + 1;
                this.n = i;
                return list.get(i);
            default:
                int i2 = this.n;
                this.n = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.i) {
            case 0:
                return this.n + 1;
            default:
                return this.n;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                int i = this.n;
                this.n = i - 1;
                return list.get(i);
            default:
                int i2 = this.n - 1;
                this.n = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.i) {
            case 0:
                return this.n;
            default:
                return this.n - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                list.remove(this.n);
                this.n--;
                break;
            default:
                int i = this.n - 1;
                this.n = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                list.set(this.n, obj);
                break;
            default:
                list.set(this.n, obj);
                break;
        }
    }
}
