package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j12 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ int n;

    public /* synthetic */ j12(byte b, int i, sf2 sf2Var) {
        this.i = b;
        this.m = sf2Var;
        this.n = i;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        int i = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(Integer.valueOf(i));
                break;
            case 1:
                sf2Var.invoke(Integer.valueOf(i));
                break;
            case 2:
                sf2Var.invoke(Integer.valueOf(i));
                break;
            default:
                sf2Var.invoke(Integer.valueOf(i));
                break;
        }
        return unit;
    }
}
