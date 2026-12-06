package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ob3 extends jc3 {
    public static final /* synthetic */ long q = ur.a.objectFieldOffset(ob3.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final sf2 p;

    public ob3(sf2 sf2Var) {
        this.p = sf2Var;
    }

    @Override // defpackage.jc3
    public final boolean m() {
        return true;
    }

    @Override // defpackage.jc3
    public final void n(Throwable th) {
        if (ur.a.compareAndSwapInt(this, q, 0, 1)) {
            this.p.invoke(th);
        }
    }
}
