package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dx implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ gx m;

    public /* synthetic */ dx(gx gxVar, byte b) {
        this.i = b;
        this.m = gxVar;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        switch (this.i) {
            case 0:
                this.m.b();
                break;
            case 1:
                boolean z = ((ec4) obj).h;
                this.m.b();
                break;
            default:
                pv3 pv3Var = (pv3) obj;
                this.m.g = pv3Var.a;
                this.m.h = pv3Var.b;
                this.m.a();
                this.m.b();
                break;
        }
        return Unit.a;
    }
}
