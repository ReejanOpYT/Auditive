package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ny0 implements Iterable {
    public final Object i = new Object();
    public final HashMap m = new HashMap();
    public Set n = Collections.EMPTY_SET;
    public List o = Collections.EMPTY_LIST;

    public final int a(xp1 xp1Var) {
        int iIntValue;
        synchronized (this.i) {
            try {
                iIntValue = this.m.containsKey(xp1Var) ? ((Integer) this.m.get(xp1Var)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.i) {
            it = this.o.iterator();
        }
        return it;
    }
}
