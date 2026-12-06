package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface f90 extends bn6, WritableByteChannel {
    f90 H(int i, byte[] bArr);

    f90 I(String str);

    f90 N(long j);

    f90 Z(long j);

    t80 b();

    f90 c0(zb0 zb0Var);

    @Override // defpackage.bn6, java.io.Flushable
    void flush();

    f90 write(byte[] bArr);

    f90 writeByte(int i);

    f90 writeInt(int i);

    f90 writeShort(int i);
}
