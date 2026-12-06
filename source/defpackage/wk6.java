package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wk6 {
    public final r35 a;
    public final r35 b;
    public final xe7 c;
    public final long d;
    public long e;
    public float f;
    public float g;
    public long h;
    public long i;
    public kn7 j;

    public wk6() {
        Boolean bool = Boolean.FALSE;
        this.a = jm6.k(bool);
        this.b = jm6.k(bool);
        this.c = new xe7();
        this.d = qf4.a();
        this.e = vn0.f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = ve7.b;
        this.i = 0L;
    }

    public final boolean a() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void c(boolean z) {
        r35 r35Var = this.a;
        boolean zBooleanValue = ((Boolean) r35Var.getValue()).booleanValue();
        r35 r35Var2 = this.b;
        if (zBooleanValue && !z) {
            r35Var2.setValue(Boolean.TRUE);
        } else if (z) {
            r35Var2.setValue(Boolean.FALSE);
        }
        r35Var.setValue(Boolean.valueOf(z));
    }
}
