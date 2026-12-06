package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o20 {
    public static final /* synthetic */ o20[] i = {new o20("PRESENT", 0), new o20("ABSENT", 1), new o20("PRESENT_OPTIONAL", 2), new o20("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    o20 EF5;

    public static o20 valueOf(String str) {
        return (o20) Enum.valueOf(o20.class, str);
    }

    public static o20[] values() {
        return (o20[]) i.clone();
    }
}
