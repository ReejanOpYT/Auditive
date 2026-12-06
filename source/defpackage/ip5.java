package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ip5 implements xa0 {
    public final b73 b;
    public sm0 c;
    public final s80 d = new s80();
    public final hc3 e;
    public final lz0 f;

    public ip5(b73 b73Var, lz0 lz0Var) {
        this.b = b73Var;
        hc3 hc3Var = new hc3((fc3) lz0Var.T(yr1.v));
        this.e = hc3Var;
        this.f = lz0Var.R(hc3Var).R(new qz0("RawSourceChannel"));
        hc3Var.n(new ch5(this, (byte) 5), true, true);
    }

    @Override // defpackage.xa0
    public final void a(Throwable th) throws IOException {
        if (this.c != null) {
            return;
        }
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Channel was cancelled";
                }
                cancellationExceptionA = ac1.a(message, th);
            }
        }
        this.e.e(cancellationExceptionA);
        if (this.c != null) {
            return;
        }
        this.c = new sm0(cancellationExceptionA);
        this.b.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xa0
    public final Throwable b() {
        Throwable th;
        sm0 sm0Var = this.c;
        if (sm0Var == null || (th = sm0Var.a) == 0) {
            return null;
        }
        if (th instanceof oy0) {
            return ((oy0) th).a();
        }
        return th instanceof CancellationException ? ac1.a(((CancellationException) th).getMessage(), th) : new vm0(th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xa0
    public final Object c(int i, dy0 dy0Var) throws Throwable {
        hp5 hp5Var;
        if (dy0Var instanceof hp5) {
            hp5Var = (hp5) dy0Var;
            int i2 = hp5Var.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hp5Var.o = i2 - Integer.MIN_VALUE;
            } else {
                hp5Var = new hp5(this, dy0Var);
            }
        } else {
            hp5Var = new hp5(this, dy0Var);
        }
        Object obj = hp5Var.m;
        int i3 = hp5Var.o;
        cy0 cy0Var = null;
        s80 s80Var = this.d;
        if (i3 == 0) {
            mt.R(obj);
            if (this.c != null) {
                Throwable thB = b();
                if (thB == null) {
                    return Boolean.valueOf(s80Var.n >= ((long) i));
                }
                throw thB;
            }
            ol3 ol3Var = new ol3(this, i, cy0Var, (byte) 2);
            hp5Var.i = i;
            hp5Var.o = 1;
            Object objX0 = ua3.x0(this.f, ol3Var, hp5Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = hp5Var.i;
            mt.R(obj);
        }
        return Boolean.valueOf(s80Var.n >= ((long) i));
    }

    @Override // defpackage.xa0
    public final s80 g() {
        return this.d;
    }

    @Override // defpackage.xa0
    public final boolean h() {
        return this.c != null && this.d.u();
    }
}
