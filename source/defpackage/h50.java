package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h50 extends uc2 {
    public final /* synthetic */ byte m = 2;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h50(dw4 dw4Var, g90 g90Var) {
        super(g90Var);
        this.n = dw4Var;
    }

    @Override // defpackage.uc2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.m) {
            case 1:
                ((pc0) this.n).i.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // defpackage.uc2, defpackage.sr6
    public long i(t80 t80Var, long j) throws Exception {
        switch (this.m) {
            case 0:
                try {
                    return super.i(t80Var, j);
                } catch (Exception e) {
                    this.n = e;
                    throw e;
                }
            case 1:
            default:
                return super.i(t80Var, j);
            case 2:
                try {
                    return super.i(t80Var, j);
                } catch (IOException e2) {
                    ((dw4) this.n).n = e2;
                    throw e2;
                }
        }
    }

    public /* synthetic */ h50(sr6 sr6Var) {
        super(sr6Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h50(sr6 sr6Var, pc0 pc0Var) {
        super(sr6Var);
        this.n = pc0Var;
    }
}
