package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ke7 {
    public final long a;
    public final long b;
    public final boolean c;

    public ke7(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final ke7 a(ke7 ke7Var) {
        return new ke7(pv4.e(this.a, ke7Var.a), Math.max(this.b, ke7Var.b), this.c || ke7Var.c);
    }
}
