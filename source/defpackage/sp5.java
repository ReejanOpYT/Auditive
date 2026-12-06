package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sp5 extends OutputStream {
    public final /* synthetic */ tp5 i;

    public sp5(tp5 tp5Var) {
        this.i = tp5Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        tp5 tp5Var = this.i;
        if (tp5Var.n) {
            return;
        }
        tp5Var.flush();
    }

    public final String toString() {
        return this.i + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        tp5 tp5Var = this.i;
        if (tp5Var.n) {
            gc2.k("closed");
        } else {
            tp5Var.m.write(bArr, i, i2);
            tp5Var.c();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        tp5 tp5Var = this.i;
        if (!tp5Var.n) {
            tp5Var.m.V((byte) i);
            tp5Var.c();
        } else {
            gc2.k("closed");
        }
    }
}
