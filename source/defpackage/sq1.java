package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sq1 implements ae7 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.ae7
    public final void a(long j, int i, int i2, int i3, zd7 zd7Var) {
    }

    @Override // defpackage.ae7
    public final void b(y35 y35Var, int i, int i2) {
        y35Var.G(i);
    }

    @Override // defpackage.ae7
    public final int c(q31 q31Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = q31Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.ae7
    public final void d(pc2 pc2Var) {
    }
}
