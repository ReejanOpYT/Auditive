package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zz4 extends a05 {
    public final cz5 a;
    public final wg b;

    public zz4(cz5 cz5Var) {
        wg wgVarA;
        this.a = cz5Var;
        if (ob1.z(cz5Var)) {
            wgVarA = null;
        } else {
            wgVarA = zg.a();
            n45.b(wgVarA, cz5Var);
        }
        this.b = wgVarA;
    }

    @Override // defpackage.a05
    public final tr5 a() {
        cz5 cz5Var = this.a;
        return new tr5(cz5Var.a, cz5Var.b, cz5Var.c, cz5Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zz4) {
            return this.a.equals(((zz4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
