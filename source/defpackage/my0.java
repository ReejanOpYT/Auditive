package defpackage;

import java.util.HashMap;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class my0 {
    public static final /* synthetic */ long a = ur.a.objectFieldOffset(my0.class.getDeclaredField("current"));
    private volatile /* synthetic */ Object current = qt1.i;

    public final Object a(Object obj, yy0 yy0Var) throws Exception {
        my0 my0Var;
        while (true) {
            Map map = (Map) this.current;
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                return obj2;
            }
            HashMap map2 = new HashMap(map);
            Object objInvoke = yy0Var.invoke(obj);
            map2.put(obj, objInvoke);
            while (true) {
                Unsafe unsafe = ur.a;
                long j = a;
                my0Var = this;
                if (unsafe.compareAndSwapObject(my0Var, j, map, map2)) {
                    return objInvoke;
                }
                if (unsafe.getObjectVolatile(my0Var, j) != map) {
                    break;
                }
                this = my0Var;
            }
            this = my0Var;
        }
    }

    public final Object b(Object obj) {
        return ((Map) this.current).get(obj);
    }
}
