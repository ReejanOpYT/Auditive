package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vv1 {
    public final boolean a;
    public final String b;
    public final List c;

    public vv1(String str, List list, boolean z) {
        str.getClass();
        list.getClass();
        this.a = z;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv1)) {
            return false;
        }
        vv1 vv1Var = (vv1) obj;
        return this.a == vv1Var.a && ua3.m(this.b, vv1Var.b) && ua3.m(this.c, vv1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "EqualizerSettings(enabled=" + this.a + ", presetName=" + this.b + ", gainsDb=" + this.c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vv1() {
        lv1 lv1Var = uv1.a;
        this(lv1Var.a, lv1Var.b, false);
    }
}
