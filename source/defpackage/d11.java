package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d11 implements hf7 {
    public final u13 a;
    public final int b;

    public d11(nv nvVar, u13 u13Var, int i) {
        this.a = u13Var;
        this.b = i;
        if (i > 0) {
            return;
        }
        ed0.j("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.hf7
    public final void a() {
        u13 u13Var = this.a;
        boolean z = u13Var instanceof jx6;
        new u01(u13Var.a(), u13Var.b().u, this.b, (z && ((jx6) u13Var).g) ? false : true);
        if (z || (u13Var instanceof xv1)) {
            return;
        }
        ed0.b();
    }
}
