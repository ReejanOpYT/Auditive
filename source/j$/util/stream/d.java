package j$.util.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Set set = DesugarCollectors.a;
        Object[] array = ((List) obj).toArray();
        ArrayList arrayList = new ArrayList(array.length);
        for (Object obj2 : array) {
            Objects.requireNonNull(obj2);
            arrayList.add(obj2);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
