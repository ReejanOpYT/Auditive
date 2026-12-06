package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aa0 extends oz4 implements Serializable {
    public final cg2 i;
    public final oz4 m;

    public aa0(cg2 cg2Var, oz4 oz4Var) {
        this.i = cg2Var;
        this.m = oz4Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cg2 cg2Var = this.i;
        return this.m.compare(cg2Var.apply(obj), cg2Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa0)) {
            return false;
        }
        aa0 aa0Var = (aa0) obj;
        return this.i.equals(aa0Var.i) && this.m.equals(aa0Var.m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.i, this.m});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.m);
        String strValueOf2 = String.valueOf(this.i);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 13);
        sb.append(strValueOf);
        sb.append(".onResultOf(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
