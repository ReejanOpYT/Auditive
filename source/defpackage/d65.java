package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d65 extends e2 {
    public final /* synthetic */ byte i;
    public final b65 m;

    public /* synthetic */ d65(b65 b65Var, byte b) {
        this.i = b;
        this.m = b65Var;
    }

    @Override // defpackage.e2
    public final int a() {
        byte b = this.i;
        b65 b65Var = this.m;
        switch (b) {
            case 0:
                break;
        }
        return b65Var.q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.i;
        b65 b65Var = this.m;
        switch (b) {
            case 0:
                b65Var.clear();
                break;
            default:
                b65Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    b65 b65Var = this.m;
                    Object obj2 = b65Var.get(key);
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && b65Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.m.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.i;
        b65 b65Var = this.m;
        switch (b) {
            case 0:
                return new e65(b65Var);
            default:
                bg7[] bg7VarArr = new bg7[8];
                for (int i = 0; i < 8; i++) {
                    bg7VarArr[i] = new cg7((byte) 1);
                }
                return new f65(b65Var, bg7VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.m.remove(entry.getKey(), entry.getValue());
            default:
                b65 b65Var = this.m;
                if (!b65Var.containsKey(obj)) {
                    return false;
                }
                b65Var.remove(obj);
                return true;
        }
    }
}
