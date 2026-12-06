package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements n90 {
    public static final m6 q = new m6(new l6[0], 0, -9223372036854775807L, 0);
    public static final l6 r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final ed0 w;
    public final int i;
    public final long m;
    public final long n;
    public final int o;
    public final l6[] p;

    static {
        l6 l6Var = new l6(0L, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        int[] iArr = l6Var.p;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = l6Var.q;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        r = new l6(l6Var.i, 0, l6Var.n, iArrCopyOf, (Uri[]) Arrays.copyOf(l6Var.o, 0), jArrCopyOf, l6Var.r, l6Var.s);
        int i = nl7.a;
        s = Integer.toString(1, 36);
        t = Integer.toString(2, 36);
        u = Integer.toString(3, 36);
        v = Integer.toString(4, 36);
        w = new ed0((byte) 8);
    }

    public m6(l6[] l6VarArr, long j, long j2, int i) {
        this.m = j;
        this.n = j2;
        this.i = l6VarArr.length + i;
        this.p = l6VarArr;
        this.o = i;
    }

    public final l6 a(int i) {
        int i2 = this.o;
        return i < i2 ? r : this.p[i - i2];
    }

    public final boolean b(int i) {
        if (i != this.i - 1) {
            return false;
        }
        l6 l6VarA = a(i);
        String str = l6.t;
        return l6VarA.s && l6VarA.i == Long.MIN_VALUE && l6VarA.m == -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m6.class != obj.getClass()) {
            return false;
        }
        m6 m6Var = (m6) obj;
        int i = nl7.a;
        return this.i == m6Var.i && this.m == m6Var.m && this.n == m6Var.n && this.o == m6Var.o && Arrays.equals(this.p, m6Var.p);
    }

    public final int hashCode() {
        return (((((((this.i * 961) + ((int) this.m)) * 31) + ((int) this.n)) * 31) + this.o) * 31) + Arrays.hashCode(this.p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.m);
        sb.append(", adGroups=[");
        int i = 0;
        while (true) {
            l6[] l6VarArr = this.p;
            if (i >= l6VarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(l6VarArr[i].i);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < l6VarArr[i].p.length; i2++) {
                sb.append("ad(state=");
                int i3 = l6VarArr[i].p[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(l6VarArr[i].q[i2]);
                sb.append(')');
                if (i2 < l6VarArr[i].p.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < l6VarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
