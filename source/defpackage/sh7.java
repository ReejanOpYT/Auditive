package defpackage;

import java.nio.ByteBuffer;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sh7 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final je7 b;
    public volatile int c = 0;

    public sh7(je7 je7Var, int i) {
        this.b = je7Var;
        this.a = i;
    }

    public final int a(int i) {
        tb4 tb4VarB = b();
        int iA = tb4VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) tb4VarB.o;
        int i2 = iA + tb4VarB.i;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final tb4 b() {
        ThreadLocal threadLocal = d;
        tb4 tb4Var = (tb4) threadLocal.get();
        if (tb4Var == null) {
            tb4Var = new tb4();
            threadLocal.set(tb4Var);
        }
        ub4 ub4Var = (ub4) this.b.i;
        int iA = ub4Var.a(6);
        if (iA != 0) {
            int i = iA + ub4Var.i;
            int i2 = (this.a * 4) + ((ByteBuffer) ub4Var.o).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) ub4Var.o).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) ub4Var.o;
            tb4Var.o = byteBuffer;
            if (byteBuffer != null) {
                tb4Var.i = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                tb4Var.m = i4;
                tb4Var.n = ((ByteBuffer) tb4Var.o).getShort(i4);
                return tb4Var;
            }
            tb4Var.i = 0;
            tb4Var.m = 0;
            tb4Var.n = 0;
        }
        return tb4Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        tb4 tb4VarB = b();
        int iA = tb4VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) tb4VarB.o).getInt(iA + tb4VarB.i) : 0));
        sb.append(", codepoints:");
        tb4 tb4VarB2 = b();
        int iA2 = tb4VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + tb4VarB2.i;
            i = ((ByteBuffer) tb4VarB2.o).getInt(((ByteBuffer) tb4VarB2.o).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(Stream.ID_UNKNOWN);
        }
        return sb.toString();
    }
}
