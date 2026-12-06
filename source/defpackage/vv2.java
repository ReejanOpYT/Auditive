package defpackage;

import com.metrolist.innertubex.sabr.SabrUmpProcessor;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vv2 implements Closeable {
    public static final lc6 K;
    public final lc6 A;
    public lc6 B;
    public long C;
    public long D;
    public long E;
    public long F;
    public final Socket G;
    public final dw2 H;
    public final ss I;
    public final LinkedHashSet J;
    public final pv2 i;
    public final LinkedHashMap m = new LinkedHashMap();
    public final String n;
    public int o;
    public int p;
    public boolean q;
    public final s27 r;
    public final q27 s;
    public final q27 t;
    public final q27 u;
    public final qy2 v;
    public long w;
    public long x;
    public long y;
    public long z;

    static {
        lc6 lc6Var = new lc6();
        lc6Var.b(7, 65535);
        lc6Var.b(5, 16384);
        K = lc6Var;
    }

    public vv2(vn vnVar) {
        this.i = (pv2) vnVar.g;
        String str = (String) vnVar.d;
        if (str == null) {
            ua3.s0("connectionName");
            throw null;
        }
        this.n = str;
        this.p = 3;
        s27 s27Var = (s27) vnVar.b;
        this.r = s27Var;
        this.s = s27Var.d();
        this.t = s27Var.d();
        this.u = s27Var.d();
        this.v = qy2.M;
        lc6 lc6Var = new lc6();
        lc6Var.b(7, SabrUmpProcessor.DEFAULT_MAX_COLLECTED_SEGMENT_SIZE);
        this.A = lc6Var;
        lc6 lc6Var2 = K;
        this.B = lc6Var2;
        this.F = lc6Var2.a();
        Socket socket = (Socket) vnVar.c;
        if (socket == null) {
            ua3.s0("socket");
            throw null;
        }
        this.G = socket;
        tp5 tp5Var = (tp5) vnVar.f;
        if (tp5Var == null) {
            ua3.s0("sink");
            throw null;
        }
        this.H = new dw2(tp5Var);
        up5 up5Var = (up5) vnVar.e;
        if (up5Var == null) {
            ua3.s0("source");
            throw null;
        }
        this.I = new ss(this, new yv2(up5Var));
        this.J = new LinkedHashSet();
    }

    public final void c(int i, int i2, IOException iOException) {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = ml7.a;
        try {
            j(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.m.isEmpty()) {
                array = this.m.values().toArray(new cw2[0]);
                this.m.clear();
            }
        }
        cw2[] cw2VarArr = (cw2[]) array;
        if (cw2VarArr != null) {
            for (cw2 cw2Var : cw2VarArr) {
                try {
                    cw2Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.H.close();
        } catch (IOException unused3) {
        }
        try {
            this.G.close();
        } catch (IOException unused4) {
        }
        this.s.f();
        this.t.f();
        this.u.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(1, 9, null);
    }

    public final synchronized cw2 e(int i) {
        return (cw2) this.m.get(Integer.valueOf(i));
    }

    public final void flush() {
        this.H.flush();
    }

    public final synchronized cw2 h(int i) {
        cw2 cw2Var;
        cw2Var = (cw2) this.m.remove(Integer.valueOf(i));
        notifyAll();
        return cw2Var;
    }

    public final void j(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.H) {
            synchronized (this) {
                if (this.q) {
                    return;
                }
                this.q = true;
                this.H.j(this.o, ml7.a, i);
            }
        }
    }

    public final synchronized void n(long j) {
        long j2 = this.C + j;
        this.C = j2;
        long j3 = j2 - this.D;
        if (j3 >= this.A.a() / 2) {
            x(0, j3);
            this.D += j3;
        }
    }

    public final void r(int i, boolean z, t80 t80Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.H.e(z, i, t80Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.E;
                            j3 = this.F;
                            if (j2 >= j3) {
                                if (!this.m.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.H.n);
                j4 = iMin;
                this.E += j4;
            }
            j -= j4;
            this.H.e(z && j == 0, i, t80Var, iMin);
        }
    }

    public final void w(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.s.c(new rv2(this.n + '[' + i + "] writeSynReset", this, i, i2, (byte) 2), 0L);
    }

    public final void x(int i, long j) {
        this.s.c(new uv2(this.n + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
