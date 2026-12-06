package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l71 implements k02 {
    public final q31 m;
    public final long n;
    public long o;
    public int q;
    public int r;
    public byte[] p = new byte[65536];
    public final byte[] i = new byte[4096];

    static {
        f54.a("media3.extractor");
    }

    public l71(q31 q31Var, long j, long j2) {
        this.m = q31Var;
        this.o = j;
        this.n = j2;
    }

    @Override // defpackage.k02
    public final boolean a(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.r;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.p, 0, bArr, i, iMin);
            e(iMin);
        }
        int iC = iMin;
        while (iC < i2 && iC != -1) {
            iC = c(bArr, i, i2, iC, z);
        }
        if (iC != -1) {
            this.o += (long) iC;
        }
        return iC != -1;
    }

    public final void b(int i) {
        int i2 = this.q + i;
        byte[] bArr = this.p;
        if (i2 > bArr.length) {
            this.p = Arrays.copyOf(this.p, nl7.j(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int c(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.m.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.k02
    public final void d(int i, byte[] bArr, int i2) {
        g(bArr, i, i2, false);
    }

    public final void e(int i) {
        int i2 = this.r - i;
        this.r = i2;
        this.q = 0;
        byte[] bArr = this.p;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.p = bArr2;
    }

    @Override // defpackage.k02
    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        if (!t(i2, z)) {
            return false;
        }
        System.arraycopy(this.p, this.q - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.k02
    public final long getLength() {
        return this.n;
    }

    @Override // defpackage.k02
    public final long getPosition() {
        return this.o;
    }

    @Override // defpackage.k02
    public final long j() {
        return this.o + ((long) this.q);
    }

    @Override // defpackage.k02
    public final void k(int i) throws EOFException, InterruptedIOException {
        t(i, false);
    }

    @Override // defpackage.k02
    public final int l(int i, byte[] bArr, int i2) throws EOFException, InterruptedIOException {
        l71 l71Var;
        int iMin;
        b(i2);
        int i3 = this.r;
        int i4 = this.q;
        int i5 = i3 - i4;
        if (i5 == 0) {
            l71Var = this;
            iMin = l71Var.c(this.p, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            l71Var.r += iMin;
        } else {
            l71Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(l71Var.p, l71Var.q, bArr, i, iMin);
        l71Var.q += iMin;
        return iMin;
    }

    @Override // defpackage.k02
    public final int m(int i) throws EOFException, InterruptedIOException {
        l71 l71Var;
        int iMin = Math.min(this.r, i);
        e(iMin);
        if (iMin == 0) {
            byte[] bArr = this.i;
            l71Var = this;
            iMin = l71Var.c(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            l71Var = this;
        }
        if (iMin != -1) {
            l71Var.o += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.k02
    public final void p() {
        this.q = 0;
    }

    @Override // defpackage.k02
    public final void q(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.r, i);
        e(iMin);
        int iC = iMin;
        while (iC < i && iC != -1) {
            byte[] bArr = this.i;
            iC = c(bArr, -iC, Math.min(i, bArr.length + iC), iC, false);
        }
        if (iC != -1) {
            this.o += (long) iC;
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        l71 l71Var;
        int i3 = this.r;
        int iC = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.p, 0, bArr, i, iMin);
            e(iMin);
            iC = iMin;
        }
        if (iC == 0) {
            l71Var = this;
            iC = l71Var.c(bArr, i, i2, 0, true);
        } else {
            l71Var = this;
        }
        if (iC != -1) {
            l71Var.o += (long) iC;
        }
        return iC;
    }

    @Override // defpackage.k02
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        a(bArr, i, i2, false);
    }

    @Override // defpackage.k02
    public final boolean t(int i, boolean z) throws EOFException, InterruptedIOException {
        b(i);
        int iC = this.r - this.q;
        while (iC < i) {
            l71 l71Var = this;
            int i2 = i;
            boolean z2 = z;
            iC = l71Var.c(this.p, this.q, i2, iC, z2);
            if (iC == -1) {
                return false;
            }
            l71Var.r = l71Var.q + iC;
            this = l71Var;
            i = i2;
            z = z2;
        }
        this.q += i;
        return true;
    }
}
