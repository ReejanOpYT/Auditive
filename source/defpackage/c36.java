package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class c36 extends g0 implements wz0 {
    public final cy0 p;

    public c36(cy0 cy0Var, lz0 lz0Var) {
        super(lz0Var, true, true);
        this.p = cy0Var;
    }

    @Override // defpackage.rc3
    public final boolean b0() {
        return true;
    }

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        cy0 cy0Var = this.p;
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    @Override // defpackage.rc3
    public void s(Object obj) {
        b70.t(zc1.I(this.p), d18.E(obj));
    }

    @Override // defpackage.rc3
    public void t(Object obj) {
        this.p.resumeWith(d18.E(obj));
    }

    public void u0() {
    }
}
