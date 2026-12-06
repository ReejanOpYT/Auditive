package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dx5 implements Serializable {
    public final Throwable i;

    public dx5(Throwable th) {
        th.getClass();
        this.i = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dx5) {
            return ua3.m(this.i, ((dx5) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.i + ')';
    }
}
