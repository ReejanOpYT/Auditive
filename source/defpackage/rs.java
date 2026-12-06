package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rs implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ig2 m;
    public final /* synthetic */ vr n;
    public final /* synthetic */ ws o;

    public /* synthetic */ rs(ig2 ig2Var, vr vrVar, ws wsVar, byte b) {
        this.i = b;
        this.m = ig2Var;
        this.n = vrVar;
        this.o = wsVar;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        ws wsVar = this.o;
        vr vrVar = this.n;
        ig2 ig2Var = this.m;
        switch (b) {
            case 0:
                String str = vrVar.a;
                gt5 gt5Var = vs.a;
                ig2Var.invoke(str, vs.b(wsVar.a), vrVar.b);
                break;
            default:
                String str2 = vrVar.a;
                gt5 gt5Var2 = vs.a;
                ig2Var.invoke(str2, vs.b(wsVar.a), vrVar.b);
                break;
        }
        return unit;
    }
}
