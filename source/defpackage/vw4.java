package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vw4 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public qf2 c;

    public vw4(boolean z) {
        this.a = z;
    }

    public void a() {
    }

    public abstract void b();

    public void c(f10 f10Var) {
    }

    public void d(f10 f10Var) {
    }

    public final void e() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ke0) it.next()).cancel();
        }
    }
}
