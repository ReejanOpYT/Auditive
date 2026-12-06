package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x78 extends t78 {
    public final transient a88 q;
    public final transient Object[] r;
    public final transient int s;

    public x78(a88 a88Var, Object[] objArr, int i) {
        super((byte) 1);
        this.q = a88Var;
        this.r = objArr;
        this.s = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.q.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.i38
    public final int f(Object[] objArr) {
        r78 r78VarJ = this.o;
        if (r78VarJ == null) {
            r78VarJ = j();
            this.o = r78VarJ;
        }
        return r78VarJ.f(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        r78 r78VarJ = this.o;
        if (r78VarJ == null) {
            r78VarJ = j();
            this.o = r78VarJ;
        }
        return r78VarJ.listIterator(0);
    }

    public final r78 j() {
        return new w78(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s;
    }
}
