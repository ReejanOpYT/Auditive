package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n55 implements mu5 {
    public final Set i;
    public final qm4 m = new qm4(new hh2[16]);

    public n55(Set set) {
        this.i = set;
    }

    @Override // defpackage.mu5
    public final void a() {
    }

    @Override // defpackage.mu5
    public final void b() {
    }

    @Override // defpackage.mu5
    public final void d() {
        qm4 qm4Var = this.m;
        Object[] objArr = qm4Var.i;
        int i = qm4Var.n;
        for (int i2 = 0; i2 < i; i2++) {
            mu5 mu5Var = ((hh2) objArr[i2]).a;
            this.i.remove(mu5Var);
            mu5Var.d();
        }
    }
}
