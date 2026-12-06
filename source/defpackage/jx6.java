package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jx6 extends u13 {
    public final Drawable a;
    public final t13 b;
    public final t31 c;
    public final o94 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public jx6(Drawable drawable, t13 t13Var, t31 t31Var, o94 o94Var, String str, boolean z, boolean z2) {
        this.a = drawable;
        this.b = t13Var;
        this.c = t31Var;
        this.d = o94Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.u13
    public final Drawable a() {
        return this.a;
    }

    @Override // defpackage.u13
    public final t13 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx6)) {
            return false;
        }
        jx6 jx6Var = (jx6) obj;
        return ua3.m(this.a, jx6Var.a) && ua3.m(this.b, jx6Var.b) && this.c == jx6Var.c && ua3.m(this.d, jx6Var.d) && ua3.m(this.e, jx6Var.e) && this.f == jx6Var.f && this.g == jx6Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        o94 o94Var = this.d;
        int iHashCode2 = (iHashCode + (o94Var != null ? o94Var.hashCode() : 0)) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + gn4.e((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }
}
