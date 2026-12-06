package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv2 implements sr6 {
    public final wc2 i;
    public boolean m;
    public final /* synthetic */ mv2 n;

    public gv2(mv2 mv2Var) {
        this.n = mv2Var;
        this.i = new wc2(mv2Var.c.timeout());
    }

    public final void c() {
        mv2 mv2Var = this.n;
        byte b = mv2Var.e;
        if (b == 6) {
            return;
        }
        if (b != 5) {
            throw new IllegalStateException("state: " + ((int) mv2Var.e));
        }
        wc2 wc2Var = this.i;
        x97 x97Var = wc2Var.e;
        wc2Var.e = x97.d;
        x97Var.a();
        x97Var.b();
        mv2Var.e = (byte) 6;
    }

    @Override // defpackage.sr6
    public long i(t80 t80Var, long j) throws IOException {
        mv2 mv2Var = this.n;
        t80Var.getClass();
        try {
            return mv2Var.c.i(t80Var, j);
        } catch (IOException e) {
            mv2Var.b.k();
            c();
            throw e;
        }
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        return this.i;
    }
}
