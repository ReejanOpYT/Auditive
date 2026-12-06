package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fg1 extends uc2 {
    public boolean m;
    public final /* synthetic */ mg1 n;
    public final /* synthetic */ gg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg1(rv rvVar, mg1 mg1Var, gg1 gg1Var) {
        super(rvVar);
        this.n = mg1Var;
        this.o = gg1Var;
    }

    @Override // defpackage.uc2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.m) {
            return;
        }
        this.m = true;
        mg1 mg1Var = this.n;
        gg1 gg1Var = this.o;
        synchronized (mg1Var) {
            int i = gg1Var.h - 1;
            gg1Var.h = i;
            if (i == 0 && gg1Var.f) {
                mg1Var.E(gg1Var);
            }
        }
    }
}
