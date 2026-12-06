package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class en7 implements an7 {
    public final int i;
    public final zm7 m;
    public final av5 n;
    public final long o;
    public final long p;

    public en7(int i, zm7 zm7Var, av5 av5Var, long j) {
        this.i = i;
        this.m = zm7Var;
        this.n = av5Var;
        if (i < 1) {
            ed0.j("Iterations count can't be less than 1");
            throw null;
        }
        this.o = ((long) (zm7Var.y() + zm7Var.r())) * 1000000;
        this.p = j * 1000000;
    }

    public final long b(long j) {
        long j2 = j + this.p;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.o;
        long jMin = Math.min(j2 / j3, ((long) this.i) - 1);
        return (this.n == av5.i || jMin % 2 == 0) ? j2 - (jMin * j3) : ((jMin + 1) * j3) - j2;
    }

    @Override // defpackage.xm7
    public final long c(ol olVar, ol olVar2, ol olVar3) {
        return (((long) this.i) * this.o) - this.p;
    }

    public final ol d(long j, ol olVar, ol olVar2, ol olVar3) {
        long j2 = this.p;
        long j3 = j + j2;
        long j4 = this.o;
        return j3 > j4 ? i(j4 - j2, olVar, olVar2, olVar3) : olVar2;
    }

    @Override // defpackage.xm7
    public final ol i(long j, ol olVar, ol olVar2, ol olVar3) {
        return this.m.i(b(j), olVar, olVar2, d(j, olVar, olVar3, olVar2));
    }

    @Override // defpackage.xm7
    public final ol z(long j, ol olVar, ol olVar2, ol olVar3) {
        return this.m.z(b(j), olVar, olVar2, d(j, olVar, olVar3, olVar2));
    }
}
