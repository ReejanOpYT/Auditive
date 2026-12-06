package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yb0 implements Comparable {
    public static final yb0 n = new yb0(new byte[0]);
    public static final char[] o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final byte[] i;
    public int m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yb0(int i, byte[] bArr, int i2) {
        this(qr.R(i, bArr, i2));
        bArr.getClass();
    }

    public final byte a(int i) {
        byte[] bArr = this.i;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        ed0.k(oj5.n(gn4.s(i, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yb0 yb0Var = (yb0) obj;
        yb0Var.getClass();
        byte[] bArr = yb0Var.i;
        if (yb0Var == this) {
            return 0;
        }
        byte[] bArr2 = this.i;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            int iX = ua3.x(bArr2[i] & 255, bArr[i] & 255);
            if (iX != 0) {
                return iX;
            }
        }
        return ua3.x(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || yb0.class != obj.getClass()) {
            return false;
        }
        yb0 yb0Var = (yb0) obj;
        byte[] bArr = yb0Var.i;
        int length = bArr.length;
        byte[] bArr2 = this.i;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = yb0Var.m;
        if (i2 == 0 || (i = this.m) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.m;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.i);
        this.m = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.i;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = o;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public yb0(byte[] bArr) {
        this.i = bArr;
    }
}
