package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yo2 extends nz0 implements hb1 {
    public final Handler n;
    public final String o;
    public final boolean p;
    public final yo2 q;

    public yo2(Handler handler, String str, boolean z) {
        this.n = handler;
        this.o = str;
        this.p = z;
        this.q = z ? this : new yo2(handler, str, true);
    }

    @Override // defpackage.hb1
    public final fh1 A(long j, final Runnable runnable, lz0 lz0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.n.postDelayed(runnable, j)) {
            return new fh1() { // from class: xo2
                @Override // defpackage.fh1
                public final void a() {
                    this.i.n.removeCallbacks(runnable);
                }
            };
        }
        i0(lz0Var, runnable);
        return rt4.i;
    }

    @Override // defpackage.hb1
    public final void P(long j, me0 me0Var) {
        re reVar = new re(me0Var, this, (byte) 8);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.n.postDelayed(reVar, j)) {
            me0Var.v(new g32(this, reVar, (byte) 7));
        } else {
            i0(me0Var.p, reVar);
        }
    }

    @Override // defpackage.nz0
    public final void e0(lz0 lz0Var, Runnable runnable) {
        if (this.n.post(runnable)) {
            return;
        }
        i0(lz0Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yo2)) {
            return false;
        }
        yo2 yo2Var = (yo2) obj;
        return yo2Var.n == this.n && yo2Var.p == this.p;
    }

    @Override // defpackage.nz0
    public final boolean g0(lz0 lz0Var) {
        return (this.p && ua3.m(Looper.myLooper(), this.n.getLooper())) ? false : true;
    }

    @Override // defpackage.nz0
    public final nz0 h0(int i) {
        zc1.g(1);
        return this;
    }

    public final int hashCode() {
        return (this.p ? 1231 : 1237) ^ System.identityHashCode(this.n);
    }

    public final void i0(lz0 lz0Var, Runnable runnable) {
        be1.E(lz0Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        n91 n91Var = wg1.a;
        e81.n.e0(lz0Var, runnable);
    }

    @Override // defpackage.nz0
    public final String toString() {
        yo2 yo2Var;
        String str;
        n91 n91Var = wg1.a;
        yo2 yo2Var2 = gz3.a;
        if (this == yo2Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                yo2Var = yo2Var2.q;
            } catch (UnsupportedOperationException unused) {
                yo2Var = null;
            }
            str = this == yo2Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.o;
        if (string == null) {
            string = this.n.toString();
        }
        return this.p ? oj5.l(string, ".immediate") : string;
    }

    public yo2(Handler handler) {
        this(handler, null, false);
    }
}
