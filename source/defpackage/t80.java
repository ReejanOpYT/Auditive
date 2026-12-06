package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t80 implements g90, f90, Cloneable, ByteChannel {
    public j76 i;
    public long m;

    public final boolean A(zb0 zb0Var) {
        zb0Var.getClass();
        int iD = zb0Var.d();
        if (iD >= 0 && this.m >= iD && zb0Var.d() >= iD) {
            for (int i = 0; i < iD; i++) {
                if (n(i) == zb0Var.i(i)) {
                }
            }
            return true;
        }
        return false;
    }

    public final byte[] B(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ed0.d(g21.l(j, "byteCount: "));
            return null;
        }
        if (this.m < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return bArr;
    }

    public final long C() {
        long j;
        byte b;
        long j2 = 0;
        if (this.m == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            j76 j76Var = this.i;
            j76Var.getClass();
            byte[] bArr = j76Var.a;
            int i2 = j76Var.b;
            int i3 = j76Var.c;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.i = j76Var.a();
                s76.a(j76Var);
            } else {
                j76Var.b = i2;
            }
            if (z2 || this.i == null) {
                long j5 = this.m - ((long) i);
                this.m = j5;
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (j5 == j) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + u14.J(n(j)));
            }
            j2 = j;
        }
        t80 t80Var = new t80();
        t80Var.W(j3);
        t80Var.V(b);
        if (!z) {
            t80Var.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(t80Var.M()));
    }

    @Override // defpackage.g90
    public final long D(f90 f90Var) {
        long j = this.m;
        if (j > 0) {
            f90Var.K(this, j);
        }
        return j;
    }

    public final short E() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final String F(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            ed0.d(g21.l(j, "byteCount: "));
            return null;
        }
        if (this.m < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        int i = j76Var.b;
        if (((long) i) + j > j76Var.c) {
            return new String(B(j), charset);
        }
        int i2 = (int) j;
        String str = new String(j76Var.a, i, i2, charset);
        int i3 = j76Var.b + i2;
        j76Var.b = i3;
        this.m -= j;
        if (i3 == j76Var.c) {
            this.i = j76Var.a();
            s76.a(j76Var);
        }
        return str;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 H(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 I(String str) {
        h0(str);
        return this;
    }

    @Override // defpackage.bn6
    public final void K(t80 t80Var, long j) {
        j76 j76VarB;
        t80Var.getClass();
        if (t80Var == this) {
            ed0.j("source == this");
            return;
        }
        u14.g(t80Var.m, 0L, j);
        while (j > 0) {
            j76 j76Var = t80Var.i;
            j76Var.getClass();
            int i = j76Var.c;
            j76 j76Var2 = t80Var.i;
            j76Var2.getClass();
            long j2 = i - j76Var2.b;
            int i2 = 0;
            if (j < j2) {
                j76 j76Var3 = this.i;
                j76 j76Var4 = j76Var3 != null ? j76Var3.g : null;
                if (j76Var4 != null && j76Var4.e) {
                    if ((((long) j76Var4.c) + j) - ((long) (j76Var4.d ? 0 : j76Var4.b)) <= 8192) {
                        j76 j76Var5 = t80Var.i;
                        j76Var5.getClass();
                        j76Var5.d(j76Var4, (int) j);
                        t80Var.m -= j;
                        this.m += j;
                        return;
                    }
                }
                j76 j76Var6 = t80Var.i;
                j76Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > j76Var6.c - j76Var6.b) {
                    ed0.j("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    j76VarB = j76Var6.c();
                } else {
                    j76VarB = s76.b();
                    byte[] bArr = j76Var6.a;
                    byte[] bArr2 = j76VarB.a;
                    int i4 = j76Var6.b;
                    qr.Q(bArr, bArr2, 0, i4, i4 + i3, 2);
                }
                j76VarB.c = j76VarB.b + i3;
                j76Var6.b += i3;
                j76 j76Var7 = j76Var6.g;
                j76Var7.getClass();
                j76Var7.b(j76VarB);
                t80Var.i = j76VarB;
            }
            j76 j76Var8 = t80Var.i;
            j76Var8.getClass();
            long j3 = j76Var8.c - j76Var8.b;
            t80Var.i = j76Var8.a();
            j76 j76Var9 = this.i;
            if (j76Var9 == null) {
                this.i = j76Var8;
                j76Var8.g = j76Var8;
                j76Var8.f = j76Var8;
            } else {
                j76 j76Var10 = j76Var9.g;
                j76Var10.getClass();
                j76Var10.b(j76Var8);
                j76 j76Var11 = j76Var8.g;
                if (j76Var11 == j76Var8) {
                    ed0.l("cannot compact");
                    return;
                }
                j76Var11.getClass();
                if (j76Var11.e) {
                    int i5 = j76Var8.c - j76Var8.b;
                    j76 j76Var12 = j76Var8.g;
                    j76Var12.getClass();
                    int i6 = 8192 - j76Var12.c;
                    j76 j76Var13 = j76Var8.g;
                    j76Var13.getClass();
                    if (!j76Var13.d) {
                        j76 j76Var14 = j76Var8.g;
                        j76Var14.getClass();
                        i2 = j76Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        j76 j76Var15 = j76Var8.g;
                        j76Var15.getClass();
                        j76Var8.d(j76Var15, i5);
                        j76Var8.a();
                        s76.a(j76Var8);
                    }
                }
            }
            t80Var.m -= j3;
            this.m += j3;
            j -= j3;
        }
    }

    @Override // defpackage.g90
    public final String L(Charset charset) {
        return F(this.m, charset);
    }

    public final String M() {
        return F(this.m, cj0.a);
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 N(long j) {
        d0(j);
        return this;
    }

    public final zb0 P(int i) {
        if (i == 0) {
            return zb0.o;
        }
        u14.g(this.m, 0L, i);
        j76 j76Var = this.i;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            j76Var.getClass();
            int i5 = j76Var.c;
            int i6 = j76Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            j76Var = j76Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        j76 j76Var2 = this.i;
        int i7 = 0;
        while (i2 < i) {
            j76Var2.getClass();
            bArr[i7] = j76Var2.a;
            i2 += j76Var2.c - j76Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = j76Var2.b;
            j76Var2.d = true;
            i7++;
            j76Var2 = j76Var2.f;
        }
        return new u76(bArr, iArr);
    }

    @Override // defpackage.g90
    public final String Q() {
        return z(Long.MAX_VALUE);
    }

    public final j76 R(int i) {
        if (i < 1 || i > 8192) {
            ed0.j("unexpected capacity");
            return null;
        }
        j76 j76Var = this.i;
        if (j76Var == null) {
            j76 j76VarB = s76.b();
            this.i = j76VarB;
            j76VarB.g = j76VarB;
            j76VarB.f = j76VarB;
            return j76VarB;
        }
        j76 j76Var2 = j76Var.g;
        j76Var2.getClass();
        if (j76Var2.c + i <= 8192 && j76Var2.e) {
            return j76Var2;
        }
        j76 j76VarB2 = s76.b();
        j76Var2.b(j76VarB2);
        return j76VarB2;
    }

    public final void S(zb0 zb0Var) {
        zb0Var.getClass();
        zb0Var.r(this, zb0Var.d());
    }

    public final void T(sr6 sr6Var) {
        sr6Var.getClass();
        while (sr6Var.i(this, 8192L) != -1) {
        }
    }

    public final void V(int i) {
        j76 j76VarR = R(1);
        byte[] bArr = j76VarR.a;
        int i2 = j76VarR.c;
        j76VarR.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.m++;
    }

    public final void W(long j) {
        boolean z;
        if (j == 0) {
            V(48);
            return;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                h0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        j76 j76VarR = R(i);
        byte[] bArr = j76VarR.a;
        int i2 = j76VarR.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        j76VarR.c += i;
        this.m += (long) i;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 Z(long j) {
        W(j);
        return this;
    }

    @Override // defpackage.g90
    public final long a0() throws EOFException {
        int i;
        if (this.m == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            j76 j76Var = this.i;
            j76Var.getClass();
            byte[] bArr = j76Var.a;
            int i3 = j76Var.b;
            int i4 = j76Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(u14.J(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    t80 t80Var = new t80();
                    t80Var.d0(j);
                    t80Var.V(b);
                    throw new NumberFormatException("Number too large: ".concat(t80Var.M()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.i = j76Var.a();
                s76.a(j76Var);
            } else {
                j76Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.i != null);
        this.m -= (long) i2;
        return j;
    }

    @Override // defpackage.g90, defpackage.f90
    public final t80 b() {
        return this;
    }

    public final void c() {
        skip(this.m);
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 c0(zb0 zb0Var) {
        S(zb0Var);
        return this;
    }

    public final Object clone() {
        t80 t80Var = new t80();
        if (this.m != 0) {
            j76 j76Var = this.i;
            j76Var.getClass();
            j76 j76VarC = j76Var.c();
            t80Var.i = j76VarC;
            j76VarC.g = j76VarC;
            j76VarC.f = j76VarC;
            for (j76 j76Var2 = j76Var.f; j76Var2 != j76Var; j76Var2 = j76Var2.f) {
                j76 j76Var3 = j76VarC.g;
                j76Var3.getClass();
                j76Var2.getClass();
                j76Var3.b(j76Var2.c());
            }
            t80Var.m = this.m;
        }
        return t80Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.bn6
    public final void close() {
    }

    public final void d0(long j) {
        if (j == 0) {
            V(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        j76 j76VarR = R(i);
        byte[] bArr = j76VarR.a;
        int i2 = j76VarR.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        j76VarR.c += i;
        this.m += (long) i;
    }

    public final long e() {
        long j = this.m;
        if (j == 0) {
            return 0L;
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        j76 j76Var2 = j76Var.g;
        j76Var2.getClass();
        int i = j76Var2.c;
        return (i >= 8192 || !j76Var2.e) ? j : j - ((long) (i - j76Var2.b));
    }

    public final void e0(int i) {
        j76 j76VarR = R(4);
        byte[] bArr = j76VarR.a;
        int i2 = j76VarR.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        j76VarR.c = i2 + 4;
        this.m += 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t80)) {
            return false;
        }
        long j = this.m;
        t80 t80Var = (t80) obj;
        if (j != t80Var.m) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        j76 j76Var2 = t80Var.i;
        j76Var2.getClass();
        int i = j76Var.b;
        int i2 = j76Var2.b;
        long j2 = 0;
        while (j2 < this.m) {
            long jMin = Math.min(j76Var.c - i, j76Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (j76Var.a[i] != j76Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == j76Var.c) {
                j76Var = j76Var.f;
                j76Var.getClass();
                i = j76Var.b;
            }
            if (i2 == j76Var2.c) {
                j76Var2 = j76Var2.f;
                j76Var2.getClass();
                i2 = j76Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final void f0(int i) {
        j76 j76VarR = R(2);
        byte[] bArr = j76VarR.a;
        int i2 = j76VarR.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        j76VarR.c = i2 + 2;
        this.m += 2;
    }

    @Override // defpackage.f90, defpackage.bn6, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.g90
    public final void g(long j) throws EOFException {
        if (this.m < j) {
            throw new EOFException();
        }
    }

    public final void g0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            ed0.d(gn4.l(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            ed0.d(oj5.k("endIndex < beginIndex: ", i2, " < ", i));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbS = gn4.s(i2, "endIndex > string.length: ", " > ");
            sbS.append(str.length());
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                j76 j76VarR = R(1);
                byte[] bArr = j76VarR.a;
                int i3 = j76VarR.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = j76VarR.c;
                int i6 = (i3 + i) - i5;
                j76VarR.c = i5 + i6;
                this.m += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    j76 j76VarR2 = R(2);
                    byte[] bArr2 = j76VarR2.a;
                    int i7 = j76VarR2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | Token.CASE);
                    j76VarR2.c = i7 + 2;
                    this.m += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    j76 j76VarR3 = R(3);
                    byte[] bArr3 = j76VarR3.a;
                    int i8 = j76VarR3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | Token.CASE);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | Token.CASE);
                    j76VarR3.c = i8 + 3;
                    this.m += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        V(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        j76 j76VarR4 = R(4);
                        byte[] bArr4 = j76VarR4.a;
                        int i11 = j76VarR4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | Token.CASE);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | Token.CASE);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | Token.CASE);
                        j76VarR4.c = i11 + 4;
                        this.m += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void h(t80 t80Var, long j, long j2) {
        t80Var.getClass();
        long j3 = j;
        u14.g(this.m, j3, j2);
        if (j2 == 0) {
            return;
        }
        t80Var.m += j2;
        j76 j76Var = this.i;
        while (true) {
            j76Var.getClass();
            long j4 = j76Var.c - j76Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            j76Var = j76Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            j76Var.getClass();
            j76 j76VarC = j76Var.c();
            int i = j76VarC.b + ((int) j3);
            j76VarC.b = i;
            j76VarC.c = Math.min(i + ((int) j5), j76VarC.c);
            j76 j76Var2 = t80Var.i;
            if (j76Var2 == null) {
                j76VarC.g = j76VarC;
                j76VarC.f = j76VarC;
                t80Var.i = j76VarC;
            } else {
                j76 j76Var3 = j76Var2.g;
                j76Var3.getClass();
                j76Var3.b(j76VarC);
            }
            j5 -= (long) (j76VarC.c - j76VarC.b);
            j76Var = j76Var.f;
            j3 = 0;
        }
    }

    public final void h0(String str) {
        str.getClass();
        g0(0, str.length(), str);
    }

    public final int hashCode() {
        j76 j76Var = this.i;
        if (j76Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = j76Var.c;
            for (int i3 = j76Var.b; i3 < i2; i3++) {
                i = (i * 31) + j76Var.a[i3];
            }
            j76Var = j76Var.f;
            j76Var.getClass();
        } while (j76Var != this.i);
        return i;
    }

    @Override // defpackage.sr6
    public final long i(t80 t80Var, long j) {
        t80Var.getClass();
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.m;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        t80Var.K(this, j);
        return j;
    }

    public final void i0(int i) {
        if (i < 128) {
            V(i);
            return;
        }
        if (i < 2048) {
            j76 j76VarR = R(2);
            byte[] bArr = j76VarR.a;
            int i2 = j76VarR.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | Token.CASE);
            j76VarR.c = i2 + 2;
            this.m += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            V(63);
            return;
        }
        if (i < 65536) {
            j76 j76VarR2 = R(3);
            byte[] bArr2 = j76VarR2.a;
            int i3 = j76VarR2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | Token.CASE);
            bArr2[i3 + 2] = (byte) ((i & 63) | Token.CASE);
            j76VarR2.c = i3 + 3;
            this.m += 3;
            return;
        }
        if (i > 1114111) {
            ed0.j("Unexpected code point: 0x".concat(u14.K(i)));
            return;
        }
        j76 j76VarR3 = R(4);
        byte[] bArr3 = j76VarR3.a;
        int i4 = j76VarR3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | Token.CASE);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | Token.CASE);
        bArr3[i4 + 3] = (byte) ((i & 63) | Token.CASE);
        j76VarR3.c = i4 + 4;
        this.m += 4;
    }

    @Override // defpackage.g90
    public final InputStream inputStream() {
        return new u50(this, (byte) 1);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.g90
    public final zb0 k(long j) {
        if (j < 0 || j > 2147483647L) {
            ed0.d(g21.l(j, "byteCount: "));
            return null;
        }
        if (this.m < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new zb0(B(j));
        }
        zb0 zb0VarP = P((int) j);
        skip(j);
        return zb0VarP;
    }

    public final byte n(long j) {
        u14.g(this.m, j, 1L);
        j76 j76Var = this.i;
        j76Var.getClass();
        long j2 = this.m;
        if (j2 - j < j) {
            while (j2 > j) {
                j76Var = j76Var.g;
                j76Var.getClass();
                j2 -= (long) (j76Var.c - j76Var.b);
            }
            return j76Var.a[(int) ((((long) j76Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = j76Var.c;
            int i2 = j76Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return j76Var.a[(int) ((((long) i2) + j) - j3)];
            }
            j76Var = j76Var.f;
            j76Var.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.g90
    public final byte[] q() {
        return B(this.m);
    }

    public final long r(byte b, long j, long j2) {
        j76 j76Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.m);
            oj5.A(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.m;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (j76Var = this.i) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                j76Var = j76Var.g;
                j76Var.getClass();
                j4 -= (long) (j76Var.c - j76Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = j76Var.a;
                int iMin = (int) Math.min(j76Var.c, (((long) j76Var.b) + j2) - j4);
                for (int i = (int) ((((long) j76Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - j76Var.b)) + j4;
                    }
                }
                j4 += (long) (j76Var.c - j76Var.b);
                j76Var = j76Var.f;
                j76Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (j76Var.c - j76Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            j76Var = j76Var.f;
            j76Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = j76Var.a;
            int iMin2 = (int) Math.min(j76Var.c, (((long) j76Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) j76Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - j76Var.b)) + j3;
                }
            }
            j3 += (long) (j76Var.c - j76Var.b);
            j76Var = j76Var.f;
            j76Var.getClass();
            j = j3;
        }
        return -1L;
    }

    public final int read(byte[] bArr, int i, int i2) {
        u14.g(bArr.length, i, i2);
        j76 j76Var = this.i;
        if (j76Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, j76Var.c - j76Var.b);
        byte[] bArr2 = j76Var.a;
        int i3 = j76Var.b;
        qr.K(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = j76Var.b + iMin;
        j76Var.b = i4;
        this.m -= (long) iMin;
        if (i4 == j76Var.c) {
            this.i = j76Var.a();
            s76.a(j76Var);
        }
        return iMin;
    }

    @Override // defpackage.g90
    public final byte readByte() {
        if (this.m == 0) {
            throw new EOFException();
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        int i = j76Var.b;
        int i2 = j76Var.c;
        int i3 = i + 1;
        byte b = j76Var.a[i];
        this.m--;
        if (i3 != i2) {
            j76Var.b = i3;
            return b;
        }
        this.i = j76Var.a();
        s76.a(j76Var);
        return b;
    }

    @Override // defpackage.g90
    public final int readInt() throws EOFException {
        if (this.m < 4) {
            throw new EOFException();
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        int i = j76Var.b;
        int i2 = j76Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = j76Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.m -= 4;
        if (i5 != i2) {
            j76Var.b = i5;
            return i6;
        }
        this.i = j76Var.a();
        s76.a(j76Var);
        return i6;
    }

    @Override // defpackage.g90
    public final short readShort() throws EOFException {
        if (this.m < 2) {
            throw new EOFException();
        }
        j76 j76Var = this.i;
        j76Var.getClass();
        int i = j76Var.b;
        int i2 = j76Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = j76Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.m -= 2;
        if (i5 == i2) {
            this.i = j76Var.a();
            s76.a(j76Var);
        } else {
            j76Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.g90
    public final boolean request(long j) {
        return this.m >= j;
    }

    @Override // defpackage.g90
    public final void skip(long j) {
        while (j > 0) {
            j76 j76Var = this.i;
            if (j76Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, j76Var.c - j76Var.b);
            long j2 = iMin;
            this.m -= j2;
            j -= j2;
            int i = j76Var.b + iMin;
            j76Var.b = i;
            if (i == j76Var.c) {
                this.i = j76Var.a();
                s76.a(j76Var);
            }
        }
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        return x97.d;
    }

    public final String toString() {
        long j = this.m;
        if (j <= 2147483647L) {
            return P((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.m).toString());
    }

    public final boolean u() {
        return this.m == 0;
    }

    @Override // defpackage.g90
    public final int v(jz4 jz4Var) {
        jz4Var.getClass();
        int iB = b.b(this, jz4Var, false);
        if (iB == -1) {
            return -1;
        }
        skip(jz4Var.i[iB].d());
        return iB;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        u14.g(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            j76 j76VarR = R(1);
            int iMin = Math.min(i3 - i, 8192 - j76VarR.c);
            int i4 = i + iMin;
            qr.K(j76VarR.c, i, i4, bArr, j76VarR.a);
            j76VarR.c += iMin;
            i = i4;
        }
        this.m += j;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 writeByte(int i) {
        V(i);
        return this;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 writeInt(int i) {
        e0(i);
        return this;
    }

    @Override // defpackage.f90
    public final /* bridge */ /* synthetic */ f90 writeShort(int i) {
        f0(i);
        return this;
    }

    public final long x(zb0 zb0Var) {
        int i;
        int i2;
        zb0Var.getClass();
        j76 j76Var = this.i;
        if (j76Var == null) {
            return -1L;
        }
        long j = this.m;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                j76Var = j76Var.g;
                j76Var.getClass();
                j -= (long) (j76Var.c - j76Var.b);
            }
            if (zb0Var.d() == 2) {
                byte bI = zb0Var.i(0);
                byte bI2 = zb0Var.i(1);
                while (j < this.m) {
                    byte[] bArr = j76Var.a;
                    i = (int) ((((long) j76Var.b) + j2) - j);
                    int i3 = j76Var.c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (j76Var.c - j76Var.b)) + j;
                            j76Var = j76Var.f;
                            j76Var.getClass();
                            j = j2;
                        } else {
                            byte b = bArr[i];
                            if (b == bI || b == bI2) {
                                i2 = j76Var.b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrH = zb0Var.h();
            while (j < this.m) {
                byte[] bArr2 = j76Var.a;
                i = (int) ((((long) j76Var.b) + j2) - j);
                int i4 = j76Var.c;
                while (true) {
                    if (i < i4) {
                        byte b2 = bArr2[i];
                        int length = bArrH.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b2 == bArrH[i5]) {
                                i2 = j76Var.b;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        j2 = ((long) (j76Var.c - j76Var.b)) + j;
                        j76Var = j76Var.f;
                        j76Var.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (j76Var.c - j76Var.b)) + j;
            if (j3 > 0) {
                break;
            }
            j76Var = j76Var.f;
            j76Var.getClass();
            j = j3;
        }
        if (zb0Var.d() == 2) {
            byte bI3 = zb0Var.i(0);
            byte bI4 = zb0Var.i(1);
            while (j < this.m) {
                byte[] bArr3 = j76Var.a;
                i = (int) ((((long) j76Var.b) + j2) - j);
                int i6 = j76Var.c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (j76Var.c - j76Var.b)) + j;
                        j76Var = j76Var.f;
                        j76Var.getClass();
                        j = j2;
                    } else {
                        byte b3 = bArr3[i];
                        if (b3 == bI3 || b3 == bI4) {
                            i2 = j76Var.b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrH2 = zb0Var.h();
        while (j < this.m) {
            byte[] bArr4 = j76Var.a;
            i = (int) ((((long) j76Var.b) + j2) - j);
            int i7 = j76Var.c;
            while (true) {
                if (i < i7) {
                    byte b4 = bArr4[i];
                    int length2 = bArrH2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b4 == bArrH2[i8]) {
                            i2 = j76Var.b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (j76Var.c - j76Var.b)) + j;
                    j76Var = j76Var.f;
                    j76Var.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    @Override // defpackage.g90
    public final String z(long j) throws EOFException {
        if (j < 0) {
            ed0.d(g21.l(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jR = r((byte) 10, 0L, j2);
        if (jR != -1) {
            return b.a(this, jR);
        }
        if (j2 < this.m && n(j2 - 1) == 13 && n(j2) == 10) {
            return b.a(this, j2);
        }
        t80 t80Var = new t80();
        h(t80Var, 0L, Math.min(32L, this.m));
        throw new EOFException("\\n not found: limit=" + Math.min(this.m, j) + " content=" + t80Var.k(t80Var.m).e() + (char) 8230);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            j76 j76VarR = R(1);
            int iMin = Math.min(i, 8192 - j76VarR.c);
            byteBuffer.get(j76VarR.a, j76VarR.c, iMin);
            i -= iMin;
            j76VarR.c += iMin;
        }
        this.m += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        j76 j76Var = this.i;
        if (j76Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), j76Var.c - j76Var.b);
        byteBuffer.put(j76Var.a, j76Var.b, iMin);
        int i = j76Var.b + iMin;
        j76Var.b = i;
        this.m -= (long) iMin;
        if (i == j76Var.c) {
            this.i = j76Var.a();
            s76.a(j76Var);
        }
        return iMin;
    }

    @Override // defpackage.f90
    public final f90 write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }
}
