package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pz implements zu4 {
    public static final pz a = new pz();
    public static final u42 b;

    static {
        dw dwVar = new dw(1);
        HashMap map = new HashMap();
        map.put(hm5.class, dwVar);
        b = new u42("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        ((av4) obj2).a(b, ((um2) obj).a);
    }
}
