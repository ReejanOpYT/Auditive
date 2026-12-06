package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ks5 {
    public SparseArray a;
    public int b;

    public final js5 a(int i) {
        SparseArray sparseArray = this.a;
        js5 js5Var = (js5) sparseArray.get(i);
        if (js5Var != null) {
            return js5Var;
        }
        js5 js5Var2 = new js5();
        sparseArray.put(i, js5Var2);
        return js5Var2;
    }
}
