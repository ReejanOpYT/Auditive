package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class su6 implements k80 {
    public final qf2 b;
    public final th3 c;
    public final boolean d;
    public final k80 e;

    public su6(qf2 qf2Var, th3 th3Var, boolean z, k80 k80Var) {
        this.b = qf2Var;
        this.c = th3Var;
        this.d = z;
        this.e = k80Var;
    }

    @Override // defpackage.k80
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.b()).intValue();
        boolean z = this.c == th3.m;
        if (this.d || !z) {
            f -= fIntValue;
        }
        return this.e.a(f, f2, f3 - fIntValue);
    }
}
