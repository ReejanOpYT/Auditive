package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mx1 extends InputStream {
    public final InputStream i;
    public int m = 1073741824;

    public mx1(InputStream inputStream) {
        this.i = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.m;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.i.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.i.read();
        if (i == -1) {
            this.m = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.i.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.i.read(bArr);
        if (i == -1) {
            this.m = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.i.read(bArr, i, i2);
        if (i3 == -1) {
            this.m = 0;
        }
        return i3;
    }
}
