package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class np0 extends w1 {
    public final Object i;
    public int m;
    public final /* synthetic */ op0 n;

    public np0(op0 op0Var, int i) {
        this.n = op0Var;
        Object obj = op0.u;
        this.i = op0Var.i()[i];
        this.m = i;
    }

    public final void a() {
        int i = this.m;
        Object obj = this.i;
        op0 op0Var = this.n;
        if (i != -1 && i < op0Var.size()) {
            if (be1.T(obj, op0Var.i()[this.m])) {
                return;
            }
        }
        Object obj2 = op0.u;
        this.m = op0Var.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        op0 op0Var = this.n;
        Map mapB = op0Var.b();
        if (mapB != null) {
            return mapB.get(this.i);
        }
        a();
        int i = this.m;
        if (i == -1) {
            return null;
        }
        return op0Var.j()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        op0 op0Var = this.n;
        Map mapB = op0Var.b();
        Object obj2 = this.i;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i = this.m;
        if (i == -1) {
            op0Var.put(obj2, obj);
            return null;
        }
        Object obj3 = op0Var.j()[i];
        op0Var.j()[this.m] = obj;
        return obj3;
    }
}
