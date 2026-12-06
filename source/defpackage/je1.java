package defpackage;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class je1 {
    public final IBinder a;
    public final le1 b;

    public je1(IBinder iBinder, le1 le1Var) {
        this.a = iBinder;
        this.b = le1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof je1) {
            je1 je1Var = (je1) obj;
            return this.a.equals(je1Var.a) && this.b == je1Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoundRpc(binder=" + this.a + ", connection=" + this.b + ")";
    }
}
