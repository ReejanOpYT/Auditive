package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bq2 extends yo5 {
    public static final String p;
    public static final String q;
    public static final gc2 r;
    public final boolean n;
    public final boolean o;

    static {
        int i = nl7.a;
        p = Integer.toString(1, 36);
        q = Integer.toString(2, 36);
        r = new gc2((byte) 8);
    }

    public bq2() {
        this.n = false;
        this.o = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bq2)) {
            return false;
        }
        bq2 bq2Var = (bq2) obj;
        return this.o == bq2Var.o && this.n == bq2Var.n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.n), Boolean.valueOf(this.o)});
    }

    public bq2(boolean z) {
        this.n = true;
        this.o = z;
    }
}
