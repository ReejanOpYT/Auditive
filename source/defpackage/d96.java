package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d96 implements sf2 {
    public static final d96 m = new d96(0);
    public static final d96 n = new d96(1);
    public final /* synthetic */ byte i;

    public /* synthetic */ d96(byte b) {
        this.i = b;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                break;
            default:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.c = true;
                zc3Var.d = true;
                break;
        }
        return unit;
    }
}
