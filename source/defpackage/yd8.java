package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yd8 extends pd8 implements Runnable {
    public final Runnable s;

    public yd8(Runnable runnable) {
        runnable.getClass();
        this.s = runnable;
    }

    @Override // defpackage.pd8
    public final String e() {
        String string = this.s.toString();
        return oj5.p(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.s.run();
        } catch (Throwable th) {
            if (ud8.r.H(this, null, new nd8(th))) {
                pd8.g(this);
            }
            throw th;
        }
    }
}
