package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x61 extends le4 implements cp1 {
    public final n83 i;
    public boolean m;
    public boolean n;
    public boolean o;

    public x61(n83 n83Var) {
        this.i = n83Var;
    }

    @Override // defpackage.cp1
    public final void draw(sw0 sw0Var) throws Throwable {
        mi3 mi3Var = (mi3) sw0Var;
        mi3Var.a();
        ef0 ef0Var = mi3Var.i;
        if (this.m) {
            ep1.O(mi3Var, vn0.c(vn0.b, 0.3f), 0L, ef0Var.mo153getSizeNHjbRc(), 0.0f, Token.FUNCTION);
        } else if (this.n || this.o) {
            ep1.O(mi3Var, vn0.c(vn0.b, 0.1f), 0L, ef0Var.mo153getSizeNHjbRc(), 0.0f, Token.FUNCTION);
        }
    }

    @Override // defpackage.le4
    public final void onAttach() {
        ua3.Y(getCoroutineScope(), null, null, new tq6((Object) this, (cy0) null, (byte) 8), 3);
    }
}
