package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w85 implements n90 {
    public final c72 i;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        l5.j(!false);
        new c72(sparseBooleanArray);
        int i = nl7.a;
        Integer.toString(0, 36);
    }

    public w85(c72 c72Var) {
        this.i = c72Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w85) {
            return this.i.equals(((w85) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }
}
