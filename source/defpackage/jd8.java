package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jd8 extends n38 {
    public final AtomicReference f;
    public final lt5 g;

    public jd8(de8 de8Var) {
        super((byte) 1);
        this.f = new AtomicReference(de8Var);
        this.g = new lt5(de8Var.d, (byte) 3);
    }

    @Override // defpackage.n38
    public final void A(String str, byte[] bArr) {
        if (((de8) this.f.get()) == null) {
            return;
        }
        rt3 rt3Var = de8.S;
        de8.S.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // defpackage.n38
    public final void B(int i, long j) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8Var.w(j);
    }

    @Override // defpackage.n38
    public final void C(long j) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8Var.w(j);
    }

    @Override // defpackage.n38
    public final void n(int i) {
        de8 de8Var = null;
        de8 de8Var2 = (de8) this.f.getAndSet(null);
        if (de8Var2 != null) {
            de8Var2.M = -1;
            de8Var2.N = -1;
            de8Var2.A = null;
            de8Var2.G = null;
            de8Var2.K = 0.0d;
            de8Var2.u();
            de8Var2.H = false;
            de8Var2.L = null;
            de8Var = de8Var2;
        }
        if (de8Var == null) {
            return;
        }
        de8.S.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
        if (i != 0) {
            int i2 = de8Var.x.get();
            c58 c58Var = de8Var.f;
            c58Var.sendMessage(c58Var.obtainMessage(6, i2, 2));
        }
    }

    @Override // defpackage.n38
    public final void r(sq sqVar, String str, String str2, boolean z) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8Var.A = sqVar;
        de8Var.O = sqVar.i;
        de8Var.P = str2;
        de8Var.G = str;
        synchronized (de8.T) {
        }
    }

    @Override // defpackage.n38
    public final void s(int i) {
        if (((de8) this.f.get()) == null) {
            return;
        }
        synchronized (de8.T) {
        }
    }

    @Override // defpackage.n38
    public final void t(int i) {
        if (((de8) this.f.get()) == null) {
            return;
        }
        synchronized (de8.U) {
        }
    }

    @Override // defpackage.n38
    public final void u(int i) {
        if (((de8) this.f.get()) == null) {
            return;
        }
        synchronized (de8.U) {
        }
    }

    @Override // defpackage.n38
    public final void v(int i) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8Var.O = null;
        de8Var.P = null;
        synchronized (de8.U) {
        }
        if (de8Var.C != null) {
            this.g.post(new be0(this, de8Var, i));
        }
    }

    @Override // defpackage.n38
    public final void w() {
        de8.S.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // defpackage.n38
    public final void x(j38 j38Var) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8.S.b("onDeviceStatusChanged", new Object[0]);
        this.g.post(new v4(this, de8Var, (r2) j38Var, (byte) 20));
    }

    @Override // defpackage.n38
    public final void y(o28 o28Var) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8.S.b("onApplicationStatusChanged", new Object[0]);
        this.g.post(new v4(this, de8Var, (r2) o28Var, (byte) 21));
    }

    @Override // defpackage.n38
    public final void z(String str, String str2) {
        de8 de8Var = (de8) this.f.get();
        if (de8Var == null) {
            return;
        }
        de8.S.b("Receive (type=text, ns=%s) %s", str, str2);
        this.g.post(new aw0(this, de8Var, str, str2));
    }
}
