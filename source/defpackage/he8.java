package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class he8 implements Iterable, Serializable {
    public static final ie8 m = new ie8(ve8.b);
    public int i = 0;

    static {
        int i = fe8.a;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean l(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        k(i, i4, bArr.length);
        k(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte a(int i);

    public abstract byte b(int i);

    public abstract int d();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof he8)) {
            return false;
        }
        he8 he8Var = (he8) obj;
        int iD = d();
        if (iD != he8Var.d()) {
            return false;
        }
        if (iD == 0) {
            return true;
        }
        int i = this.i;
        int i2 = he8Var.i;
        if (i == 0 || i2 == 0 || i == i2) {
            return i(he8Var);
        }
        return false;
    }

    public abstract he8 f(int i, int i2);

    public abstract void g(je8 je8Var);

    public final int hashCode() {
        int iJ = this.i;
        if (iJ == 0) {
            int iD = d();
            iJ = j(iD, iD);
            if (iJ == 0) {
                iJ = 1;
            }
            this.i = iJ;
        }
        return iJ;
    }

    public abstract boolean i(he8 he8Var);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new pb0(this);
    }

    public abstract int j(int i, int i2);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return oj5.o(oj5.r(d(), "<ByteString@", hexString, " size=", " contents=\""), d() <= 50 ? gl7.q(this) : gl7.q(f(0, 47)).concat("..."), "\">");
    }
}
