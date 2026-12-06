package defpackage;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fx1 extends MediaDataSource {
    public long i;
    public final /* synthetic */ kx1 m;

    public fx1(kx1 kx1Var) {
        this.m = kx1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        kx1 kx1Var = this.m;
        DataInputStream dataInputStream = kx1Var.i;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.i;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        kx1Var.e(j);
                        this.i = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = kx1Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.i += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.i = -1L;
            return -1;
        }
        return -1;
    }
}
