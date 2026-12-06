package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x04 extends vc2 {
    public static final Object p = new Object();
    public final Object n;
    public final Object o;

    public x04(u97 u97Var, Object obj, Object obj2) {
        super(u97Var);
        this.n = obj;
        this.o = obj2;
    }

    @Override // defpackage.vc2, defpackage.u97
    public final int b(Object obj) {
        Object obj2;
        if (p == obj && (obj2 = this.o) != null) {
            obj = obj2;
        }
        return this.m.b(obj);
    }

    @Override // defpackage.vc2, defpackage.u97
    public final s97 f(int i, s97 s97Var, boolean z) {
        this.m.f(i, s97Var, z);
        if (nl7.a(s97Var.m, this.o) && z) {
            s97Var.m = p;
        }
        return s97Var;
    }

    @Override // defpackage.vc2, defpackage.u97
    public final Object l(int i) {
        Object objL = this.m.l(i);
        return nl7.a(objL, this.o) ? p : objL;
    }

    @Override // defpackage.vc2, defpackage.u97
    public final t97 m(int i, t97 t97Var, long j) {
        this.m.m(i, t97Var, j);
        if (nl7.a(t97Var.i, this.n)) {
            t97Var.i = t97.C;
        }
        return t97Var;
    }
}
