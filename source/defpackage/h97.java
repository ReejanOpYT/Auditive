package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h97 extends yo5 {
    public static final String p;
    public static final String q;
    public static final hs6 r;
    public final boolean n;
    public final boolean o;

    static {
        int i = nl7.a;
        p = Integer.toString(1, 36);
        q = Integer.toString(2, 36);
        r = new hs6((byte) 7);
    }

    public h97() {
        this.n = false;
        this.o = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h97)) {
            return false;
        }
        h97 h97Var = (h97) obj;
        return this.o == h97Var.o && this.n == h97Var.n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.n), Boolean.valueOf(this.o)});
    }

    public h97(boolean z) {
        this.n = true;
        this.o = z;
    }
}
