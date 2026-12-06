package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ej1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ String n;

    public /* synthetic */ ej1(byte b, sf2 sf2Var, String str) {
        this.i = b;
        this.m = sf2Var;
        this.n = str;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        String str = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(str);
                break;
            case 1:
                sf2Var.invoke(str);
                break;
            case 2:
                sf2Var.invoke(str);
                break;
            default:
                sf2Var.invoke(str);
                break;
        }
        return unit;
    }
}
