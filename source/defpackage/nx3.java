package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nx3 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ ml4 n;

    public /* synthetic */ nx3(byte b, sf2 sf2Var, ml4 ml4Var) {
        this.i = b;
        this.m = sf2Var;
        this.n = ml4Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        ml4 ml4Var = this.n;
        sf2 sf2Var = this.m;
        Float f = (Float) obj;
        switch (b) {
            case 0:
                n35 n35Var = (n35) ml4Var;
                n35Var.l(f.floatValue());
                sf2Var.invoke(Float.valueOf(n35Var.k()));
                break;
            default:
                ((n35) ml4Var).l(f.floatValue());
                sf2Var.invoke(f);
                break;
        }
        return unit;
    }
}
