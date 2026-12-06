package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rj6 extends vj6 {
    public final tj6 a;
    public final float b;
    public final float c;

    public rj6(tj6 tj6Var, float f, float f2) {
        this.a = tj6Var;
        this.b = f;
        this.c = f2;
    }

    public final float a() {
        tj6 tj6Var = this.a;
        return (float) Math.toDegrees(Math.atan((tj6Var.c - this.c) / (tj6Var.b - this.b)));
    }
}
