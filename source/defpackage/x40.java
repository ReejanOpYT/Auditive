package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x40 implements b76 {
    public final z40 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public x40(z40 z40Var, long j, long j2, long j3, long j4, long j5) {
        this.a = z40Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        d76 d76Var = new d76(j, y40.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new a76(d76Var, d76Var);
    }

    @Override // defpackage.b76
    public final long i() {
        return this.b;
    }
}
