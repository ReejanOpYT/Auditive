package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gy {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final byte[] f;

    public gy(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy)) {
            return false;
        }
        gy gyVar = (gy) obj;
        return this.a == gyVar.a && this.b == gyVar.b && this.c == gyVar.c && this.d == gyVar.d && this.e == gyVar.e && this.f.equals(gyVar.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + g21.c(this.e, g21.c(this.d, g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.f);
        StringBuilder sbR = g21.r(this.a, this.b, "OpusTagsLocation(startPage=", ", endPage=", ", endSegment=");
        gn4.A(sbR, this.c, ", serialNumber=", this.d, ", sequenceNumber=");
        sbR.append(this.e);
        sbR.append(", packet=");
        sbR.append(string);
        sbR.append(")");
        return sbR.toString();
    }
}
