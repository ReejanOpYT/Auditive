package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v01 {
    public static final v01 i;
    public static final v01 m;
    public static final v01 n;
    public static final v01 o;
    public static final v01 p;
    public static final v01 q;
    public static final /* synthetic */ v01[] r;

    /* JADX INFO: Fake field, exist only in values array */
    v01 EF0;

    static {
        v01 v01Var = new v01("Disabled", 0);
        v01 v01Var2 = new v01("BitPerfect", 1);
        v01 v01Var3 = new v01("Paused", 2);
        i = v01Var3;
        v01 v01Var4 = new v01("RepeatOne", 3);
        m = v01Var4;
        v01 v01Var5 = new v01("UnknownDuration", 4);
        n = v01Var5;
        v01 v01Var6 = new v01("NoNextItem", 5);
        o = v01Var6;
        v01 v01Var7 = new v01("Ended", 6);
        p = v01Var7;
        v01 v01Var8 = new v01("TooEarly", 7);
        q = v01Var8;
        r = new v01[]{v01Var, v01Var2, v01Var3, v01Var4, v01Var5, v01Var6, v01Var7, v01Var8};
    }

    public static v01 valueOf(String str) {
        return (v01) Enum.valueOf(v01.class, str);
    }

    public static v01[] values() {
        return (v01[]) r.clone();
    }
}
