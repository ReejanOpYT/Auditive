package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tu1 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ ev1 n;
    public final /* synthetic */ vx1 o;
    public final /* synthetic */ wk6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu1(ev1 ev1Var, vx1 vx1Var, wk6 wk6Var, byte b) {
        super(1);
        this.m = b;
        this.n = ev1Var;
        this.o = vx1Var;
        this.p = wk6Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        ev1 ev1Var = this.n;
        wk6 wk6Var = this.p;
        vx1 vx1Var = this.o;
        float f = 1.0f;
        switch (b) {
            case 0:
                int iOrdinal = ((ou1) obj).ordinal();
                if (iOrdinal == 0) {
                    o02 o02Var = ev1Var.a.a;
                    if (o02Var != null) {
                        f = o02Var.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ed0.b();
                        return null;
                    }
                    o02 o02Var2 = vx1Var.a.a;
                    f = o02Var2 != null ? o02Var2.a : wk6Var.f;
                }
                return Float.valueOf(f);
            default:
                int iOrdinal2 = ((ou1) obj).ordinal();
                if (iOrdinal2 == 0) {
                    n26 n26Var = ev1Var.a.d;
                    if (n26Var != null) {
                        f = n26Var.a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        ed0.b();
                        return null;
                    }
                    n26 n26Var2 = vx1Var.a.d;
                    f = n26Var2 != null ? n26Var2.a : wk6Var.g;
                }
                return Float.valueOf(f);
        }
    }
}
