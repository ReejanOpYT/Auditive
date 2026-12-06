package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tn5 {
    public static final tn5 i;
    public static final /* synthetic */ tn5[] m;

    static {
        tn5 tn5Var = new tn5("DEFAULT", 0);
        i = tn5Var;
        tn5 tn5Var2 = new tn5("UNMETERED_ONLY", 1);
        tn5 tn5Var3 = new tn5("UNMETERED_OR_DAILY", 2);
        tn5 tn5Var4 = new tn5("FAST_IF_RADIO_AWAKE", 3);
        tn5 tn5Var5 = new tn5("NEVER", 4);
        tn5 tn5Var6 = new tn5("UNRECOGNIZED", 5);
        m = new tn5[]{tn5Var, tn5Var2, tn5Var3, tn5Var4, tn5Var5, tn5Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, tn5Var);
        sparseArray.put(1, tn5Var2);
        sparseArray.put(2, tn5Var3);
        sparseArray.put(3, tn5Var4);
        sparseArray.put(4, tn5Var5);
        sparseArray.put(-1, tn5Var6);
    }

    public static tn5 valueOf(String str) {
        return (tn5) Enum.valueOf(tn5.class, str);
    }

    public static tn5[] values() {
        return (tn5[]) m.clone();
    }
}
