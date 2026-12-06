package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class ae3 extends Reader {
    public final InputStream i;
    public final byte[] m = new byte[32768];

    public ae3(InputStream inputStream) {
        this.i = inputStream;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        InputStream inputStream = this.i;
        byte[] bArr = this.m;
        int i3 = inputStream.read(bArr, i, i2);
        for (int i4 = i; i4 < i + i3; i4++) {
            cArr[i4] = (char) bArr[i4];
        }
        return i3;
    }
}
