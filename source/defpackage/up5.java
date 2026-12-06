package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class up5 implements g90 {
    public final sr6 i;
    public final t80 m;
    public boolean n;

    public up5(sr6 sr6Var) {
        sr6Var.getClass();
        this.i = sr6Var;
        this.m = new t80();
    }

    @Override // defpackage.g90
    public final long D(f90 f90Var) {
        t80 t80Var;
        long j = 0;
        while (true) {
            sr6 sr6Var = this.i;
            t80Var = this.m;
            if (sr6Var.i(t80Var, 8192L) == -1) {
                break;
            }
            long jE = t80Var.e();
            if (jE > 0) {
                j += jE;
                f90Var.K(t80Var, jE);
            }
        }
        long j2 = t80Var.m;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        f90Var.K(t80Var, j2);
        return j3;
    }

    @Override // defpackage.g90
    public final String L(Charset charset) {
        sr6 sr6Var = this.i;
        t80 t80Var = this.m;
        t80Var.T(sr6Var);
        return t80Var.F(t80Var.m, charset);
    }

    @Override // defpackage.g90
    public final String Q() {
        return z(Long.MAX_VALUE);
    }

    @Override // defpackage.g90
    public final long a0() {
        t80 t80Var;
        g(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zRequest = request(i2);
            t80Var = this.m;
            if (!zRequest) {
                break;
            }
            byte bN = t80Var.n(i);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                if (i != 0) {
                    break;
                }
                kh7.k(16);
                String string = Integer.toString(bN, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return t80Var.a0();
    }

    @Override // defpackage.g90, defpackage.f90
    public final t80 b() {
        return this.m;
    }

    public final long c(byte b, long j, long j2) {
        if (this.n) {
            ed0.l("closed");
            return 0L;
        }
        if (0 > j2) {
            ed0.d(g21.l(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            t80 t80Var = this.m;
            byte b2 = b;
            long j3 = j2;
            long jR = t80Var.r(b2, jMax, j3);
            if (jR != -1) {
                return jR;
            }
            long j4 = t80Var.m;
            if (j4 >= j3 || this.i.i(t80Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.i.close();
        this.m.c();
    }

    public final int e() {
        g(4L);
        int i = this.m.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.g90
    public final void g(long j) {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    public final long h() throws EOFException {
        char c;
        char c2;
        long j;
        g(8L);
        t80 t80Var = this.m;
        if (t80Var.m < 8) {
            throw new EOFException();
        }
        j76 j76Var = t80Var.i;
        j76Var.getClass();
        int i = j76Var.b;
        int i2 = j76Var.c;
        if (i2 - i < 8) {
            j = ((((long) t80Var.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) t80Var.readInt()));
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = j76Var.a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j2 = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            long j3 = j2 | (((long) bArr[i3]) & 255);
            t80Var.m -= 8;
            if (i4 == i2) {
                t80Var.i = j76Var.a();
                s76.a(j76Var);
            } else {
                j76Var.b = i4;
            }
            j = j3;
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> c2) | ((280375465082880L & j) >>> c) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << c) | ((65280 & j) << c2);
    }

    @Override // defpackage.sr6
    public final long i(t80 t80Var, long j) {
        t80Var.getClass();
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.n) {
            ed0.l("closed");
            return 0L;
        }
        t80 t80Var2 = this.m;
        if (t80Var2.m == 0 && this.i.i(t80Var2, 8192L) == -1) {
            return -1L;
        }
        return t80Var2.i(t80Var, Math.min(j, t80Var2.m));
    }

    @Override // defpackage.g90
    public final InputStream inputStream() {
        return new u50(this, (byte) 3);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.n;
    }

    public final short j() {
        g(2L);
        return this.m.E();
    }

    @Override // defpackage.g90
    public final zb0 k(long j) {
        g(j);
        return this.m.k(j);
    }

    public final String n(long j) {
        g(j);
        return this.m.F(j, cj0.a);
    }

    @Override // defpackage.g90
    public final byte[] q() {
        sr6 sr6Var = this.i;
        t80 t80Var = this.m;
        t80Var.T(sr6Var);
        return t80Var.B(t80Var.m);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        t80 t80Var = this.m;
        if (t80Var.m == 0 && this.i.i(t80Var, 8192L) == -1) {
            return -1;
        }
        return t80Var.read(byteBuffer);
    }

    @Override // defpackage.g90
    public final byte readByte() {
        g(1L);
        return this.m.readByte();
    }

    @Override // defpackage.g90
    public final int readInt() {
        g(4L);
        return this.m.readInt();
    }

    @Override // defpackage.g90
    public final short readShort() {
        g(2L);
        return this.m.readShort();
    }

    @Override // defpackage.g90
    public final boolean request(long j) {
        t80 t80Var;
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount < 0: "));
            return false;
        }
        if (this.n) {
            ed0.l("closed");
            return false;
        }
        do {
            t80Var = this.m;
            if (t80Var.m >= j) {
                return true;
            }
        } while (this.i.i(t80Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.g90
    public final void skip(long j) {
        if (this.n) {
            ed0.l("closed");
            return;
        }
        while (j > 0) {
            t80 t80Var = this.m;
            if (t80Var.m == 0 && this.i.i(t80Var, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, t80Var.m);
            t80Var.skip(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        return this.i.timeout();
    }

    public final String toString() {
        return "buffer(" + this.i + ')';
    }

    public final boolean u() {
        if (this.n) {
            ed0.l("closed");
            return false;
        }
        t80 t80Var = this.m;
        return t80Var.u() && this.i.i(t80Var, 8192L) == -1;
    }

    @Override // defpackage.g90
    public final int v(jz4 jz4Var) {
        t80 t80Var;
        jz4Var.getClass();
        if (this.n) {
            ed0.l("closed");
            return 0;
        }
        do {
            t80Var = this.m;
            int iB = b.b(t80Var, jz4Var, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                t80Var.skip(jz4Var.i[iB].d());
                return iB;
            }
        } while (this.i.i(t80Var, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.g90
    public final String z(long j) {
        if (j < 0) {
            ed0.d(g21.l(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jC = c((byte) 10, 0L, j2);
        t80 t80Var = this.m;
        if (jC != -1) {
            return b.a(t80Var, jC);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && t80Var.n(j2 - 1) == 13 && request(j2 + 1) && t80Var.n(j2) == 10) {
            return b.a(t80Var, j2);
        }
        t80 t80Var2 = new t80();
        t80Var.h(t80Var2, 0L, Math.min(32L, t80Var.m));
        throw new EOFException("\\n not found: limit=" + Math.min(t80Var.m, j) + " content=" + t80Var2.k(t80Var2.m).e() + (char) 8230);
    }
}
