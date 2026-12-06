package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class q51 extends gw {
    public pc2 n;
    public final e11 o = new e11();
    public ByteBuffer p;
    public boolean q;
    public long r;
    public ByteBuffer s;
    public final byte t;
    public final int u;

    static {
        f54.a("media3.decoder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q51(int i, int i2) {
        this.t = i;
        this.u = i2;
    }

    public void o() {
        this.m = 0;
        ByteBuffer byteBuffer = this.p;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.s;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.q = false;
    }

    public final ByteBuffer p(int i) {
        byte b = this.t;
        if (b == 1) {
            return ByteBuffer.allocate(i);
        }
        if (b == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.p;
        throw new p51(gn4.k(byteBuffer == null ? 0 : byteBuffer.capacity(), i, "Buffer too small (", " < ", ")"));
    }

    public final void q(int i) {
        int i2 = i + this.u;
        ByteBuffer byteBuffer = this.p;
        if (byteBuffer == null) {
            this.p = p(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.p = byteBuffer;
            return;
        }
        ByteBuffer byteBufferP = p(i3);
        byteBufferP.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferP.put(byteBuffer);
        }
        this.p = byteBufferP;
    }

    public final void r() {
        ByteBuffer byteBuffer = this.p;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.s;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
