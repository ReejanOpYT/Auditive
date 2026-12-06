package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ce1 extends h91 {
    public final char q;

    /* JADX WARN: Multi-variable type inference failed */
    public ce1(int i, int i2) {
        super(i);
        this.q = i2;
    }

    @Override // defpackage.h91
    public final Object c(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    @Override // defpackage.h91
    public final Object e() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.q);
        byteBufferAllocateDirect.getClass();
        return byteBufferAllocateDirect;
    }

    @Override // defpackage.h91
    public final void j(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.getClass();
        if (byteBuffer.capacity() != this.q) {
            ed0.l("Check failed.");
        } else {
            if (byteBuffer.isDirect()) {
                return;
            }
            ed0.l("Check failed.");
        }
    }
}
