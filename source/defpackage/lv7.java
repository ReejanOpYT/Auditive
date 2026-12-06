package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lv7 {
    public static final lv7 b;
    public vf a;

    static {
        lv7 lv7Var = new lv7();
        lv7Var.a = null;
        b = lv7Var;
    }

    public static vf a(Context context) {
        vf vfVar;
        lv7 lv7Var = b;
        synchronized (lv7Var) {
            try {
                vfVar = lv7Var.a;
                if (vfVar == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    vfVar = new vf(context, (char) 0);
                    lv7Var.a = vfVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return vfVar;
    }
}
