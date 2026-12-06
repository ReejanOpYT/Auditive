package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l96 {
    public final f96 a;
    public final ql4 b;

    public l96(k96 k96Var, a83 a83Var) {
        this.a = k96Var.d;
        List listI = k96Var.i((4 & 1) != 0 ? !k96Var.b : false, (4 & 2) == 0);
        this.b = new ql4(listI.size());
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            k96 k96Var2 = (k96) listI.get(i);
            if (a83Var.a(k96Var2.f)) {
                this.b.a(k96Var2.f);
            }
        }
    }
}
