package defpackage;

import java.io.IOException;
import java.io.InputStream;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gn0 {
    public int a;
    public zk0 b;

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static dn0 f(byte[] bArr, int i, int i2, boolean z) {
        dn0 dn0Var = new dn0(bArr, i, i2, z);
        try {
            dn0Var.i(i2);
            return dn0Var;
        } catch (hb3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static gn0 g(InputStream inputStream) {
        return inputStream == null ? f(i93.a, 0, 0, false) : new en0(inputStream);
    }

    public static int s(InputStream inputStream, int i) throws IOException {
        if ((i & Token.CASE) == 0) {
            return i;
        }
        int i2 = i & Token.SWITCH;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                throw hb3.g();
            }
            i2 |= (i4 & Token.SWITCH) << i3;
            if ((i4 & Token.CASE) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw hb3.g();
            }
            if ((i5 & Token.CASE) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw hb3.d();
    }

    public abstract int A();

    public abstract long B();

    public abstract void a(int i);

    public abstract int d();

    public abstract boolean e();

    public abstract void h(int i);

    public abstract int i(int i);

    public abstract boolean j();

    public abstract vb0 k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();
}
