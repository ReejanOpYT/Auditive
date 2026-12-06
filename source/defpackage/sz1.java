package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sz1 {
    public static volatile sz1 a;
    public static final sz1 b;

    static {
        sz1 sz1Var = new sz1();
        Map map = Collections.EMPTY_MAP;
        b = sz1Var;
    }

    public static sz1 a() {
        sz1 sz1Var;
        sz1 sz1Var2 = a;
        if (sz1Var2 != null) {
            return sz1Var2;
        }
        synchronized (sz1.class) {
            try {
                sz1Var = a;
                if (sz1Var == null) {
                    Class cls = qz1.a;
                    sz1 sz1Var3 = null;
                    if (cls != null) {
                        try {
                            sz1Var3 = (sz1) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    sz1Var = sz1Var3 != null ? sz1Var3 : b;
                    a = sz1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sz1Var;
    }
}
