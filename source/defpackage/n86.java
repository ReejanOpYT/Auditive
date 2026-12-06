package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n86 {
    public static final n86 i;
    public static final /* synthetic */ n86[] m;

    static {
        n86 n86Var = new n86("EditableText", 0);
        i = n86Var;
        m = new n86[]{n86Var, new n86("StaticText", 1)};
    }

    public static n86 valueOf(String str) {
        return (n86) Enum.valueOf(n86.class, str);
    }

    public static n86[] values() {
        return (n86[]) m.clone();
    }
}
