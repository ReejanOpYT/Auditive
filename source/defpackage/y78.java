package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y78 extends t78 {
    public final transient a88 q;
    public final transient z78 r;

    public y78(a88 a88Var, z78 z78Var) {
        super((byte) 1);
        this.q = a88Var;
        this.r = z78Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.q.get(obj) != null;
    }

    @Override // defpackage.i38
    public final int f(Object[] objArr) {
        return this.r.f(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.r.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.q.q;
    }
}
