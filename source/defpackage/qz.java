package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qz implements zu4 {
    public static final qz a = new qz();
    public static final u42 b;
    public static final u42 c;

    static {
        dw dwVar = new dw(1);
        HashMap map = new HashMap();
        map.put(hm5.class, dwVar);
        b = new u42("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        dw dwVar2 = new dw(3);
        HashMap map2 = new HashMap();
        map2.put(hm5.class, dwVar2);
        c = new u42("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        dt3 dt3Var = (dt3) obj;
        av4 av4Var = (av4) obj2;
        av4Var.d(b, dt3Var.a);
        av4Var.a(c, dt3Var.b);
    }
}
