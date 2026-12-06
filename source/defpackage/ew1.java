package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ew1 extends fw1 {
    public final Runnable n;

    public ew1(Runnable runnable, long j) {
        super(j);
        this.n = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.run();
    }

    @Override // defpackage.fw1
    public final String toString() {
        return super.toString() + this.n;
    }
}
