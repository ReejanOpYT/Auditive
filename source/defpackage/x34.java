package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x34 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public x34(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == x34.class) {
            x34 x34Var = (x34) obj;
            if (TextUtils.equals(this.a, x34Var.a) && this.b == x34Var.b && this.c == x34Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((gn4.d(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
