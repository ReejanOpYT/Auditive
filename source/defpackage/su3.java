package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class su3 {
    public static final su3 i;
    public static final su3 m;
    public static final su3 n;
    public static final /* synthetic */ su3[] o;

    static {
        su3 su3Var = new su3("IsPlacedInLookahead", 0);
        i = su3Var;
        su3 su3Var2 = new su3("IsPlacedInApproach", 1);
        m = su3Var2;
        su3 su3Var3 = new su3("IsNotPlaced", 2);
        n = su3Var3;
        o = new su3[]{su3Var, su3Var2, su3Var3};
    }

    public static su3 valueOf(String str) {
        return (su3) Enum.valueOf(su3.class, str);
    }

    public static su3[] values() {
        return (su3[]) o.clone();
    }
}
