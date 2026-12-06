package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sy6 implements cy0, wz0 {
    public int i = Integer.MIN_VALUE;
    public final /* synthetic */ ty6 m;

    public sy6(ty6 ty6Var) {
        this.m = ty6Var;
    }

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        cy0 cy0Var = kt6.i;
        int i = this.i;
        ty6 ty6Var = this.m;
        if (i == Integer.MIN_VALUE) {
            i = ty6Var.q;
            this.i = i;
        }
        if (i < 0) {
            this.i = Integer.MIN_VALUE;
            cy0Var = null;
        } else {
            try {
                cy0 cy0Var2 = ty6Var.p[i];
                if (cy0Var2 != null) {
                    this.i = i - 1;
                    cy0Var = cy0Var2;
                }
            } catch (Throwable unused) {
            }
        }
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        ty6 ty6Var = this.m;
        for (int i = ty6Var.q; -1 < i; i--) {
            cy0 cy0Var = ty6Var.p[i];
            if (cy0Var != this && cy0Var != null) {
                return cy0Var.getContext();
            }
        }
        ed0.l("Not started");
        return null;
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        Throwable thA = ex5.a(obj);
        ty6 ty6Var = this.m;
        if (thA != null) {
            ty6Var.f(new dx5(thA));
        } else {
            ty6Var.e(false);
        }
    }
}
