package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ep7 {
    public final fp7 a = new fp7();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        fp7 fp7Var = this.a;
        if (fp7Var.d) {
            fp7.a(autoCloseable);
            return;
        }
        synchronized (fp7Var.a) {
            autoCloseable2 = (AutoCloseable) fp7Var.b.put(str, autoCloseable);
        }
        fp7.a(autoCloseable2);
    }

    public final void b() {
        fp7 fp7Var = this.a;
        if (!fp7Var.d) {
            fp7Var.d = true;
            synchronized (fp7Var.a) {
                try {
                    Iterator it = fp7Var.b.values().iterator();
                    while (it.hasNext()) {
                        fp7.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = fp7Var.c.iterator();
                    while (it2.hasNext()) {
                        fp7.a((AutoCloseable) it2.next());
                    }
                    fp7Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        fp7 fp7Var = this.a;
        synchronized (fp7Var.a) {
            autoCloseable = (AutoCloseable) fp7Var.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
