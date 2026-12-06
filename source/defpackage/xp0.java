package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class xp0 implements ud0 {
    public final /* synthetic */ byte i;
    public final Type m;

    public /* synthetic */ xp0(Type type, byte b) {
        this.i = b;
        this.m = type;
    }

    @Override // defpackage.ud0
    public final Type c() {
        byte b = this.i;
        return this.m;
    }

    @Override // defpackage.ud0
    public final Object d(fw4 fw4Var) {
        switch (this.i) {
            case 0:
                yp0 yp0Var = new yp0(fw4Var);
                fw4Var.j(new wp0(yp0Var, (byte) 0));
                return yp0Var;
            default:
                yp0 yp0Var2 = new yp0(fw4Var);
                fw4Var.j(new wp0(yp0Var2, (byte) 1));
                return yp0Var2;
        }
    }
}
