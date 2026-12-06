package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ld8 {
    public static final ld8 c;
    public static final ld8 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (ud8.q) {
            d = null;
            c = null;
        } else {
            d = new ld8(null, false);
            c = new ld8(null, true);
        }
    }

    public ld8(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
