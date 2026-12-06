package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xb0 implements Iterable, Serializable {
    public static final vb0 m = new vb0(i93.a);
    public static final sb0 n;
    public int i = 0;

    static {
        byte b = 7;
        n = gc.a() ? new i98(b) : new b98(b);
    }

    public static int a(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ed0.k(gn4.m(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            ed0.k(oj5.k("Beginning index larger than ending index: ", i, ", ", i2));
            return 0;
        }
        ed0.k(oj5.k("End index: ", i2, " >= ", i3));
        return 0;
    }

    public static vb0 b(int i, byte[] bArr, int i2) {
        try {
            return d(i, bArr, i2);
        } catch (hb3 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static vb0 d(int i, byte[] bArr, int i2) {
        if (i2 == 0) {
            return m;
        }
        a(i, i + i2, bArr.length);
        return new vb0(n.b(i, bArr, i2));
    }

    public static vb0 f(String str) {
        return str.isEmpty() ? m : new vb0(str.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean o(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        a(i, i4, bArr.length);
        a(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xb0)) {
            return false;
        }
        xb0 xb0Var = (xb0) obj;
        int size = size();
        if (size != xb0Var.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.i;
        int i2 = xb0Var.i;
        if (i == 0 || i2 == 0 || i == i2) {
            return i(xb0Var);
        }
        return false;
    }

    public abstract void g(int i, byte[] bArr);

    public final int hashCode() {
        int iM = this.i;
        if (iM == 0) {
            int size = size();
            iM = m(size, size);
            if (iM == 0) {
                iM = 1;
            }
            this.i = iM;
        }
        return iM;
    }

    public abstract boolean i(xb0 xb0Var);

    public abstract byte j(int i);

    public abstract boolean k();

    public abstract dn0 l();

    public abstract int m(int i, int i2);

    public abstract ub0 p(int i, int i2);

    public abstract String q();

    public final String s() {
        Charset charset = StandardCharsets.UTF_8;
        return size() == 0 ? VideoStream.RESOLUTION_UNKNOWN : q();
    }

    public abstract int size();

    public abstract void t(ln0 ln0Var);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return oj5.o(oj5.r(size(), "<ByteString@", hexString, " size=", " contents=\""), size() <= 50 ? ej6.i(this) : ej6.i(p(0, 47)).concat("..."), "\">");
    }
}
