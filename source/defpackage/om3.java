package defpackage;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class om3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ om3[] $VALUES;
    public static final mm3 Companion;
    public static final om3 ON_ANY;
    public static final om3 ON_CREATE;
    public static final om3 ON_DESTROY;
    public static final om3 ON_PAUSE;
    public static final om3 ON_RESUME;
    public static final om3 ON_START;
    public static final om3 ON_STOP;

    static {
        om3 om3Var = new om3("ON_CREATE", 0);
        ON_CREATE = om3Var;
        om3 om3Var2 = new om3("ON_START", 1);
        ON_START = om3Var2;
        om3 om3Var3 = new om3("ON_RESUME", 2);
        ON_RESUME = om3Var3;
        om3 om3Var4 = new om3("ON_PAUSE", 3);
        ON_PAUSE = om3Var4;
        om3 om3Var5 = new om3("ON_STOP", 4);
        ON_STOP = om3Var5;
        om3 om3Var6 = new om3("ON_DESTROY", 5);
        ON_DESTROY = om3Var6;
        om3 om3Var7 = new om3("ON_ANY", 6);
        ON_ANY = om3Var7;
        om3[] om3VarArr = {om3Var, om3Var2, om3Var3, om3Var4, om3Var5, om3Var6, om3Var7};
        $VALUES = om3VarArr;
        $ENTRIES = new jv1(om3VarArr);
        Companion = new mm3();
    }

    public static om3 valueOf(String str) {
        return (om3) Enum.valueOf(om3.class, str);
    }

    public static om3[] values() {
        return (om3[]) $VALUES.clone();
    }

    public final pm3 a() {
        switch (nm3.a[ordinal()]) {
            case 1:
            case 2:
                return pm3.n;
            case 3:
            case 4:
                return pm3.o;
            case 5:
                return pm3.p;
            case 6:
                return pm3.i;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                ed0.b();
                return null;
        }
    }
}
