package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wz6 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public wz6(Handler handler) {
        this.a = handler;
    }

    public static vz6 b() {
        vz6 vz6Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                vz6Var = arrayList.isEmpty() ? new vz6() : (vz6) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return vz6Var;
    }

    public final vz6 a(int i, Object obj) {
        vz6 vz6VarB = b();
        vz6VarB.a = this.a.obtainMessage(i, obj);
        return vz6VarB;
    }

    public final void c(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void d(int i) {
        this.a.sendEmptyMessage(i);
    }
}
