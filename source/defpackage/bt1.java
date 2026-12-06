package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bt1 {
    public byte a = 1;
    public final wb4 b;
    public wb4 c;
    public wb4 d;
    public int e;
    public int f;

    public bt1(wb4 wb4Var) {
        this.b = wb4Var;
        this.c = wb4Var;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        tb4 tb4VarB = this.c.b.b();
        int iA = tb4VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) tb4VarB.o).get(iA + tb4VarB.i) == 0) || this.e == 65039;
    }
}
