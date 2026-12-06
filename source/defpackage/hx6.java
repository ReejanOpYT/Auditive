package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hx6 {
    public static final hx6 c;
    public boolean a;
    public long b;

    static {
        hx6 hx6Var = new hx6();
        hx6Var.b = -9223372036854775807L;
        hx6Var.a = false;
        c = hx6Var;
    }

    public long a() {
        if (this.a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.b - System.nanoTime());
    }
}
