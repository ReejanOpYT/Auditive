package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yi5 implements xi5, Serializable {
    public final List i;

    public yi5(List list) {
        this.i = list;
    }

    @Override // defpackage.xi5
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.i;
            if (i >= list.size()) {
                return true;
            }
            if (!((xi5) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yi5) {
            return this.i.equals(((yi5) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.i) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
