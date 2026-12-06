package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yo6 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ bp6 m;

    public /* synthetic */ yo6(bp6 bp6Var, byte b) {
        this.i = b;
        this.m = bp6Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        kp6 kp6Var = kp6.i;
        bp6 bp6Var = this.m;
        switch (b) {
            case 0:
                me0 me0Var = bp6Var.b;
                if (me0Var.s() instanceof bu4) {
                    me0Var.resumeWith(kp6Var);
                }
                return Boolean.TRUE;
            case 1:
                me0 me0Var2 = bp6Var.b;
                if (me0Var2.s() instanceof bu4) {
                    me0Var2.resumeWith(kp6.m);
                }
                return unit;
            default:
                me0 me0Var3 = bp6Var.b;
                if (me0Var3.s() instanceof bu4) {
                    me0Var3.resumeWith(kp6Var);
                }
                return unit;
        }
    }
}
