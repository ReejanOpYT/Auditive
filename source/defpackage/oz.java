package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oz implements zu4 {
    public static final oz a = new oz();
    public static final u42 b;
    public static final u42 c;
    public static final u42 d;
    public static final u42 e;

    static {
        dw dwVar = new dw(1);
        HashMap map = new HashMap();
        map.put(hm5.class, dwVar);
        b = new u42("window", Collections.unmodifiableMap(new HashMap(map)));
        dw dwVar2 = new dw(2);
        HashMap map2 = new HashMap();
        map2.put(hm5.class, dwVar2);
        c = new u42("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        dw dwVar3 = new dw(3);
        HashMap map3 = new HashMap();
        map3.put(hm5.class, dwVar3);
        d = new u42("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        dw dwVar4 = new dw(4);
        HashMap map4 = new HashMap();
        map4.put(hm5.class, dwVar4);
        e = new u42("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        bm0 bm0Var = (bm0) obj;
        av4 av4Var = (av4) obj2;
        av4Var.a(b, bm0Var.a);
        av4Var.a(c, bm0Var.b);
        av4Var.a(d, bm0Var.c);
        av4Var.a(e, bm0Var.d);
    }
}
