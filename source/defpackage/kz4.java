package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kz4 {
    public final Context a;
    public final Bitmap.Config b;
    public final ColorSpace c;
    public final dn6 d;
    public final m26 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final up2 j;
    public final u17 k;
    public final j35 l;
    public final fd0 m;
    public final fd0 n;
    public final fd0 o;

    public kz4(Context context, Bitmap.Config config, ColorSpace colorSpace, dn6 dn6Var, m26 m26Var, boolean z, boolean z2, boolean z3, String str, up2 up2Var, u17 u17Var, j35 j35Var, fd0 fd0Var, fd0 fd0Var2, fd0 fd0Var3) {
        this.a = context;
        this.b = config;
        this.c = colorSpace;
        this.d = dn6Var;
        this.e = m26Var;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = str;
        this.j = up2Var;
        this.k = u17Var;
        this.l = j35Var;
        this.m = fd0Var;
        this.n = fd0Var2;
        this.o = fd0Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz4)) {
            return false;
        }
        kz4 kz4Var = (kz4) obj;
        return ua3.m(this.a, kz4Var.a) && this.b == kz4Var.b && ua3.m(this.c, kz4Var.c) && ua3.m(this.d, kz4Var.d) && this.e == kz4Var.e && this.f == kz4Var.f && this.g == kz4Var.g && this.h == kz4Var.h && ua3.m(this.i, kz4Var.i) && ua3.m(this.j, kz4Var.j) && ua3.m(this.k, kz4Var.k) && ua3.m(this.l, kz4Var.l) && this.m == kz4Var.m && this.n == kz4Var.n && this.o == kz4Var.o;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.c;
        int iE = gn4.e(gn4.e(gn4.e((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.i.hashCode() + ((this.k.a.hashCode() + ((((iE + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.j.i)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
