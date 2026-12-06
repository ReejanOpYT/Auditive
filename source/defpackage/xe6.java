package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xe6 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ dp2 m;
    public final /* synthetic */ hg2 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ Object p;

    public /* synthetic */ xe6(dp2 dp2Var, boolean z, sf2 sf2Var, wx7 wx7Var) {
        this.i = (byte) 2;
        this.m = dp2Var;
        this.o = z;
        this.n = sf2Var;
        this.p = wx7Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        Object obj = this.p;
        hg2 hg2Var = this.n;
        boolean z = this.o;
        dp2 dp2Var = this.m;
        switch (b) {
            case 0:
                ((k75) dp2Var).a(9);
                ((gg2) hg2Var).invoke(((ex7) obj).a, Boolean.valueOf(!z));
                break;
            case 1:
                ((k75) dp2Var).a(9);
                ((gg2) hg2Var).invoke(Long.valueOf(((j16) obj).a), Boolean.valueOf(!z));
                break;
            default:
                sf2 sf2Var = (sf2) hg2Var;
                wx7 wx7Var = (wx7) obj;
                ((k75) dp2Var).a(0);
                if (!z) {
                    sf2Var.invoke(wx7Var);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ xe6(dp2 dp2Var, gg2 gg2Var, Object obj, boolean z, byte b) {
        this.i = b;
        this.m = dp2Var;
        this.n = gg2Var;
        this.p = obj;
        this.o = z;
    }
}
