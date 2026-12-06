package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class om2 {
    public final /* synthetic */ tm2 a;

    public /* synthetic */ om2(tm2 tm2Var) {
        this.a = tm2Var;
    }

    public void a(s74 s74Var, w64 w64Var, Collection collection) {
        tm2 tm2Var = this.a;
        if (s74Var != tm2Var.y || w64Var == null) {
            if (s74Var == tm2Var.e) {
                if (w64Var != null) {
                    tm2Var.p(tm2Var.d, w64Var);
                }
                z74 z74VarA = tm2Var.d.a();
                if (z74VarA != null) {
                    z74VarA.p(collection);
                    return;
                }
                return;
            }
            return;
        }
        b84 b84Var = tm2Var.x.a;
        String strD = w64Var.d();
        z74 z74Var = new z74(b84Var, strD, tm2Var.b(b84Var, strD));
        z74Var.i(w64Var);
        if (tm2Var.d == z74Var) {
            return;
        }
        s74 s74Var2 = tm2Var.y;
        c84 c84Var = tm2Var.x;
        a84 a84Var = tm2Var.f;
        if (a84Var != null) {
            a84Var.a();
            tm2Var.f = null;
        }
        a84 a84Var2 = new a84(tm2Var, z74Var, s74Var2, 3, true, c84Var, collection);
        tm2Var.f = a84Var2;
        a84Var2.b();
        tm2Var.x = null;
        tm2Var.y = null;
    }
}
