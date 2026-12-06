package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 extends AbstractCollection {
    public final /* synthetic */ byte i;
    public final Object m;

    public b2(n1 n1Var) {
        this.i = (byte) 2;
        this.m = n1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                ((gh4) obj).b();
                break;
            case 1:
                ((op0) obj).clear();
                break;
            default:
                ((n1) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        byte b = this.i;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                Iterator it = ((gh4) obj2).a().values().iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((n1) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.i) {
            case 2:
                return ((n1) this.m).isEmpty();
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
                return new k1((gh4) obj);
            case 1:
                op0 op0Var = (op0) obj;
                Map mapB = op0Var.b();
                return mapB != null ? mapB.values().iterator() : new lp0(op0Var, (byte) 2);
            default:
                return new q04(((n1) obj).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.i) {
            case 2:
                n1 n1Var = (n1) this.m;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : n1Var.entrySet()) {
                        if (be1.T(obj, entry.getValue())) {
                            n1Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.i) {
            case 2:
                n1 n1Var = (n1) this.m;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : n1Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return n1Var.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.i) {
            case 2:
                n1 n1Var = (n1) this.m;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : n1Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return n1Var.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((gh4) obj).p;
            case 1:
                return ((op0) obj).size();
            default:
                return ((n1) obj).n.size();
        }
    }

    public /* synthetic */ b2(Serializable serializable, byte b) {
        this.i = b;
        this.m = serializable;
    }
}
