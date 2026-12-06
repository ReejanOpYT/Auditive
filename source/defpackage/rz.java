package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rz implements zu4 {
    public static final rz a = new rz();
    public static final u42 b;
    public static final u42 c;

    static {
        dw dwVar = new dw(1);
        HashMap map = new HashMap();
        map.put(hm5.class, dwVar);
        b = new u42("logSource", Collections.unmodifiableMap(new HashMap(map)));
        dw dwVar2 = new dw(2);
        HashMap map2 = new HashMap();
        map2.put(hm5.class, dwVar2);
        c = new u42("logEventDropped", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        jt3 jt3Var = (jt3) obj;
        av4 av4Var = (av4) obj2;
        av4Var.a(b, jt3Var.a);
        av4Var.a(c, jt3Var.b);
    }
}
