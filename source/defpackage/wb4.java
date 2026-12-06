package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 {
    public final SparseArray a;
    public sh7 b;

    public wb4(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(sh7 sh7Var, int i, int i2) {
        int iA = sh7Var.a(i);
        SparseArray sparseArray = this.a;
        wb4 wb4Var = (wb4) sparseArray.get(iA);
        if (wb4Var == null) {
            wb4Var = new wb4(1);
            sparseArray.put(sh7Var.a(i), wb4Var);
        }
        if (i2 > i) {
            wb4Var.a(sh7Var, i + 1, i2);
        } else {
            wb4Var.b = sh7Var;
        }
    }
}
