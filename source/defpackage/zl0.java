package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zl0 {
    public static final zl0 i;
    public static final /* synthetic */ zl0[] m;

    /* JADX INFO: Fake field, exist only in values array */
    zl0 EF0;

    static {
        zl0 zl0Var = new zl0("UNKNOWN", 0);
        zl0 zl0Var2 = new zl0("ANDROID_FIREBASE", 1);
        i = zl0Var2;
        m = new zl0[]{zl0Var, zl0Var2};
    }

    public static zl0 valueOf(String str) {
        return (zl0) Enum.valueOf(zl0.class, str);
    }

    public static zl0[] values() {
        return (zl0[]) m.clone();
    }
}
