package defpackage;

import java.util.Locale;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class je8 extends km6 {
    public static final boolean f = y28.e;
    public w58 b;
    public final byte[] c;
    public final int d;
    public int e;

    public je8(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            ed0.j(oj5.k("Array range is invalid. Buffer.length=", length, ", offset=0, length=", i));
            throw null;
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    public static int T(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int U(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void G(int i, int i2) throws vm0 {
        O((i << 3) | i2);
    }

    public final void H(int i, int i2) throws vm0 {
        O(i << 3);
        N(i2);
    }

    public final void I(int i, int i2) throws vm0 {
        O(i << 3);
        O(i2);
    }

    public final void J(int i, int i2) throws vm0 {
        O((i << 3) | 5);
        P(i2);
    }

    public final void K(int i, long j) throws vm0 {
        O(i << 3);
        Q(j);
    }

    public final void L(int i, long j) throws vm0 {
        O((i << 3) | 1);
        R(j);
    }

    public final void M(int i, String str) throws vm0 {
        O((i << 3) | 2);
        int i2 = this.e;
        try {
            int iT = T(str.length() * 3);
            int iT2 = T(str.length());
            int i3 = this.d;
            byte[] bArr = this.c;
            if (iT2 != iT) {
                O(a38.a(str));
                int i4 = this.e;
                this.e = a38.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iT2;
                this.e = i5;
                int iB = a38.b(str, bArr, i5, i3 - i5);
                this.e = i2;
                O((iB - i2) - iT2);
                this.e = iB;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new vm0("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
        }
    }

    public final void N(int i) throws vm0 {
        if (i >= 0) {
            O(i);
        } else {
            Q(i);
        }
    }

    public final void O(int i) throws vm0 {
        int i2;
        int i3 = this.e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | Token.CASE);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new vm0(i2, this.d, 1, e);
                }
            }
            throw new vm0(i2, this.d, 1, e);
        }
    }

    public final void P(int i) throws vm0 {
        int i2 = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new vm0(i2, this.d, 4, e);
        }
    }

    public final void Q(long j) throws vm0 {
        int i;
        int i2 = this.e;
        byte[] bArr = this.c;
        int i3 = this.d;
        if (!f || i3 - i2 < 10) {
            while ((j & (-128)) != 0) {
                int i4 = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | Token.CASE);
                    j >>>= 7;
                    i2 = i4;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i4;
                    throw new vm0(i, i3, 1, e);
                }
            }
            i = i2 + 1;
            try {
                bArr[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                throw new vm0(i, i3, 1, e);
            }
        } else {
            while ((j & (-128)) != 0) {
                y28.c.k(y28.f + i2, bArr, (byte) (((int) j) | Token.CASE));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            y28.c.k(y28.f + ((long) i2), bArr, (byte) j);
        }
        this.e = i;
    }

    public final void R(long j) throws vm0 {
        int i = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.e = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new vm0(i, this.d, 8, e);
        }
    }

    public final void S(int i, byte[] bArr, int i2) {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new vm0(this.e, this.d, i2, e);
        }
    }
}
