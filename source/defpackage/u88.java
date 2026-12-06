package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u88 {
    public final String a;
    public final boolean b;

    public u88(String str, boolean z) {
        fd1.m(str);
        this.a = str;
        fd1.m("com.google.android.gms");
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u88)) {
            return false;
        }
        u88 u88Var = (u88) obj;
        return vf1.s(this.a, u88Var.a) && vf1.s("com.google.android.gms", "com.google.android.gms") && vf1.s(null, null) && this.b == u88Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, "com.google.android.gms", null, 4225, Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        fd1.o(null);
        throw null;
    }
}
