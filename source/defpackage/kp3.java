package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kp3 {
    public static final ip3 a = new ip3();
    public static final jp3 b = new jp3();

    public void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) wj7.j(j, obj);
        if (list instanceof wl3) {
            objUnmodifiableList = ((wl3) list).x();
        } else if (ip3.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        wj7.q(j, obj, objUnmodifiableList);
    }

    public void b(long j, Object obj, Object obj2) {
        List list = (List) wj7.j(j, obj2);
        List listD = ip3.d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        wj7.q(j, obj, list);
    }

    public List c(long j, Object obj) {
        return ip3.d(obj, j, 10);
    }
}
