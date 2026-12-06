package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface g90 extends sr6, ReadableByteChannel {
    long D(f90 f90Var);

    String L(Charset charset);

    String Q();

    long a0();

    t80 b();

    void g(long j);

    InputStream inputStream();

    zb0 k(long j);

    byte[] q();

    byte readByte();

    int readInt();

    short readShort();

    boolean request(long j);

    void skip(long j);

    int v(jz4 jz4Var);

    String z(long j);
}
