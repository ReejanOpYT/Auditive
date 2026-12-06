package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ym4 {
    public final AtomicReference a = new AtomicReference(null);
    public final cn4 b = new cn4();

    public final void a(wm4 wm4Var) {
        while (true) {
            AtomicReference atomicReference = this.a;
            wm4 wm4Var2 = (wm4) atomicReference.get();
            if (wm4Var2 != null && wm4Var.a.compareTo(wm4Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(wm4Var2, wm4Var)) {
                    if (wm4Var2 != null) {
                        wm4Var2.b.e(new i72("Mutation interrupted", (byte) 0));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == wm4Var2);
        }
    }
}
