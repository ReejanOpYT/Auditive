package defpackage;

import java.io.EOFException;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s80 implements tr6, AutoCloseable, Flushable {
    public i76 i;
    public i76 m;
    public long n;

    public final /* synthetic */ i76 A(int i) {
        if (i < 1 || i > 8192) {
            ed0.d(gn4.m(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        i76 i76Var = this.m;
        if (i76Var == null) {
            i76 i76VarB = t76.b();
            this.i = i76VarB;
            this.m = i76VarB;
            return i76VarB;
        }
        if (i76Var.c + i <= 8192 && i76Var.e) {
            return i76Var;
        }
        i76 i76VarB2 = t76.b();
        i76Var.e(i76VarB2);
        this.m = i76VarB2;
        return i76VarB2;
    }

    public final void B(s80 s80Var, long j) {
        i76 i76VarB;
        if (s80Var == this) {
            ed0.j("source == this");
            return;
        }
        long j2 = s80Var.n;
        if (0 > j2 || j2 < j || j < 0) {
            ed0.j(g21.m(j2, "))", gn4.t(j, "offset (0) and byteCount (", ") are not within the range [0..size(")));
            return;
        }
        while (j > 0) {
            i76 i76Var = s80Var.i;
            i76Var.getClass();
            int i = 0;
            if (j < i76Var.b()) {
                i76 i76Var2 = this.m;
                if (i76Var2 != null && i76Var2.e) {
                    long j3 = ((long) i76Var2.c) + j;
                    bt5 bt5Var = i76Var2.d;
                    if (j3 - ((long) ((bt5Var == null || bt5Var.a <= 0) ? i76Var2.b : 0)) <= 8192) {
                        i76 i76Var3 = s80Var.i;
                        i76Var3.getClass();
                        i76Var3.g(i76Var2, (int) j);
                        s80Var.n -= j;
                        this.n += j;
                        return;
                    }
                }
                i76 i76Var4 = s80Var.i;
                i76Var4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i76Var4.c - i76Var4.b) {
                    ed0.j("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    i76VarB = i76Var4.f();
                } else {
                    i76VarB = t76.b();
                    byte[] bArr = i76Var4.a;
                    byte[] bArr2 = i76VarB.a;
                    int i3 = i76Var4.b;
                    qr.Q(bArr, bArr2, 0, i3, i3 + i2, 2);
                }
                i76VarB.c = i76VarB.b + i2;
                i76Var4.b += i2;
                i76 i76Var5 = i76Var4.g;
                if (i76Var5 != null) {
                    i76Var5.e(i76VarB);
                } else {
                    i76VarB.f = i76Var4;
                    i76Var4.g = i76VarB;
                }
                s80Var.i = i76VarB;
            }
            i76 i76Var6 = s80Var.i;
            i76Var6.getClass();
            long jB = i76Var6.b();
            i76 i76VarD = i76Var6.d();
            s80Var.i = i76VarD;
            if (i76VarD == null) {
                s80Var.m = null;
            }
            if (this.i == null) {
                this.i = i76Var6;
                this.m = i76Var6;
            } else {
                i76 i76Var7 = this.m;
                i76Var7.getClass();
                i76Var7.e(i76Var6);
                i76 i76Var8 = i76Var6.g;
                if (i76Var8 == null) {
                    ed0.l("cannot compact");
                    return;
                }
                if (i76Var8.e) {
                    int i4 = i76Var6.c - i76Var6.b;
                    int i5 = 8192 - i76Var8.c;
                    i76Var8.getClass();
                    bt5 bt5Var2 = i76Var8.d;
                    if (bt5Var2 == null || bt5Var2.a <= 0) {
                        i76 i76Var9 = i76Var6.g;
                        i76Var9.getClass();
                        i = i76Var9.b;
                    }
                    if (i4 <= i5 + i) {
                        i76 i76Var10 = i76Var6.g;
                        i76Var10.getClass();
                        i76Var6.g(i76Var10, i4);
                        if (i76Var6.d() != null) {
                            ed0.l("Check failed.");
                            return;
                        } else {
                            t76.a(i76Var6);
                            i76Var6 = i76Var10;
                        }
                    }
                }
                this.m = i76Var6;
                if (i76Var6.g == null) {
                    this.i = i76Var6;
                }
            }
            s80Var.n -= jB;
            this.n += jB;
            j -= jB;
        }
    }

    public final void C(tr6 tr6Var, long j) throws EOFException {
        tr6Var.getClass();
        if (j < 0) {
            ed0.d(gn4.o(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long jT = tr6Var.t(this, j2);
            if (jT == -1) {
                throw new EOFException(g21.m(j - j2, " were read.", gn4.t(j, "Source exhausted before reading ", " bytes. Only ")));
            }
            j2 -= jT;
        }
    }

    public final void E(byte b) {
        i76 i76VarA = A(1);
        byte[] bArr = i76VarA.a;
        int i = i76VarA.c;
        i76VarA.c = i + 1;
        bArr[i] = b;
        this.n++;
    }

    public final void F(short s) {
        i76 i76VarA = A(2);
        byte[] bArr = i76VarA.a;
        int i = i76VarA.c;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        i76VarA.c = i + 2;
        this.n += 2;
    }

    @Override // defpackage.tr6
    public final int X(int i, byte[] bArr, int i2) {
        e58.h(bArr.length, i, i2);
        i76 i76Var = this.i;
        if (i76Var == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, i76Var.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = i76Var.a;
        int i4 = i76Var.b;
        qr.K(i, i4, i4 + i3, bArr2, bArr);
        i76Var.b += i3;
        this.n -= (long) iMin;
        if (pd1.R(i76Var)) {
            j();
        }
        return iMin;
    }

    @Override // defpackage.tr6
    public final s80 b() {
        return this;
    }

    public final byte c(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.n) {
            ed0.k(g21.m(this.n, "))", gn4.t(j, "position (", ") is not within the range [0..size(")));
            return (byte) 0;
        }
        i76 i76Var = this.i;
        if (j == 0) {
            i76Var.getClass();
            return i76Var.c(0);
        }
        i76Var.getClass();
        long j3 = this.n;
        if (j3 - j < j) {
            i76 i76Var2 = this.m;
            while (i76Var2 != null && j3 > j) {
                j3 -= (long) (i76Var2.c - i76Var2.b);
                if (j3 <= j) {
                    break;
                }
                i76Var2 = i76Var2.g;
            }
            i76Var2.getClass();
            return i76Var2.c((int) (j - j3));
        }
        i76 i76Var3 = this.i;
        while (i76Var3 != null) {
            long j4 = ((long) (i76Var3.c - i76Var3.b)) + j2;
            if (j4 > j) {
                break;
            }
            i76Var3 = i76Var3.f;
            j2 = j4;
        }
        i76Var3.getClass();
        return i76Var3.c((int) (j - j2));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    public final nq5 e() {
        return new nq5(new q55(this));
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.tr6
    public final void g(long j) throws EOFException {
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount: "));
            return;
        }
        if (this.n >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.n + ", required: " + j + ')');
    }

    public final void h(s80 s80Var, long j) throws EOFException {
        s80Var.getClass();
        if (j < 0) {
            ed0.d(gn4.o(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.n;
        if (j2 >= j) {
            s80Var.B(this, j);
        } else {
            s80Var.B(this, j2);
            throw new EOFException(g21.m(this.n, " bytes were written.", gn4.t(j, "Buffer exhausted before writing ", " bytes. Only ")));
        }
    }

    public final void j() {
        i76 i76Var = this.i;
        i76Var.getClass();
        i76 i76Var2 = i76Var.f;
        this.i = i76Var2;
        if (i76Var2 == null) {
            this.m = null;
        } else {
            i76Var2.g = null;
        }
        i76Var.f = null;
        t76.a(i76Var);
    }

    public final /* synthetic */ void n() {
        i76 i76Var = this.m;
        i76Var.getClass();
        i76 i76Var2 = i76Var.g;
        this.m = i76Var2;
        if (i76Var2 == null) {
            this.i = null;
        } else {
            i76Var2.f = null;
        }
        i76Var.g = null;
        t76.a(i76Var);
    }

    public final void r(long j) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.n + ", required: " + j + ')');
    }

    @Override // defpackage.tr6
    public final byte readByte() throws EOFException {
        i76 i76Var = this.i;
        if (i76Var == null) {
            r(1L);
            throw null;
        }
        int iB = i76Var.b();
        if (iB == 0) {
            j();
            return readByte();
        }
        byte[] bArr = i76Var.a;
        int i = i76Var.b;
        i76Var.b = i + 1;
        byte b = bArr[i];
        this.n--;
        if (iB == 1) {
            j();
        }
        return b;
    }

    @Override // defpackage.tr6
    public final int readInt() throws EOFException {
        i76 i76Var = this.i;
        if (i76Var == null) {
            r(4L);
            throw null;
        }
        int iB = i76Var.b();
        if (iB < 4) {
            g(4L);
            if (iB == 0) {
                j();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = i76Var.a;
        int i = i76Var.b;
        int i2 = (bArr[i + 3] & 255) | ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        i76Var.b = i + 4;
        this.n -= 4;
        if (iB == 4) {
            j();
        }
        return i2;
    }

    @Override // defpackage.tr6
    public final long readLong() throws EOFException {
        i76 i76Var = this.i;
        if (i76Var == null) {
            r(8L);
            throw null;
        }
        int iB = i76Var.b();
        if (iB < 8) {
            g(8L);
            if (iB != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            j();
            return readLong();
        }
        byte[] bArr = i76Var.a;
        int i = i76Var.b;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i + 7]) & 255);
        i76Var.b = i + 8;
        this.n -= 8;
        if (iB == 8) {
            j();
        }
        return j;
    }

    public final short readShort() throws EOFException {
        i76 i76Var = this.i;
        if (i76Var == null) {
            r(2L);
            throw null;
        }
        int iB = i76Var.b();
        if (iB < 2) {
            g(2L);
            if (iB == 0) {
                j();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = i76Var.a;
        int i = i76Var.b;
        short s = (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
        i76Var.b = i + 2;
        this.n -= 2;
        if (iB == 2) {
            j();
        }
        return s;
    }

    @Override // defpackage.tr6
    public final boolean request(long j) {
        if (j >= 0) {
            return this.n >= j;
        }
        ed0.d(gn4.o(j, "byteCount: ", " < 0"));
        return false;
    }

    public final void skip(long j) {
        if (j < 0) {
            ed0.d(gn4.o(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            i76 i76Var = this.i;
            if (i76Var == null) {
                throw new EOFException(gn4.o(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, i76Var.c - i76Var.b);
            long j3 = iMin;
            this.n -= j3;
            j2 -= j3;
            int i = i76Var.b + iMin;
            i76Var.b = i;
            if (i == i76Var.c) {
                j();
            }
        }
    }

    @Override // defpackage.gp5
    public final long t(s80 s80Var, long j) {
        if (j < 0) {
            ed0.d(gn4.o(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.n;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        s80Var.B(this, j);
        return j;
    }

    public final String toString() {
        long j = this.n;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.n > 64 ? 1 : 0));
        int i = 0;
        for (i76 i76Var = this.i; i76Var != null; i76Var = i76Var.f) {
            int i2 = 0;
            while (i < iMin && i2 < i76Var.b()) {
                int i3 = i2 + 1;
                byte bC = i76Var.c(i2);
                i++;
                char[] cArr = e58.S;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.n > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.n + " hex=" + ((Object) sb) + ')';
    }

    @Override // defpackage.tr6
    public final boolean u() {
        return this.n == 0;
    }

    public final long w(gp5 gp5Var) {
        gp5Var.getClass();
        long j = 0;
        while (true) {
            long jT = gp5Var.t(this, 8192L);
            if (jT == -1) {
                return j;
            }
            j += jT;
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        e58.h(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            i76 i76VarA = A(1);
            int iMin = Math.min(i2 - i3, i76VarA.a()) + i3;
            qr.K(i76VarA.c, i3, iMin, bArr, i76VarA.a);
            i76VarA.c = (iMin - i3) + i76VarA.c;
            i3 = iMin;
        }
        this.n += (long) (i2 - i);
    }

    public final long x(s80 s80Var) {
        s80Var.getClass();
        long j = this.n;
        if (j > 0) {
            s80Var.B(this, j);
        }
        return j;
    }
}
