package defpackage;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q25 {
    public static final n25 e = new n25();
    public final List a;
    public final p25 d;
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final nr b = new nr(0);

    public q25(List list, ArrayList arrayList) {
        this.a = list;
        int size = list.size();
        int i = Integer.MIN_VALUE;
        p25 p25Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            p25 p25Var2 = (p25) list.get(i2);
            int i3 = p25Var2.e;
            if (i3 > i) {
                p25Var = p25Var2;
                i = i3;
            }
        }
        this.d = p25Var;
    }

    public final p25 a(i27 i27Var) {
        return (p25) this.b.get(i27Var);
    }
}
