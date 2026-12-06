package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj0 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ boolean n;

    public /* synthetic */ gj0(sf2 sf2Var, boolean z, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = z;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        boolean z = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(Boolean.valueOf(!z));
                break;
            case 1:
                sf2Var.invoke(Boolean.valueOf(!z));
                break;
            default:
                sf2Var.invoke(Boolean.valueOf(!z));
                break;
        }
        return unit;
    }
}
