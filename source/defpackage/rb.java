package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rb implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ cc m;

    public /* synthetic */ rb(cc ccVar, byte b) {
        this.i = b;
        this.m = ccVar;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        cc ccVar = this.m;
        switch (b) {
            case 0:
                Object value = ccVar.l.getValue();
                if (value != null) {
                    return value;
                }
                float fK = ccVar.j.k();
                r35 r35Var = ccVar.g;
                if (Float.isNaN(fK)) {
                    return r35Var.getValue();
                }
                float fC = ccVar.b().c(r35Var.getValue());
                if (Float.isNaN(fC) || fK == fC) {
                    return r35Var.getValue();
                }
                Object objA = ccVar.b().a(fK);
                return objA == null ? r35Var.getValue() : objA;
            case 1:
                return ccVar.b();
            default:
                return new Pair(ccVar.b(), ccVar.i.getValue());
        }
    }
}
