package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x01 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ jf7 m;

    public /* synthetic */ x01(jf7 jf7Var, byte b) {
        this.i = b;
        this.m = jf7Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        jf7 jf7Var = this.m;
        switch (b) {
            case 0:
                return jf7Var.d.getValue();
            default:
                return jf7Var.f();
        }
    }
}
