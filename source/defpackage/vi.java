package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vi extends nz0 {
    public static final lz6 x = new lz6(new i4(17));
    public static final ti y = new ti((byte) 0);
    public final Choreographer n;
    public final Handler o;
    public boolean t;
    public boolean u;
    public final xi w;
    public final Object p = new Object();
    public final hr q = new hr();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ui v = new ui(this);

    public vi(Choreographer choreographer, Handler handler) {
        this.n = choreographer;
        this.o = handler;
        this.w = new xi(choreographer, this);
    }

    @Override // defpackage.nz0
    public final void e0(lz0 lz0Var, Runnable runnable) {
        synchronized (this.p) {
            this.q.addLast(runnable);
            if (!this.t) {
                this.t = true;
                this.o.post(this.v);
                if (!this.u) {
                    this.u = true;
                    this.n.postFrameCallback(this.v);
                }
            }
        }
    }

    public final void i0() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.p) {
                hr hrVar = this.q;
                runnable = (Runnable) (hrVar.isEmpty() ? null : hrVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.p) {
                    hr hrVar2 = this.q;
                    runnable = (Runnable) (hrVar2.isEmpty() ? null : hrVar2.removeFirst());
                }
            }
            synchronized (this.p) {
                if (this.q.isEmpty()) {
                    z = false;
                    this.t = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
