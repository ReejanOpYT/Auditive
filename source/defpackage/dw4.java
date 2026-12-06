package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dw4 extends vw5 {
    public final vw5 i;
    public final up5 m;
    public IOException n;

    public dw4(vw5 vw5Var) {
        this.i = vw5Var;
        this.m = new up5(new h50(this, vw5Var.j()));
    }

    @Override // defpackage.vw5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // defpackage.vw5
    public final long e() {
        return this.i.e();
    }

    @Override // defpackage.vw5
    public final j94 h() {
        return this.i.h();
    }

    @Override // defpackage.vw5
    public final g90 j() {
        return this.m;
    }
}
