package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 extends r20 {
    public int[] i;
    public int[] j;

    @Override // defpackage.r20
    public final nx a(nx nxVar) throws ox {
        int[] iArr = this.i;
        if (iArr == null) {
            return nx.e;
        }
        int i = nxVar.c;
        int i2 = nxVar.b;
        if (i != 2) {
            throw new ox(nxVar);
        }
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new ox(nxVar);
            }
            z |= i4 != i3;
            i3++;
        }
        return z ? new nx(nxVar.a, iArr.length, 2) : nx.e;
    }

    @Override // defpackage.r20
    public final void b() {
        this.j = this.i;
    }

    @Override // defpackage.px
    public final void f(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // defpackage.r20
    public final void j() {
        this.j = null;
        this.i = null;
    }
}
