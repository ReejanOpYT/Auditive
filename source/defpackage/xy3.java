package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy3 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ yy3 m;

    public /* synthetic */ xy3(yy3 yy3Var, byte b) {
        this.i = b;
        this.m = yy3Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        yy3 yy3Var = this.m;
        switch (b) {
            case 0:
                yy3Var.l0();
                return Unit.a;
            case 1:
                return new pv4(yy3Var.z);
            default:
                sh3 sh3Var = (sh3) yy3Var.x.getValue();
                return new pv4(sh3Var != null ? sh3Var.Y(0L) : 9205357640488583168L);
        }
    }
}
