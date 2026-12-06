package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cw2 {
    public final int a;
    public final vv2 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final aw2 i;
    public final zv2 j;
    public final bw2 k;
    public final bw2 l;
    public int m;
    public IOException n;

    public cw2(int i, vv2 vv2Var, boolean z, boolean z2, up2 up2Var) {
        vv2Var.getClass();
        this.a = i;
        this.b = vv2Var;
        this.f = vv2Var.B.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new aw2(this, vv2Var.A.a(), z2);
        this.j = new zv2(this, z);
        this.k = new bw2(this);
        this.l = new bw2(this);
        if (up2Var == null) {
            if (g()) {
                return;
            }
            ed0.l("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            ed0.l("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(up2Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = ml7.a;
        synchronized (this) {
            try {
                aw2 aw2Var = this.i;
                if (aw2Var.m || !aw2Var.p) {
                    z = false;
                } else {
                    zv2 zv2Var = this.j;
                    if (zv2Var.i || zv2Var.n) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.h(this.a);
        }
    }

    public final void b() throws IOException {
        zv2 zv2Var = this.j;
        if (zv2Var.n) {
            gc2.k("stream closed");
            return;
        }
        if (zv2Var.i) {
            gc2.k("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new iv6(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            vv2 vv2Var = this.b;
            vv2Var.getClass();
            vv2Var.H.w(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = ml7.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.m && this.j.i) {
                return false;
            }
            this.b.h(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.w(this.a, i);
        }
    }

    public final zv2 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            aw2 aw2Var = this.i;
            if (aw2Var.m || aw2Var.p) {
                zv2 zv2Var = this.j;
                if ((zv2Var.i || zv2Var.n) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(up2 up2Var, boolean z) {
        boolean zH;
        up2Var.getClass();
        byte[] bArr = ml7.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(up2Var);
                }
                if (z) {
                    this.i.m = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.h(this.a);
    }
}
