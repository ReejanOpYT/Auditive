package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@dr4("navigation")
public class dq4 extends er4 {
    public final fr4 c;

    public dq4(fr4 fr4Var) {
        fr4Var.getClass();
        this.c = fr4Var;
    }

    @Override // defpackage.er4
    public final void d(List list, iq4 iq4Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ep4 ep4Var = (ep4) it.next();
            qp4 qp4Var = ep4Var.m;
            qp4Var.getClass();
            sp4 sp4Var = (sp4) qp4Var;
            Bundle bundleA = ep4Var.a();
            int i = sp4Var.u;
            String str = sp4Var.w;
            if (i == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i2 = sp4Var.q;
                sb.append(i2 != 0 ? String.valueOf(i2) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            qp4 qp4VarJ = str != null ? sp4Var.j(str, false) : sp4Var.i(i, false);
            if (qp4VarJ == null) {
                String strValueOf = sp4Var.v;
                if (strValueOf == null) {
                    strValueOf = sp4Var.w;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(sp4Var.u);
                    }
                    sp4Var.v = strValueOf;
                }
                strValueOf.getClass();
                ed0.j(g21.o("navigation destination ", strValueOf, " is not a direct child of this NavGraph"));
                return;
            }
            er4 er4VarB = this.c.b(qp4VarJ.i);
            hp4 hp4VarB = b();
            Bundle bundleB = qp4VarJ.b(bundleA);
            eq4 eq4Var = hp4VarB.h;
            er4VarB.d(o90.D(g98.j(eq4Var.a, qp4VarJ, bundleB, eq4Var.g(), eq4Var.p)), iq4Var);
        }
    }

    @Override // defpackage.er4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public sp4 a() {
        return new sp4(this);
    }
}
