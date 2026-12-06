package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t43 {
    public final db1 a;
    public final AtomicInteger b;

    public t43(db1 db1Var) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.a = db1Var;
        this.b = atomicInteger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t43)) {
            return false;
        }
        t43 t43Var = (t43) obj;
        return this.a.equals(t43Var.a) && this.b.equals(t43Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SharedStreamRequest(deferred=" + this.a + ", waiters=" + this.b + ")";
    }
}
