package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x20 implements i34 {
    public final long i;
    public final long m;
    public long n;

    public x20(long j, long j2) {
        this.i = j;
        this.m = j2;
        this.n = j - 1;
    }

    public final void a() {
        long j = this.n;
        if (j < this.i || j > this.m) {
            hs6.l();
        }
    }

    @Override // defpackage.i34
    public final boolean next() {
        long j = this.n + 1;
        this.n = j;
        return !(j > this.m);
    }
}
