package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 extends AbstractCollection implements Collection, te3 {
    public final /* synthetic */ byte i;
    public final Object m;

    public hg0(ig0 ig0Var) {
        this.i = (byte) 0;
        this.m = ig0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.i) {
            case 0:
                obj.getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.i) {
            case 1:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 1:
                ((a04) obj).clear();
                break;
            case 2:
                ((b65) obj).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        byte b = this.i;
        Object obj2 = this.m;
        switch (b) {
            case 1:
                return ((a04) obj2).containsValue(obj);
            case 2:
                return ((b65) obj2).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.i) {
            case 1:
                return ((a04) this.m).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new eg0((ig0) obj, (byte) 2);
            case 1:
                return new xz3((a04) obj, (byte) 2);
            default:
                b65 b65Var = (b65) obj;
                bg7[] bg7VarArr = new bg7[8];
                for (int i = 0; i < 8; i++) {
                    bg7VarArr[i] = new cg7((byte) 2);
                }
                return new f65(b65Var, bg7VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.i) {
            case 1:
                a04 a04Var = (a04) this.m;
                a04Var.c();
                int iH = a04Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                a04Var.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.i) {
            case 1:
                collection.getClass();
                ((a04) this.m).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.i) {
            case 1:
                collection.getClass();
                ((a04) this.m).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((ig0) obj).n;
            case 1:
                return ((a04) obj).t;
            default:
                return ((b65) obj).q;
        }
    }

    public /* synthetic */ hg0(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }
}
