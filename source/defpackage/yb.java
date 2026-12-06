package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yb {
    public Object a;
    public Object b;
    public float c = Float.NaN;
    public final /* synthetic */ cc d;

    public yb(cc ccVar) {
        this.d = ccVar;
    }

    public final void a(float f, float f2) {
        cc ccVar = this.d;
        r35 r35Var = ccVar.g;
        n35 n35Var = ccVar.j;
        float fK = n35Var.k();
        n35Var.l(f);
        ccVar.k.l(f2);
        if (Float.isNaN(fK)) {
            return;
        }
        boolean z = f >= fK;
        if (n35Var.k() == ccVar.b().c(r35Var.getValue())) {
            Object objB = ccVar.b().b(n35Var.k() + (z ? 1.0f : -1.0f), z);
            if (objB == null) {
                objB = r35Var.getValue();
            }
            if (z) {
                this.a = r35Var.getValue();
                this.b = objB;
            } else {
                this.a = objB;
                this.b = r35Var.getValue();
            }
        } else {
            Object objB2 = ccVar.b().b(n35Var.k(), false);
            if (objB2 == null) {
                objB2 = r35Var.getValue();
            }
            Object objB3 = ccVar.b().b(n35Var.k(), true);
            if (objB3 == null) {
                objB3 = r35Var.getValue();
            }
            this.a = objB2;
            this.b = objB3;
        }
        z61 z61VarB = ccVar.b();
        Object obj = this.a;
        obj.getClass();
        float fC = z61VarB.c(obj);
        z61 z61VarB2 = ccVar.b();
        Object obj2 = this.b;
        obj2.getClass();
        this.c = Math.abs(fC - z61VarB2.c(obj2));
        if (Math.abs(n35Var.k() - ccVar.b().c(r35Var.getValue())) >= this.c / 2.0f) {
            Object value = z ? this.b : this.a;
            if (value == null) {
                value = r35Var.getValue();
            }
            if (((Boolean) ccVar.a.invoke(value)).booleanValue()) {
                r35Var.setValue(value);
            }
        }
    }
}
