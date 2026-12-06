package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface tv6 {
    static {
        int i = sv6.a;
    }

    Set b();

    boolean c();

    default boolean contains(String str) {
        return e(str) != null;
    }

    default void d(gg2 gg2Var) {
        for (Map.Entry entry : b()) {
            gg2Var.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    List e(String str);

    default String f(String str) {
        List listE = e(str);
        if (listE != null) {
            return (String) on0.m0(listE);
        }
        return null;
    }

    boolean isEmpty();

    Set names();
}
