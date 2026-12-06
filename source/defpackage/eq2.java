package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eq2 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ fq2 m;

    public /* synthetic */ eq2(fq2 fq2Var, byte b) {
        this.i = b;
        this.m = fq2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        fq2 fq2Var = this.m;
        switch (b) {
            case 0:
                xh7 xh7Var = fq2Var.s;
                if (xh7Var == null) {
                    throw g21.e("Font resolution state is not set.");
                }
                xh7Var.getValue();
                return unit;
            default:
                xh7 xh7Var2 = fq2Var.s;
                if (xh7Var2 == null) {
                    throw g21.e("Font resolution state is not set.");
                }
                xh7Var2.getValue();
                return unit;
        }
    }
}
