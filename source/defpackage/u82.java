package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u82 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ r72 m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ hg2 o;

    public /* synthetic */ u82(r72 r72Var, Object obj, hg2 hg2Var, byte b) {
        this.i = b;
        this.m = r72Var;
        this.n = obj;
        this.o = hg2Var;
    }

    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        byte b = this.i;
        Unit unit = Unit.a;
        vz0 vz0Var = vz0.i;
        hg2 hg2Var = this.o;
        Object obj = this.n;
        r72 r72Var = this.m;
        switch (b) {
            case 0:
                Object objP = fu4.P(cy0Var, s72Var, new o82(hg2Var, (cy0) null, (byte) 4), new r72[]{r72Var, (r72) obj});
                return objP == vz0Var ? objP : unit;
            default:
                Object objCollect = r72Var.collect(new wk(s72Var, (sy5) obj, (sf2) hg2Var, (byte) 3), cy0Var);
                return objCollect == vz0Var ? objCollect : unit;
        }
    }
}
