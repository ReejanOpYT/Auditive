package defpackage;

import org.jsoup.nodes.DocumentType;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hf3 {
    public static final /* synthetic */ hf3[] i = {new hf3(DocumentType.PUBLIC_KEY, 0), new hf3("PROTECTED", 1), new hf3("INTERNAL", 2), new hf3("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    hf3 EF5;

    public static hf3 valueOf(String str) {
        return (hf3) Enum.valueOf(hf3.class, str);
    }

    public static hf3[] values() {
        return (hf3[]) i.clone();
    }
}
