package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ef implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ wd1 m;

    public /* synthetic */ ef(wd1 wd1Var, byte b) {
        this.i = b;
        this.m = wd1Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        wd1 wd1Var = this.m;
        switch (b) {
            case 0:
                wd1Var.show();
                return new t5(wd1Var, (byte) 1);
            default:
                if (wd1Var.p.a) {
                    wd1Var.o.b();
                }
                return Unit.a;
        }
    }
}
