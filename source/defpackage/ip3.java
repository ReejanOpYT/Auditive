package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ip3 extends kp3 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(Object obj, long j, int i) {
        List list = (List) wj7.j(j, obj);
        if (list.isEmpty()) {
            List ul3Var = list instanceof wl3 ? new ul3(i) : new ArrayList(i);
            wj7.q(j, obj, ul3Var);
            return ul3Var;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            wj7.q(j, obj, arrayList);
            return arrayList;
        }
        if (!(list instanceof oj7)) {
            return list;
        }
        ul3 ul3Var2 = new ul3(list.size() + i);
        ul3Var2.addAll((oj7) list);
        wj7.q(j, obj, ul3Var2);
        return ul3Var2;
    }
}
