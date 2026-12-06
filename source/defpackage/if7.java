package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class if7 {
    public final o02 a;
    public final qn6 b;
    public final th0 c;
    public final n26 d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ if7(o02 o02Var, qn6 qn6Var, th0 th0Var, n26 n26Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : o02Var, (i & 2) != 0 ? null : qn6Var, (i & 4) != 0 ? null : th0Var, (i & 8) != 0 ? null : n26Var, (i & 32) == 0, (i & 64) != 0 ? qt1.i : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if7)) {
            return false;
        }
        if7 if7Var = (if7) obj;
        return ua3.m(this.a, if7Var.a) && ua3.m(this.b, if7Var.b) && ua3.m(this.c, if7Var.c) && ua3.m(this.d, if7Var.d) && this.e == if7Var.e && ua3.m(this.f, if7Var.f);
    }

    public final int hashCode() {
        o02 o02Var = this.a;
        int iHashCode = (o02Var == null ? 0 : o02Var.hashCode()) * 31;
        qn6 qn6Var = this.b;
        int iHashCode2 = (iHashCode + (qn6Var == null ? 0 : qn6Var.hashCode())) * 31;
        th0 th0Var = this.c;
        int iHashCode3 = (iHashCode2 + (th0Var == null ? 0 : th0Var.hashCode())) * 31;
        n26 n26Var = this.d;
        return this.f.hashCode() + gn4.e((iHashCode3 + (n26Var != null ? n26Var.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ")";
    }

    public if7(o02 o02Var, qn6 qn6Var, th0 th0Var, n26 n26Var, boolean z, Map map) {
        this.a = o02Var;
        this.b = qn6Var;
        this.c = th0Var;
        this.d = n26Var;
        this.e = z;
        this.f = map;
    }
}
