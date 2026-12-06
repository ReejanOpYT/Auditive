package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w31 extends InputStream {
    public final u31 i;
    public final y31 m;
    public boolean o = false;
    public boolean p = false;
    public final byte[] n = new byte[1];

    public w31(u31 u31Var, y31 y31Var) {
        this.i = u31Var;
        this.m = y31Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.p) {
            return;
        }
        this.i.close();
        this.p = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        l5.j(!this.p);
        boolean z = this.o;
        u31 u31Var = this.i;
        if (!z) {
            u31Var.f(this.m);
            this.o = true;
        }
        int i3 = u31Var.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.n;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
