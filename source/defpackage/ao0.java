package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ao0 implements n90 {
    public static final ao0 s = new ao0(1, 2, 3, -1, -1, null);
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final ed0 z;
    public final int i;
    public final int m;
    public final int n;
    public final byte[] o;
    public final int p;
    public final int q;
    public int r;

    static {
        int i = nl7.a;
        t = Integer.toString(0, 36);
        u = Integer.toString(1, 36);
        v = Integer.toString(2, 36);
        w = Integer.toString(3, 36);
        x = Integer.toString(4, 36);
        y = Integer.toString(5, 36);
        z = new ed0((byte) 25);
    }

    public ao0(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.i = i;
        this.m = i2;
        this.n = i3;
        this.o = bArr;
        this.p = i4;
        this.q = i5;
    }

    public static String a(int i) {
        if (i == -1) {
            return "Unset color transfer";
        }
        if (i == 10) {
            return "Gamma 2.2";
        }
        if (i == 1) {
            return "Linear";
        }
        if (i == 2) {
            return "sRGB";
        }
        if (i == 3) {
            return "SDR SMPTE 170M";
        }
        if (i != 6) {
            return i != 7 ? "Undefined color transfer" : "HLG";
        }
        return "ST2084 PQ";
    }

    public static int b(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int c(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ao0.class == obj.getClass()) {
            ao0 ao0Var = (ao0) obj;
            if (this.i == ao0Var.i && this.m == ao0Var.m && this.n == ao0Var.n && Arrays.equals(this.o, ao0Var.o) && this.p == ao0Var.p && this.q == ao0Var.q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.r;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((Arrays.hashCode(this.o) + ((((((527 + this.i) * 31) + this.m) * 31) + this.n) * 31)) * 31) + this.p) * 31) + this.q;
        this.r = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        int i = this.i;
        if (i == -1) {
            str = "Unset color space";
        } else if (i == 6) {
            str = "BT2020";
        } else if (i != 1) {
            str = i != 2 ? "Undefined color space" : "BT601";
        } else {
            str = "BT709";
        }
        sb.append(str);
        sb.append(", ");
        int i2 = this.m;
        if (i2 == -1) {
            str2 = "Unset color range";
        } else if (i2 != 1) {
            str2 = i2 != 2 ? "Undefined color range" : "Limited range";
        } else {
            str2 = "Full range";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append(a(this.n));
        sb.append(", ");
        sb.append(this.o != null);
        sb.append(", ");
        int i3 = this.p;
        sb.append(i3 != -1 ? oj5.g(i3, "bit Luma") : "NA");
        sb.append(", ");
        int i4 = this.q;
        return oj5.o(sb, i4 != -1 ? oj5.g(i4, "bit Chroma") : "NA", ")");
    }
}
