package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ri5 {
    public static final ri5 i;
    public static final ri5 m;
    public static final ri5 n;
    public static final /* synthetic */ ri5[] o;

    static {
        ri5 ri5Var = new ri5("EXACT", 0);
        i = ri5Var;
        ri5 ri5Var2 = new ri5("INEXACT", 1);
        m = ri5Var2;
        ri5 ri5Var3 = new ri5("AUTOMATIC", 2);
        n = ri5Var3;
        o = new ri5[]{ri5Var, ri5Var2, ri5Var3};
    }

    public static ri5 valueOf(String str) {
        return (ri5) Enum.valueOf(ri5.class, str);
    }

    public static ri5[] values() {
        return (ri5[]) o.clone();
    }
}
