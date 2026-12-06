package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tq extends p {
    @Override // defpackage.uq
    public final void d(int i, Object obj) {
    }

    @Override // defpackage.uq
    public final void g(int i, int i2, int i3) {
        ArrayList arrayListK = k();
        int i4 = i > i2 ? i2 : i2 - i3;
        if (i3 != 1) {
            List listSubList = arrayListK.subList(i, i3 + i);
            ArrayList arrayListT0 = on0.T0(listSubList);
            listSubList.clear();
            arrayListK.addAll(i4, arrayListT0);
            return;
        }
        if (i == i2 + 1 || i == i2 - 1) {
            arrayListK.set(i, arrayListK.set(i2, arrayListK.get(i)));
        } else {
            arrayListK.add(i4, arrayListK.remove(i));
        }
    }

    @Override // defpackage.uq
    public final void h(int i, int i2) {
        ArrayList arrayListK = k();
        if (i2 == 1) {
            arrayListK.remove(i);
        } else {
            arrayListK.subList(i, i2 + i).clear();
        }
    }

    public final ArrayList k() {
        uu5 uu5Var = (uu5) this.m;
        if (uu5Var instanceof uu5) {
            return uu5Var.b;
        }
        ed0.l("Current node cannot accept children");
        return null;
    }

    @Override // defpackage.uq
    public final void v(int i, Object obj) {
        uu5 uu5Var = (uu5) obj;
        Object obj2 = this.m;
        obj2.getClass();
        int i2 = ((uu5) obj2).a;
        if (i2 > 0) {
            if (uu5Var instanceof uu5) {
                uu5Var.a = i2 - 1;
            }
            k().add(i, uu5Var);
        } else {
            Object obj3 = this.i;
            obj3.getClass();
            throw new IllegalArgumentException(("Too many embedded views for the current surface. The maximum depth is: " + ((uu5) obj3).a).toString());
        }
    }
}
