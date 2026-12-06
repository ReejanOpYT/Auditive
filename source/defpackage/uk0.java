package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uk0 {
    public static final ByteBuffer a;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        byteBufferAllocate.getClass();
        a = byteBufferAllocate;
    }

    public static final void a(long j, byte[] bArr, int i) {
        for (int i2 = 0; i2 < 8; i2++) {
            bArr[i2 + i] = (byte) (j >>> ((7 - i2) * 8));
        }
    }

    public static final void b(byte[] bArr, short s) {
        for (int i = 0; i < 2; i++) {
            bArr[i + 11] = (byte) (s >>> ((1 - i) * 8));
        }
    }
}
