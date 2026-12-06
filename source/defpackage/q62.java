package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q62 extends uc2 {
    public final long m;
    public final boolean n;
    public long o;

    public q62(sr6 sr6Var, long j, boolean z) {
        super(sr6Var);
        this.m = j;
        this.n = z;
    }

    @Override // defpackage.uc2, defpackage.sr6
    public final long i(t80 t80Var, long j) throws IOException {
        t80Var.getClass();
        long j2 = this.o;
        long j3 = this.m;
        if (j2 > j3) {
            j = 0;
        } else if (this.n) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jI = this.i.i(t80Var, j);
        if (jI != -1) {
            this.o += jI;
        }
        long j5 = this.o;
        if ((j5 >= j3 || jI != -1) && j5 <= j3) {
            return jI;
        }
        if (jI > 0 && j5 > j3) {
            long j6 = t80Var.m - (j5 - j3);
            t80 t80Var2 = new t80();
            t80Var2.T(t80Var);
            t80Var.K(t80Var2, j6);
            t80Var2.c();
        }
        StringBuilder sbT = gn4.t(j3, "expected ", " bytes but got ");
        sbT.append(this.o);
        throw new IOException(sbT.toString());
    }
}
