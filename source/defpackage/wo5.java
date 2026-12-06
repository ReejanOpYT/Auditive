package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wo5 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public wo5(String str, long j, long j2) {
        this.c = str == null ? VideoStream.RESOLUTION_UNKNOWN : str;
        this.a = j;
        this.b = j2;
    }

    public final wo5 a(wo5 wo5Var, String str) {
        String strO = pk6.o(str, this.c);
        if (wo5Var == null) {
            return null;
        }
        long j = wo5Var.b;
        if (!strO.equals(pk6.o(str, wo5Var.c))) {
            return null;
        }
        long j2 = this.b;
        if (j2 != -1) {
            long j3 = this.a;
            if (j3 + j2 == wo5Var.a) {
                return new wo5(strO, j3, j != -1 ? j2 + j : -1L);
            }
        }
        if (j == -1) {
            return null;
        }
        long j4 = wo5Var.a;
        if (j4 + j == this.a) {
            return new wo5(strO, j4, j2 != -1 ? j + j2 : -1L);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wo5.class != obj.getClass()) {
            return false;
        }
        wo5 wo5Var = (wo5) obj;
        return this.a == wo5Var.a && this.b == wo5Var.b && this.c.equals(wo5Var.c);
    }

    public final int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        this.d = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return g21.m(this.b, ")", sb);
    }
}
