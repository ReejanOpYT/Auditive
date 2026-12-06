package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jp3 extends kp3 {
    @Override // defpackage.kp3
    public final void a(long j, Object obj) {
        ((j2) ((h93) wj7.j(j, obj))).i = false;
    }

    @Override // defpackage.kp3
    public final void b(long j, Object obj, Object obj2) {
        h93 h93VarC = (h93) wj7.j(j, obj);
        h93 h93Var = (h93) wj7.j(j, obj2);
        int size = h93VarC.size();
        int size2 = h93Var.size();
        if (size > 0 && size2 > 0) {
            if (!((j2) h93VarC).i) {
                h93VarC = h93VarC.c(size2 + size);
            }
            h93VarC.addAll(h93Var);
        }
        if (size > 0) {
            h93Var = h93VarC;
        }
        wj7.q(j, obj, h93Var);
    }

    @Override // defpackage.kp3
    public final List c(long j, Object obj) {
        h93 h93Var = (h93) wj7.j(j, obj);
        if (((j2) h93Var).i) {
            return h93Var;
        }
        int size = h93Var.size();
        h93 h93VarC = h93Var.c(size == 0 ? 10 : size * 2);
        wj7.q(j, obj, h93VarC);
        return h93VarC;
    }
}
