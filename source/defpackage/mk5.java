package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mk5 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(lk5.i, 0);
        map.put(lk5.m, 1);
        map.put(lk5.n, 2);
        for (lk5 lk5Var : map.keySet()) {
            a.append(((Integer) b.get(lk5Var)).intValue(), lk5Var);
        }
    }

    public static int a(lk5 lk5Var) {
        Integer num = (Integer) b.get(lk5Var);
        if (num != null) {
            return num.intValue();
        }
        ed0.g(lk5Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static lk5 b(int i) {
        lk5 lk5Var = (lk5) a.get(i);
        if (lk5Var != null) {
            return lk5Var;
        }
        ed0.j(gn4.l(i, "Unknown Priority for value "));
        return null;
    }
}
