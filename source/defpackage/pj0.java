package defpackage;

import android.os.SystemClock;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pj0 implements k31, k02, l02, hx4 {
    public final /* synthetic */ byte i;
    public long m;
    public Object n;

    public pj0(byte b) {
        this.i = b;
        switch (b) {
            case 2:
                break;
            case 5:
                this.n = Collections.synchronizedList(new ArrayList());
                break;
            default:
                this.m = 0L;
                break;
        }
    }

    public static long G(pj0 pj0Var, long j, float f) {
        long jE = pv4.e(pj0Var.m, j);
        pj0Var.m = jE;
        float fC = ((pz4) pj0Var.n) == null ? pv4.c(jE) : Math.abs(pj0Var.J(jE));
        if (fC <= 0.0f || fC < f) {
            return 9205357640488583168L;
        }
        pz4 pz4Var = (pz4) pj0Var.n;
        long j2 = pj0Var.m;
        if (pz4Var == null) {
            float fC2 = pv4.c(j2);
            return pv4.d(pj0Var.m, pv4.f((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) / fC2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / fC2)) & 4294967295L), f));
        }
        float fJ = pj0Var.J(j2) - (Math.signum(pj0Var.J(pj0Var.m)) * f);
        long j3 = pj0Var.m;
        pz4 pz4Var2 = (pz4) pj0Var.n;
        pz4 pz4Var3 = pz4.m;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pz4Var2 == pz4Var3 ? j3 & 4294967295L : j3 >> 32));
        if (((pz4) pj0Var.n) == pz4Var3) {
            return (((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fJ)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
    }

    public void A(int i) {
        if (i < 64) {
            this.m &= ~(1 << i);
            return;
        }
        pj0 pj0Var = (pj0) this.n;
        if (pj0Var != null) {
            pj0Var.A(i - 64);
        }
    }

    public int B(int i) {
        pj0 pj0Var = (pj0) this.n;
        if (pj0Var == null) {
            long j = this.m;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.m);
        }
        return Long.bitCount(this.m) + pj0Var.B(i - 64);
    }

    public void C() {
        if (((pj0) this.n) == null) {
            this.n = new pj0((byte) 0);
        }
    }

    public void D(on4 on4Var) {
        this.m++;
        Thread thread = new Thread(on4Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.m + ")");
        ((List) this.n).add(on4Var);
        thread.start();
    }

    public boolean E(int i) {
        if (i < 64) {
            return ((1 << i) & this.m) != 0;
        }
        C();
        return ((pj0) this.n).E(i - 64);
    }

    @Override // defpackage.l02
    public ae7 F(int i, int i2) {
        return ((l02) this.n).F(i, i2);
    }

    @Override // defpackage.l02
    public void H(b76 b76Var) {
        ((l02) this.n).H(new zt6(this, b76Var, b76Var));
    }

    public void I(int i, boolean z) {
        if (i >= 64) {
            C();
            ((pj0) this.n).I(i - 64, z);
            return;
        }
        long j = this.m;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.m = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            M(i);
        } else {
            A(i);
        }
        if (z2 || ((pj0) this.n) != null) {
            C();
            ((pj0) this.n).I(0, z2);
        }
    }

    public float J(long j) {
        return Float.intBitsToFloat((int) (((pz4) this.n) == pz4.m ? j >> 32 : j & 4294967295L));
    }

    public boolean K(int i) {
        if (i >= 64) {
            C();
            return ((pj0) this.n).K(i - 64);
        }
        long j = 1 << i;
        long j2 = this.m;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.m = j3;
        long j4 = j - 1;
        this.m = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        pj0 pj0Var = (pj0) this.n;
        if (pj0Var != null) {
            if (pj0Var.E(0)) {
                M(63);
            }
            ((pj0) this.n).K(0);
        }
        return z;
    }

    public void L() {
        this.m = 0L;
        pj0 pj0Var = (pj0) this.n;
        if (pj0Var != null) {
            pj0Var.L();
        }
    }

    public void M(int i) {
        if (i < 64) {
            this.m |= 1 << i;
        } else {
            C();
            ((pj0) this.n).M(i - 64);
        }
    }

    public void N(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Exception exc2 = (Exception) this.n;
        if (exc2 == null) {
            this.n = exc;
            this.m = 100 + jElapsedRealtime;
            exc2 = exc;
        }
        if (jElapsedRealtime >= this.m) {
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.n;
            this.n = null;
            throw exc3;
        }
    }

    @Override // defpackage.k02
    public boolean a(byte[] bArr, int i, int i2, boolean z) {
        return ((k02) this.n).a(bArr, 0, i2, z);
    }

    @Override // defpackage.k31
    public long b(long j) {
        return ((kk0) this.n).e[(int) j] - this.m;
    }

    @Override // defpackage.k31
    public long c(long j, long j2) {
        return ((kk0) this.n).d[(int) j];
    }

    @Override // defpackage.k02
    public void d(int i, byte[] bArr, int i2) {
        ((k02) this.n).d(i, bArr, i2);
    }

    @Override // defpackage.k31
    public long e(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.k02
    public boolean g(byte[] bArr, int i, int i2, boolean z) {
        return ((k02) this.n).g(bArr, i, i2, z);
    }

    @Override // defpackage.k02
    public long getLength() {
        return ((k02) this.n).getLength() - this.m;
    }

    @Override // defpackage.k02
    public long getPosition() {
        return ((k02) this.n).getPosition() - this.m;
    }

    @Override // defpackage.k31
    public long h(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.k31
    public wo5 i(long j) {
        kk0 kk0Var = (kk0) this.n;
        int i = (int) j;
        return new wo5(null, kk0Var.c[i], kk0Var.b[i]);
    }

    @Override // defpackage.k02
    public long j() {
        return ((k02) this.n).j() - this.m;
    }

    @Override // defpackage.k02
    public void k(int i) {
        ((k02) this.n).k(i);
    }

    @Override // defpackage.k02
    public int l(int i, byte[] bArr, int i2) {
        return ((k02) this.n).l(i, bArr, i2);
    }

    @Override // defpackage.k02
    public int m(int i) {
        return ((k02) this.n).m(i);
    }

    @Override // defpackage.k31
    public long o(long j, long j2) {
        return nl7.f(((kk0) this.n).e, j + this.m, true);
    }

    @Override // defpackage.k02
    public void p() {
        ((k02) this.n).p();
    }

    @Override // defpackage.k02
    public void q(int i) {
        ((k02) this.n).q(i);
    }

    @Override // defpackage.k31
    public boolean r() {
        return true;
    }

    @Override // defpackage.q31
    public int read(byte[] bArr, int i, int i2) {
        return ((k02) this.n).read(bArr, i, i2);
    }

    @Override // defpackage.k02
    public void readFully(byte[] bArr, int i, int i2) {
        ((k02) this.n).readFully(bArr, i, i2);
    }

    @Override // defpackage.k31
    public long s() {
        return 0L;
    }

    @Override // defpackage.k02
    public boolean t(int i, boolean z) {
        return ((k02) this.n).t(i, true);
    }

    public String toString() {
        switch (this.i) {
            case 0:
                if (((pj0) this.n) == null) {
                    return Long.toBinaryString(this.m);
                }
                return ((pj0) this.n).toString() + "xx" + Long.toBinaryString(this.m);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.l02
    public void v() {
        ((l02) this.n).v();
    }

    @Override // defpackage.k31
    public long x(long j) {
        return ((kk0) this.n).a;
    }

    @Override // defpackage.k31
    public long y(long j, long j2) {
        return ((kk0) this.n).a;
    }

    @Override // defpackage.hx4
    public void z(Exception exc) {
        int i = exc instanceof qm ? ((qm) exc).i.i : 13;
        long j = this.m;
        Iterator it = ((su5) ((q84) this.n).o).c.d.iterator();
        while (it.hasNext()) {
            ((q48) it.next()).d(j, i, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pj0(pz4 pz4Var) {
        this((Object) pz4Var, 0L, (byte) 8);
        this.i = (byte) 8;
    }

    public /* synthetic */ pj0(Object obj, long j, byte b) {
        this.i = b;
        this.n = obj;
        this.m = j;
    }

    public pj0(g90 g90Var) {
        this.i = (byte) 3;
        this.n = g90Var;
        this.m = SabrMediaStream.MAX_CONTEXT_BYTES;
    }

    public pj0(k02 k02Var, long j) {
        this.i = (byte) 6;
        this.n = k02Var;
        l5.f(k02Var.getPosition() >= j);
        this.m = j;
    }

    public /* synthetic */ pj0(long j, Object obj, byte b) {
        this.i = b;
        this.m = j;
        this.n = obj;
    }
}
