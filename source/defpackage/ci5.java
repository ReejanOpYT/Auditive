package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ci5 implements ap5, ai5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ci5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.ai5
    public final Object a(String str, sf2 sf2Var, dy0 dy0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ii5) obj).a(str, sf2Var, dy0Var);
            default:
                return ((ey6) obj).a(str, sf2Var, dy0Var);
        }
    }

    @Override // defpackage.ap5
    public final uz5 b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ii5) obj).a;
            default:
                return ((ey6) obj).a;
        }
    }
}
