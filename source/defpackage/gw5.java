package defpackage;

import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gw5 {
    public final ac2 a;
    public final zb2 b;

    public gw5(ac2 ac2Var, zb2 zb2Var) {
        this.a = ac2Var;
        this.b = zb2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw5)) {
            return false;
        }
        gw5 gw5Var = (gw5) obj;
        return ua3.m(this.a, gw5Var.a) && this.b.equals(gw5Var.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + g21.c(0, g21.c(0, ((R.font.google_sans_flex * 31) + this.a.i) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + R.font.google_sans_flex + ", weight=" + this.a + ", style=Normal, loadingStrategy=Blocking)";
    }
}
