package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mc6 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final y13 e;
    public final gg2 f;
    public final gg2 g;
    public final rh6 h;
    public final String i;
    public final hv1 j;

    public mc6(String str, String str2, String str3, List list, y13 y13Var, gg2 gg2Var, gg2 gg2Var2, rh6 rh6Var, String str4, hv1 hv1Var) {
        gg2Var.getClass();
        gg2Var2.getClass();
        rh6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = y13Var;
        this.f = gg2Var;
        this.g = gg2Var2;
        this.h = rh6Var;
        this.i = str4;
        this.j = hv1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc6)) {
            return false;
        }
        mc6 mc6Var = (mc6) obj;
        return this.a.equals(mc6Var.a) && this.b.equals(mc6Var.b) && this.c.equals(mc6Var.c) && this.d.equals(mc6Var.d) && this.e.equals(mc6Var.e) && ua3.m(this.f, mc6Var.f) && ua3.m(this.g, mc6Var.g) && this.h == mc6Var.h && this.i.equals(mc6Var.i) && this.j == mc6Var.j;
    }

    public final int hashCode() {
        return this.j.hashCode() + gn4.d((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + gn4.f(gn4.d(gn4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), this.d, 31)) * 31)) * 31)) * 31)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("SettingsEntry(id=", this.a, ", title=", this.b, ", subtitle=");
        sbU.append(this.c);
        sbU.append(", keywords=");
        sbU.append(this.d);
        sbU.append(", icon=");
        sbU.append(this.e);
        sbU.append(", iconContainer=");
        sbU.append(this.f);
        sbU.append(", iconTint=");
        sbU.append(this.g);
        sbU.append(", parentTab=");
        sbU.append(this.h);
        sbU.append(", section=");
        sbU.append(this.i);
        sbU.append(", type=");
        sbU.append(this.j);
        sbU.append(")");
        return sbU.toString();
    }
}
