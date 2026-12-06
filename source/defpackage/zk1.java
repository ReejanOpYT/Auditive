package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zk1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ ri1 n;

    public /* synthetic */ zk1(sf2 sf2Var, ri1 ri1Var, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = ri1Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        ri1 ri1Var = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(ri1Var.a);
                break;
            default:
                sf2Var.invoke(ri1Var);
                break;
        }
        return unit;
    }
}
