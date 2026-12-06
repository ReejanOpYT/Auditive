package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xl5 implements p54, l02, tq3, wq3, v06 {
    public static final Map Y;
    public static final pc2 Z;
    public final Handler A;
    public final boolean B;
    public o54 C;
    public e13 D;
    public w06[] E;
    public wl5[] F;
    public boolean G;
    public boolean H;
    public boolean I;
    public je7 J;
    public b76 K;
    public long L;
    public boolean M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public long S;
    public long T;
    public boolean U;
    public int V;
    public boolean W;
    public boolean X;
    public final Uri i;
    public final u31 m;
    public final bq1 n;
    public final j98 o;
    public final ie2 p;
    public final xp1 q;
    public final am5 r;
    public final zk0 s;
    public final String t;
    public final long u = 1048576;
    public final dm0 v = new dm0("ProgressiveMediaPeriod");
    public final q84 w;
    public final lu0 x;
    public final sl5 y;
    public final sl5 z;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        Y = Collections.unmodifiableMap(map);
        oc2 oc2Var = new oc2();
        oc2Var.a = "icy";
        oc2Var.k = "application/x-icy";
        Z = new pc2(oc2Var);
    }

    public xl5(Uri uri, u31 u31Var, q84 q84Var, bq1 bq1Var, xp1 xp1Var, j98 j98Var, ie2 ie2Var, am5 am5Var, zk0 zk0Var, String str, long j) {
        this.i = uri;
        this.m = u31Var;
        this.n = bq1Var;
        this.q = xp1Var;
        this.o = j98Var;
        this.p = ie2Var;
        this.r = am5Var;
        this.s = zk0Var;
        this.t = str;
        this.w = q84Var;
        this.L = j;
        this.B = j != -9223372036854775807L;
        this.x = new lu0();
        this.y = new sl5(this, (byte) 1);
        this.z = new sl5(this, (byte) 2);
        this.A = nl7.n(null);
        this.F = new wl5[0];
        this.E = new w06[0];
        this.T = -9223372036854775807L;
        this.N = 1;
    }

    public final boolean A() {
        return this.P || l();
    }

    @Override // defpackage.p54
    public final void B(long j, boolean z) {
        if (this.B) {
            return;
        }
        c();
        if (l()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.J.n;
        int length = this.E.length;
        for (int i = 0; i < length; i++) {
            this.E[i].f(j, z, zArr[i]);
        }
    }

    @Override // defpackage.ja6
    public final void E(long j) {
    }

    @Override // defpackage.l02
    public final ae7 F(int i, int i2) {
        return r(new wl5(i, false));
    }

    @Override // defpackage.l02
    public final void H(b76 b76Var) {
        this.A.post(new re(this, b76Var, (byte) 13));
    }

    @Override // defpackage.wq3
    public final void a() {
        for (w06 w06Var : this.E) {
            w06Var.w(true);
            up1 up1Var = w06Var.h;
            if (up1Var != null) {
                up1Var.d(w06Var.e);
                w06Var.h = null;
                w06Var.g = null;
            }
        }
        q84 q84Var = this.w;
        j02 j02Var = (j02) q84Var.n;
        if (j02Var != null) {
            j02Var.a();
            q84Var.n = null;
        }
        q84Var.o = null;
    }

    @Override // defpackage.v06
    public final void b() {
        this.A.post(this.y);
    }

    public final void c() {
        l5.j(this.H);
        this.J.getClass();
        this.K.getClass();
    }

    @Override // defpackage.tq3
    public final void d(vq3 vq3Var, long j, long j2, boolean z) {
        ul5 ul5Var = (ul5) vq3Var;
        Uri uri = ul5Var.m.n;
        this.p.v(new sq3(j2), 1, -1, null, 0, null, ul5Var.t, this.L);
        if (z) {
            return;
        }
        for (w06 w06Var : this.E) {
            w06Var.w(false);
        }
        if (this.Q > 0) {
            o54 o54Var = this.C;
            o54Var.getClass();
            o54Var.b(this);
        }
    }

    public final int e() {
        int i = 0;
        for (w06 w06Var : this.E) {
            i += w06Var.q + w06Var.p;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long f(boolean z) {
        w06 w06Var;
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.E.length; i++) {
            if (z) {
                w06Var = this.E[i];
                synchronized (w06Var) {
                    jMax = Math.max(jMax, w06Var.v);
                }
            } else {
                je7 je7Var = this.J;
                je7Var.getClass();
                if (((boolean[]) je7Var.n)[i]) {
                    w06Var = this.E[i];
                    synchronized (w06Var) {
                    }
                    jMax = Math.max(jMax, w06Var.v);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    @Override // defpackage.p54
    public final long g(xy1[] xy1VarArr, boolean[] zArr, x06[] x06VarArr, boolean[] zArr2, long j) {
        xy1 xy1Var;
        c();
        je7 je7Var = this.J;
        qd7 qd7Var = (qd7) je7Var.i;
        boolean[] zArr3 = (boolean[]) je7Var.n;
        int i = this.Q;
        int i2 = 0;
        for (int i3 = 0; i3 < xy1VarArr.length; i3++) {
            x06 x06Var = x06VarArr[i3];
            if (x06Var != null && (xy1VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((vl5) x06Var).i;
                l5.j(zArr3[i4]);
                this.Q--;
                zArr3[i4] = false;
                x06VarArr[i3] = null;
            }
        }
        boolean z = !this.B && (!this.O ? j == 0 : i != 0);
        for (int i5 = 0; i5 < xy1VarArr.length; i5++) {
            if (x06VarArr[i5] == null && (xy1Var = xy1VarArr[i5]) != null) {
                l5.j(xy1Var.length() == 1);
                l5.j(xy1Var.j(0) == 0);
                int iB = qd7Var.b(xy1Var.c());
                l5.j(!zArr3[iB]);
                this.Q++;
                zArr3[iB] = true;
                x06VarArr[i5] = new vl5(this, iB);
                zArr2[i5] = true;
                if (!z) {
                    w06 w06Var = this.E[iB];
                    z = (w06Var.m() == 0 || w06Var.y(j, true)) ? false : true;
                }
            }
        }
        if (this.Q == 0) {
            this.U = false;
            this.P = false;
            dm0 dm0Var = this.v;
            boolean zF0 = dm0Var.f0();
            w06[] w06VarArr = this.E;
            if (zF0) {
                int length = w06VarArr.length;
                while (i2 < length) {
                    w06VarArr[i2].g();
                    i2++;
                }
                dm0Var.E();
            } else {
                for (w06 w06Var2 : w06VarArr) {
                    w06Var2.w(false);
                }
            }
        } else if (z) {
            j = n(j);
            while (i2 < x06VarArr.length) {
                if (x06VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.O = true;
        return j;
    }

    @Override // defpackage.ja6
    public final long h() {
        return z();
    }

    @Override // defpackage.p54
    public final long i(long j, c76 c76Var) {
        c();
        if (!this.K.e()) {
            return 0L;
        }
        a76 a76VarH = this.K.h(j);
        return c76Var.a(j, a76VarH.a.a, a76VarH.b.a);
    }

    @Override // defpackage.tq3
    public final void j(vq3 vq3Var, long j, long j2) {
        b76 b76Var;
        ul5 ul5Var = (ul5) vq3Var;
        if (this.L == -9223372036854775807L && (b76Var = this.K) != null) {
            boolean zE = b76Var.e();
            long jF = f(true);
            long j3 = jF == Long.MIN_VALUE ? 0L : jF + 10000;
            this.L = j3;
            this.r.v(j3, zE, this.M);
        }
        Uri uri = ul5Var.m.n;
        this.p.A(new sq3(j2), 1, -1, null, 0, null, ul5Var.t, this.L);
        this.W = true;
        o54 o54Var = this.C;
        o54Var.getClass();
        o54Var.b(this);
    }

    @Override // defpackage.p54
    public final void k() throws IOException {
        int iQ = this.o.q(this.N);
        dm0 dm0Var = this.v;
        IOException iOException = (IOException) dm0Var.o;
        if (iOException != null) {
            throw iOException;
        }
        uq3 uq3Var = (uq3) dm0Var.n;
        if (uq3Var != null) {
            if (iQ == Integer.MIN_VALUE) {
                iQ = uq3Var.i;
            }
            IOException iOException2 = uq3Var.p;
            if (iOException2 != null && uq3Var.q > iQ) {
                throw iOException2;
            }
        }
        if (this.W && !this.H) {
            throw c45.a(null, "Loading finished before preparation is complete.");
        }
    }

    public final boolean l() {
        return this.T != -9223372036854775807L;
    }

    public final void m() {
        if (this.X || this.H || !this.G || this.K == null) {
            return;
        }
        for (w06 w06Var : this.E) {
            if (w06Var.p() == null) {
                return;
            }
        }
        this.x.a();
        int length = this.E.length;
        pd7[] pd7VarArr = new pd7[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            pc2 pc2VarP = this.E[i].p();
            pc2VarP.getClass();
            String str = pc2VarP.w;
            boolean zH = zb4.h(str);
            boolean z = zH || zb4.k(str);
            zArr[i] = z;
            this.I = z | this.I;
            e13 e13Var = this.D;
            if (e13Var != null) {
                int i2 = e13Var.i;
                if (zH || this.F[i].b) {
                    ob4 ob4Var = pc2VarP.u;
                    ob4 ob4Var2 = ob4Var == null ? new ob4(e13Var) : ob4Var.a(e13Var);
                    oc2 oc2VarA = pc2VarP.a();
                    oc2VarA.i = ob4Var2;
                    pc2VarP = new pc2(oc2VarA);
                }
                if (zH && pc2VarP.q == -1 && pc2VarP.r == -1 && i2 != -1) {
                    oc2 oc2VarA2 = pc2VarP.a();
                    oc2VarA2.f = i2;
                    pc2VarP = new pc2(oc2VarA2);
                }
            }
            int iF = this.n.f(pc2VarP);
            oc2 oc2VarA3 = pc2VarP.a();
            oc2VarA3.G = iF;
            pd7VarArr[i] = new pd7(Integer.toString(i), new pc2(oc2VarA3));
        }
        qd7 qd7Var = new qd7(pd7VarArr);
        je7 je7Var = new je7();
        je7Var.i = qd7Var;
        je7Var.m = zArr;
        int i3 = qd7Var.i;
        je7Var.n = new boolean[i3];
        je7Var.o = new boolean[i3];
        this.J = je7Var;
        this.H = true;
        o54 o54Var = this.C;
        o54Var.getClass();
        o54Var.a(this);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[LOOP:1: B:28:0x005f->B:29:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[LOOP:2: B:33:0x0074->B:34:0x0076, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x005c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x006d, please report this as an issue */
    @Override // defpackage.p54
    public final long n(long j) {
        dm0 dm0Var;
        int i;
        c();
        boolean[] zArr = (boolean[]) this.J.m;
        if (!this.K.e()) {
            j = 0;
        }
        this.P = false;
        this.S = j;
        if (l()) {
            this.T = j;
            return j;
        }
        if (this.N == 7) {
            this.U = false;
            this.T = j;
            this.W = false;
            dm0Var = this.v;
            if (dm0Var.f0()) {
                dm0Var.o = null;
                for (w06 w06Var : this.E) {
                    w06Var.w(false);
                }
                break;
                break;
            }
            for (w06 w06Var2 : this.E) {
                w06Var2.g();
            }
            dm0Var.E();
            return j;
        }
        int length = this.E.length;
        for (int i2 = 0; i2 < length; i2++) {
            w06 w06Var3 = this.E[i2];
            if (!(this.B ? w06Var3.x(w06Var3.q) : w06Var3.y(j, false)) && (zArr[i2] || !this.I)) {
                this.U = false;
                this.T = j;
                this.W = false;
                dm0Var = this.v;
                if (dm0Var.f0()) {
                    dm0Var.o = null;
                    while (i < r0) {
                        w06Var.w(false);
                    }
                    break;
                }
                while (i < r2) {
                    w06Var2.g();
                }
                dm0Var.E();
                return j;
            }
        }
        return j;
    }

    @Override // defpackage.ja6
    public final boolean o() {
        boolean z;
        if (!this.v.f0()) {
            return false;
        }
        lu0 lu0Var = this.x;
        synchronized (lu0Var) {
            z = lu0Var.a;
        }
        return z;
    }

    public final void p(int i) {
        c();
        je7 je7Var = this.J;
        boolean[] zArr = (boolean[]) je7Var.o;
        if (zArr[i]) {
            return;
        }
        pc2 pc2Var = ((qd7) je7Var.i).a(i).o[0];
        this.p.j(zb4.g(pc2Var.w), pc2Var, 0, null, this.S);
        zArr[i] = true;
    }

    public final void q(int i) {
        c();
        boolean[] zArr = (boolean[]) this.J.m;
        if (this.U && zArr[i] && !this.E[i].q(false)) {
            this.T = 0L;
            this.U = false;
            this.P = true;
            this.S = 0L;
            this.V = 0;
            for (w06 w06Var : this.E) {
                w06Var.w(false);
            }
            o54 o54Var = this.C;
            o54Var.getClass();
            o54Var.b(this);
        }
    }

    public final w06 r(wl5 wl5Var) {
        int length = this.E.length;
        for (int i = 0; i < length; i++) {
            if (wl5Var.equals(this.F[i])) {
                return this.E[i];
            }
        }
        bq1 bq1Var = this.n;
        bq1Var.getClass();
        w06 w06Var = new w06(this.s, bq1Var, this.q);
        w06Var.f = this;
        int i2 = length + 1;
        wl5[] wl5VarArr = (wl5[]) Arrays.copyOf(this.F, i2);
        wl5VarArr[length] = wl5Var;
        int i3 = nl7.a;
        this.F = wl5VarArr;
        w06[] w06VarArr = (w06[]) Arrays.copyOf(this.E, i2);
        w06VarArr[length] = w06Var;
        this.E = w06VarArr;
        return w06Var;
    }

    @Override // defpackage.p54
    public final long s() {
        if (!this.P) {
            return -9223372036854775807L;
        }
        if (!this.W && e() <= this.V) {
            return -9223372036854775807L;
        }
        this.P = false;
        return this.S;
    }

    public final void t() {
        ul5 ul5Var = new ul5(this, this.i, this.m, this.w, this, this.x);
        if (this.H) {
            l5.j(l());
            long j = this.L;
            if (j != -9223372036854775807L && this.T > j) {
                this.W = true;
                this.T = -9223372036854775807L;
                return;
            }
            b76 b76Var = this.K;
            b76Var.getClass();
            long j2 = b76Var.h(this.T).a.b;
            long j3 = this.T;
            ul5Var.q.a = j2;
            ul5Var.t = j3;
            ul5Var.s = true;
            ul5Var.w = false;
            for (w06 w06Var : this.E) {
                w06Var.t = this.T;
            }
            this.T = -9223372036854775807L;
        }
        this.V = e();
        this.v.u0(ul5Var, this, this.o.q(this.N));
        this.p.L(new sq3(ul5Var.u), 1, -1, null, 0, null, ul5Var.t, this.L);
    }

    @Override // defpackage.tq3
    public final s73 u(vq3 vq3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        s73 s73Var;
        b76 b76Var;
        ul5 ul5Var = (ul5) vq3Var;
        Uri uri = ul5Var.m.n;
        sq3 sq3Var = new sq3(j2);
        int i2 = nl7.a;
        if ((iOException instanceof c45) || (iOException instanceof FileNotFoundException) || (iOException instanceof fx2) || (iOException instanceof xq3)) {
            jMin = -9223372036854775807L;
            break;
        }
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof v31) && ((v31) cause).i == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            s73Var = dm0.t;
        } else {
            int iE = e();
            int i3 = iE > this.V ? 1 : 0;
            if (this.R || !((b76Var = this.K) == null || b76Var.i() == -9223372036854775807L)) {
                this.V = iE;
            } else if (!this.H || A()) {
                this.P = this.H;
                this.S = 0L;
                this.V = 0;
                for (w06 w06Var : this.E) {
                    w06Var.w(false);
                }
                ul5Var.q.a = 0L;
                ul5Var.t = 0L;
                ul5Var.s = true;
                ul5Var.w = false;
            } else {
                this.U = true;
                s73Var = dm0.s;
            }
            s73Var = new s73(i3, jMin);
        }
        s73 s73Var2 = s73Var;
        this.p.F(sq3Var, 1, -1, null, 0, null, ul5Var.t, this.L, iOException, !s73Var2.a());
        return s73Var2;
    }

    @Override // defpackage.l02
    public final void v() {
        this.G = true;
        this.A.post(this.y);
    }

    @Override // defpackage.p54
    public final void w(o54 o54Var, long j) {
        this.C = o54Var;
        this.x.b();
        t();
    }

    @Override // defpackage.p54
    public final qd7 x() {
        c();
        return (qd7) this.J.i;
    }

    @Override // defpackage.ja6
    public final boolean y(br3 br3Var) {
        if (this.W) {
            return false;
        }
        dm0 dm0Var = this.v;
        if (dm0Var.c0() || this.U) {
            return false;
        }
        if (this.H && this.Q == 0) {
            return false;
        }
        boolean zB = this.x.b();
        if (dm0Var.f0()) {
            return zB;
        }
        t();
        return true;
    }

    @Override // defpackage.ja6
    public final long z() {
        long jF;
        boolean z;
        long j;
        c();
        if (this.W || this.Q == 0) {
            return Long.MIN_VALUE;
        }
        if (l()) {
            return this.T;
        }
        if (this.I) {
            int length = this.E.length;
            jF = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                je7 je7Var = this.J;
                if (((boolean[]) je7Var.m)[i] && ((boolean[]) je7Var.n)[i]) {
                    w06 w06Var = this.E[i];
                    synchronized (w06Var) {
                        z = w06Var.w;
                    }
                    if (z) {
                        continue;
                    } else {
                        w06 w06Var2 = this.E[i];
                        synchronized (w06Var2) {
                            j = w06Var2.v;
                        }
                        jF = Math.min(jF, j);
                    }
                }
            }
        } else {
            jF = Long.MAX_VALUE;
        }
        if (jF == Long.MAX_VALUE) {
            jF = f(false);
        }
        return jF == Long.MIN_VALUE ? this.S : jF;
    }
}
