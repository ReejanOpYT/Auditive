package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uv2 extends k27 {
    public final /* synthetic */ vv2 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv2(String str, vv2 vv2Var, int i, long j) {
        super(str, true);
        this.e = vv2Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.k27
    public final long a() {
        vv2 vv2Var = this.e;
        try {
            vv2Var.H.x(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            vv2Var.c(2, 2, e);
            return -1L;
        }
    }
}
