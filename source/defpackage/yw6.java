package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class yw6 implements j03 {
    public volatile boolean i = false;
    public final ConcurrentHashMap m = new ConcurrentHashMap();
    public final LinkedBlockingQueue n = new LinkedBlockingQueue();

    @Override // defpackage.j03
    public final synchronized qt3 a(String str) {
        xw6 xw6Var;
        xw6Var = (xw6) this.m.get(str);
        if (xw6Var == null) {
            xw6Var = new xw6(str, this.n, this.i);
            this.m.put(str, xw6Var);
        }
        return xw6Var;
    }
}
