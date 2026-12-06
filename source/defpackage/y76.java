package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y76 {
    public final Object a;
    public final ig2 b;
    public final ig2 c;
    public final Object d;
    public final uy6 e;
    public final ig2 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ a86 i;

    public y76(a86 a86Var, Object obj, ig2 ig2Var, ig2 ig2Var2, Object obj2, uy6 uy6Var, ig2 ig2Var3) {
        this.i = a86Var;
        this.a = obj;
        this.b = ig2Var;
        this.c = ig2Var2;
        this.d = obj2;
        this.e = uy6Var;
        this.f = ig2Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof k76) {
            ((k76) obj).h(this.h, this.i.i);
            return;
        }
        fh1 fh1Var = obj instanceof fh1 ? (fh1) obj : null;
        if (fh1Var != null) {
            fh1Var.a();
        }
    }
}
