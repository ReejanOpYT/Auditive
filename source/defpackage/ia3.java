package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ia3 {
    public final int a;
    public final int b;
    public final qj3 c;

    public ia3(int i, int i2, qj3 qj3Var) {
        this.a = i;
        this.b = i2;
        this.c = qj3Var;
        if (i < 0) {
            f43.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        f43.a("size should be > 0");
    }
}
