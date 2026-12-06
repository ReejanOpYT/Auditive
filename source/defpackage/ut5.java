package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ut5 extends p23 {
    public final transient wt5 o;
    public final transient vt5 p;

    public ut5(wt5 wt5Var, vt5 vt5Var) {
        this.o = wt5Var;
        this.p = vt5Var;
    }

    @Override // defpackage.p23, defpackage.g23
    public final m23 a() {
        return this.p;
    }

    @Override // defpackage.g23
    public final int b(int i, Object[] objArr) {
        return this.p.b(i, objArr);
    }

    @Override // defpackage.g23, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.o.get(obj) != null;
    }

    @Override // defpackage.g23
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public final mj7 iterator() {
        return this.p.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.o.q;
    }
}
