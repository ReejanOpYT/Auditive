package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cu0 extends oz4 implements Serializable {
    public final Comparator[] i;

    public cu0(aa0 aa0Var, aa0 aa0Var2) {
        this.i = new Comparator[]{aa0Var, aa0Var2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.i;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cu0) {
            return Arrays.equals(this.i, ((cu0) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.i);
    }

    public final String toString() {
        String string = Arrays.toString(this.i);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 19);
        sb.append("Ordering.compound(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
