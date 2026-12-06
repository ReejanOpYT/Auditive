package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fs2 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ us2 m;
    public final /* synthetic */ String n;
    public final /* synthetic */ db1 o;

    public /* synthetic */ fs2(us2 us2Var, String str, db1 db1Var, byte b) {
        this.i = b;
        this.m = us2Var;
        this.n = str;
        this.o = db1Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        db1 db1Var = this.o;
        String str = this.n;
        us2 us2Var = this.m;
        switch (b) {
            case 0:
                us2Var.g.remove(str, db1Var);
                break;
            case 1:
                us2Var.e.remove(str, db1Var);
                break;
            default:
                us2Var.f.remove(str, db1Var);
                break;
        }
        return unit;
    }
}
