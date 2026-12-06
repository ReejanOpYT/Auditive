package kotlin;

import defpackage.ua3;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Pair implements Serializable {
    public final Object i;
    public final Object m;

    public Pair(Object obj, Object obj2) {
        this.i = obj;
        this.m = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ua3.m(this.i, pair.i) && ua3.m(this.m, pair.m);
    }

    public final int hashCode() {
        Object obj = this.i;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.m;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.i + ", " + this.m + ')';
    }
}
