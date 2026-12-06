package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yu7 implements Runnable {
    public final zu7 i;
    public final String m;

    public yu7(zu7 zu7Var, String str) {
        this.i = zu7Var;
        this.m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.i.d) {
            try {
                if (((yu7) this.i.b.remove(this.m)) != null) {
                    kb1 kb1Var = (kb1) this.i.c.remove(this.m);
                    if (kb1Var != null) {
                        String str = this.m;
                        pt3.e().b(kb1.u, "Exceeded time limits on execution for " + str, new Throwable[0]);
                        kb1Var.d();
                    }
                } else {
                    pt3.e().b("WrkTimerRunnable", "Timer with " + this.m + " is already marked as complete.", new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
