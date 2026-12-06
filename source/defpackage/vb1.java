package defpackage;

import java.nio.ByteBuffer;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vb1 extends gm6 implements bx6 {
    public final ix6 o;

    public vb1(String str, ix6 ix6Var) {
        super(new fx6[2], new gx6[2]);
        int i = this.g;
        q51[] q51VarArr = this.e;
        l5.j(i == q51VarArr.length);
        for (q51 q51Var : q51VarArr) {
            q51Var.q(1024);
        }
        this.o = ix6Var;
    }

    @Override // defpackage.bx6
    public final void b(long j) {
    }

    @Override // defpackage.gm6
    public final r51 g() {
        return new lm6(this);
    }

    @Override // defpackage.gm6
    public final o51 i(q51 q51Var, r51 r51Var, boolean z) {
        fx6 fx6Var = (fx6) q51Var;
        gx6 gx6Var = (gx6) r51Var;
        try {
            ByteBuffer byteBuffer = fx6Var.p;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            ix6 ix6Var = this.o;
            if (z) {
                ix6Var.reset();
            }
            ax6 ax6VarE = ix6Var.e(0, bArrArray, iLimit);
            long j = fx6Var.r;
            long j2 = fx6Var.v;
            gx6Var.n = j;
            gx6Var.q = ax6VarE;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            gx6Var.r = j;
            gx6Var.m &= ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
            return null;
        } catch (cx6 e) {
            return e;
        }
    }
}
