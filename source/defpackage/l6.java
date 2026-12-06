package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l6 implements n90 {
    public static final String A;
    public static final ed0 B;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final long i;
    public final int m;
    public final int n;
    public final Uri[] o;
    public final int[] p;
    public final long[] q;
    public final long r;
    public final boolean s;

    static {
        int i = nl7.a;
        t = Integer.toString(0, 36);
        u = Integer.toString(1, 36);
        v = Integer.toString(2, 36);
        w = Integer.toString(3, 36);
        x = Integer.toString(4, 36);
        y = Integer.toString(5, 36);
        z = Integer.toString(6, 36);
        A = Integer.toString(7, 36);
        B = new ed0((byte) 9);
    }

    public l6(long j, int i, int i2, int[] iArr, Uri[] uriArr, long[] jArr, long j2, boolean z2) {
        l5.f(iArr.length == uriArr.length);
        this.i = j;
        this.m = i;
        this.n = i2;
        this.p = iArr;
        this.o = uriArr;
        this.q = jArr;
        this.r = j2;
        this.s = z2;
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.p;
            if (i3 >= iArr.length || this.s || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l6.class != obj.getClass()) {
            return false;
        }
        l6 l6Var = (l6) obj;
        return this.i == l6Var.i && this.m == l6Var.m && this.n == l6Var.n && Arrays.equals(this.o, l6Var.o) && Arrays.equals(this.p, l6Var.p) && Arrays.equals(this.q, l6Var.q) && this.r == l6Var.r && this.s == l6Var.s;
    }

    public final int hashCode() {
        int i = ((this.m * 31) + this.n) * 31;
        long j = this.i;
        int iHashCode = (Arrays.hashCode(this.q) + ((Arrays.hashCode(this.p) + ((((i + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.o)) * 31)) * 31)) * 31;
        long j2 = this.r;
        return ((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.s ? 1 : 0);
    }
}
