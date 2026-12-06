package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa3 extends le4 implements ci3 {
    public final /* synthetic */ byte i;

    public abstract long j0(z14 z14Var, long j);

    public abstract boolean k0();

    public int maxIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        switch (this.i) {
            case 0:
                break;
        }
        return la3Var.b(i);
    }

    @Override // defpackage.ci3
    public int maxIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        switch (this.i) {
            case 0:
                break;
        }
        return la3Var.r(i);
    }

    /* JADX INFO: renamed from: measure-3p2s80s */
    public e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        long jJ0 = j0(z14Var, j);
        if (k0()) {
            jJ0 = fw0.e(j, jJ0);
        }
        a75 a75VarT = z14Var.t(jJ0);
        return f24Var.y(a75VarT.i, a75VarT.m, qt1.i, new rd(a75VarT, (byte) 7));
    }

    public int minIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        switch (this.i) {
            case 0:
                break;
        }
        return la3Var.c0(i);
    }

    @Override // defpackage.ci3
    public int minIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        switch (this.i) {
            case 0:
                break;
        }
        return la3Var.p(i);
    }
}
