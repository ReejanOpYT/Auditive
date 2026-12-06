package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zv3 {
    public final long a;
    public final long b;
    public final String c;
    public final boolean d;
    public final boolean e;

    public zv3(long j, long j2, String str, boolean z, boolean z2) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = z;
        this.e = z2;
    }

    public static zv3 a(zv3 zv3Var, long j, long j2, String str, int i) {
        if ((i & 1) != 0) {
            j = zv3Var.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = zv3Var.b;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = zv3Var.c;
        }
        String str2 = str;
        boolean z = (i & 8) != 0 ? zv3Var.d : true;
        boolean z2 = zv3Var.e;
        zv3Var.getClass();
        str2.getClass();
        return new zv3(j3, j4, str2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv3)) {
            return false;
        }
        zv3 zv3Var = (zv3) obj;
        return this.a == zv3Var.a && this.b == zv3Var.b && ua3.m(this.c, zv3Var.c) && this.d == zv3Var.d && this.e == zv3Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + gn4.e(gn4.d(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = gn4.t(this.a, "LyricSyllable(timeMs=", ", durationMs=");
        sbT.append(this.b);
        sbT.append(", text=");
        sbT.append(this.c);
        sbT.append(", isBackground=");
        sbT.append(this.d);
        sbT.append(", appendToPrevious=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ zv3(long j, long j2, String str, boolean z, int i) {
        this(j, j2, str, (i & 8) != 0 ? false : z, false);
    }
}
