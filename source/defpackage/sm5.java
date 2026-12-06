package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sm5 {
    public final pm5 a;
    public final boolean b;
    public final iq6 c;
    public final sf2 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public sm5(pm5 pm5Var, Object obj, boolean z, iq6 iq6Var, sf2 sf2Var, boolean z2) {
        this.a = pm5Var;
        this.b = z;
        this.c = iq6Var;
        this.d = sf2Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        gt0.b("Unexpected form of a provided value");
        lo0.n();
        return null;
    }
}
