package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rz1 {
    public static volatile rz1 a;
    public static final rz1 b;

    static {
        rz1 rz1Var = new rz1();
        Map map = Collections.EMPTY_MAP;
        b = rz1Var;
    }

    public static rz1 a() {
        rz1 rz1Var;
        Class cls = gc.a;
        rz1 rz1Var2 = a;
        if (rz1Var2 != null) {
            return rz1Var2;
        }
        synchronized (rz1.class) {
            try {
                rz1Var = a;
                if (rz1Var == null) {
                    Class cls2 = pz1.a;
                    rz1 rz1Var3 = null;
                    if (cls2 != null) {
                        try {
                            rz1Var3 = (rz1) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    rz1Var = rz1Var3 != null ? rz1Var3 : b;
                    a = rz1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rz1Var;
    }
}
