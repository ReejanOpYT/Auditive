package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xv1 extends u13 {
    public final Drawable a;
    public final t13 b;
    public final Throwable c;

    public xv1(Drawable drawable, t13 t13Var, Throwable th) {
        this.a = drawable;
        this.b = t13Var;
        this.c = th;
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
        if (!(obj instanceof xv1)) {
            return false;
        }
        xv1 xv1Var = (xv1) obj;
        return ua3.m(this.a, xv1Var.a) && ua3.m(this.b, xv1Var.b) && this.c.equals(xv1Var.c);
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = drawable != null ? drawable.hashCode() : 0;
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }
}
