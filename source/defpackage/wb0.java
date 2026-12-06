package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class wb0 implements Iterable, Serializable {
    public static final wb0 n = new wb0(j93.b);
    public static final tb0 o;
    public int i = 0;
    public final byte[] m;

    static {
        o = hc.a() ? new j98((byte) 7) : new g98((byte) 7);
    }

    public wb0(byte[] bArr) {
        bArr.getClass();
        this.m = bArr;
    }

    public static int b(int i, int i2, int i3) {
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

    public static wb0 d(int i, byte[] bArr, int i2) {
        b(i, i + i2, bArr.length);
        return new wb0(o.b(i, bArr, i2));
    }

    public byte a(int i) {
        return this.m[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wb0) || size() != ((wb0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof wb0)) {
            return obj.equals(this);
        }
        wb0 wb0Var = (wb0) obj;
        int i = this.i;
        int i2 = wb0Var.i;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > wb0Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > wb0Var.size()) {
            StringBuilder sbS = gn4.s(size, "Ran off end of other: 0, ", ", ");
            sbS.append(wb0Var.size());
            throw new IllegalArgumentException(sbS.toString());
        }
        byte[] bArr = wb0Var.m;
        int iG = g() + size;
        int iG2 = g();
        int iG3 = wb0Var.g();
        while (iG2 < iG) {
            if (this.m[iG2] != bArr[iG3]) {
                return false;
            }
            iG2++;
            iG3++;
        }
        return true;
    }

    public void f(int i, byte[] bArr) {
        System.arraycopy(this.m, 0, bArr, 0, i);
    }

    public int g() {
        return 0;
    }

    public final int hashCode() {
        int i = this.i;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iG = g();
        int i2 = size;
        for (int i3 = iG; i3 < iG + size; i3++) {
            i2 = (i2 * 31) + this.m[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.i = i2;
        return i2;
    }

    public byte i(int i) {
        return this.m[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pb0(this);
    }

    public int size() {
        return this.m.length;
    }

    public final String toString() {
        wb0 rb0Var;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = mj6.h(this);
        } else {
            int iB = b(0, 47, size());
            if (iB == 0) {
                rb0Var = n;
            } else {
                rb0Var = new rb0(g(), this.m, iB);
            }
            strConcat = mj6.h(rb0Var).concat("...");
        }
        return oj5.o(oj5.r(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
