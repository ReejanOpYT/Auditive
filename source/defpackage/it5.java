package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class it5 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ jt5 m;

    public /* synthetic */ it5(jt5 jt5Var, byte b) {
        this.i = b;
        this.m = jt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        jt5 jt5Var = this.m;
        switch (b) {
            case 0:
                SparseArray sparseArray = jt5Var.h;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((mt5) sparseArray.valueAt(i)).getClass();
                    mt5.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                pt5 pt5Var = jt5Var.i;
                if (pt5Var.n == jt5Var) {
                    pt5Var.j();
                }
                break;
        }
    }
}
