package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw2 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ sf2 n;

    public /* synthetic */ qw2(sf2 sf2Var, sf2 sf2Var2, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = sf2Var2;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        sf2 sf2Var = this.n;
        sf2 sf2Var2 = this.m;
        switch (b) {
            case 0:
                obj.getClass();
                if (sf2Var2 != null) {
                    sf2Var2.invoke(obj);
                }
                sf2Var.invoke(obj);
                return unit;
            case 1:
                sf2Var2.invoke(obj);
                sf2Var.invoke(obj);
                return unit;
            case 2:
                sf2Var2.invoke(obj);
                sf2Var.invoke(obj);
                return unit;
            default:
                hv hvVar = (hv) obj;
                if (hvVar instanceof fv) {
                    return unit;
                }
                if (hvVar instanceof gv) {
                    if (sf2Var2 == null) {
                        return unit;
                    }
                    sf2Var2.invoke(hvVar);
                    return unit;
                }
                if (hvVar instanceof ev) {
                    if (sf2Var == null) {
                        return unit;
                    }
                    sf2Var.invoke(hvVar);
                    return unit;
                }
                if (hvVar instanceof dv) {
                    return unit;
                }
                ed0.b();
                return null;
        }
    }
}
