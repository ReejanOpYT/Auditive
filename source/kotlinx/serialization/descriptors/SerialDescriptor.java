package kotlinx.serialization.descriptors;

import defpackage.pd1;
import defpackage.pt1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface SerialDescriptor {
    String a();

    default boolean c() {
        return false;
    }

    int d(String str);

    pd1 e();

    int f();

    String g(int i);

    default List getAnnotations() {
        return pt1.i;
    }

    List h(int i);

    SerialDescriptor i(int i);

    default boolean isInline() {
        return false;
    }

    boolean j(int i);
}
