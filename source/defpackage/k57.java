package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k57 implements z46 {
    public final /* synthetic */ z46 a;
    public final uc1 b;
    public final uc1 c;

    public k57(z46 z46Var, final l57 l57Var) {
        this.a = z46Var;
        final byte b = 0;
        this.b = jq6.b(new qf2() { // from class: j57
            @Override // defpackage.qf2
            public final Object b() {
                byte b2 = b;
                l57 l57Var2 = l57Var;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(l57Var2.a.k() < l57Var2.b.k());
                    default:
                        return Boolean.valueOf(l57Var2.a.k() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = jq6.b(new qf2() { // from class: j57
            @Override // defpackage.qf2
            public final Object b() {
                byte b3 = b2;
                l57 l57Var2 = l57Var;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(l57Var2.a.k() < l57Var2.b.k());
                    default:
                        return Boolean.valueOf(l57Var2.a.k() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.z46
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.z46
    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.z46
    public final Object c(tm4 tm4Var, gg2 gg2Var, dy0 dy0Var) {
        return this.a.c(tm4Var, gg2Var, dy0Var);
    }

    @Override // defpackage.z46
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.z46
    public final float e(float f) {
        return this.a.e(f);
    }
}
