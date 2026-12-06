package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hl {
    public final fh7 a;
    public final Object b;
    public final long c;
    public final qf2 d;
    public final r35 e;
    public ol f;
    public long g;
    public long h = Long.MIN_VALUE;
    public final r35 i = jm6.k(Boolean.TRUE);

    public hl(Object obj, fh7 fh7Var, ol olVar, long j, Object obj2, long j2, qf2 qf2Var) {
        this.a = fh7Var;
        this.b = obj2;
        this.c = j2;
        this.d = qf2Var;
        this.e = jm6.k(obj);
        this.f = o90.q(olVar);
        this.g = j;
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.b();
    }

    public final Object b() {
        return this.a.b.invoke(this.f);
    }
}
