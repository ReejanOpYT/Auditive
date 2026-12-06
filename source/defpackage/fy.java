package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fy {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;
    public final byte[] f;
    public final long g;
    public final int h;
    public final int i;

    public fy(long j, int i, long j2, int i2, int i3, byte[] bArr, long j3, int i4, int i5) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.e = i3;
        this.f = bArr;
        this.g = j3;
        this.h = i4;
        this.i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy)) {
            return false;
        }
        fy fyVar = (fy) obj;
        return this.a == fyVar.a && this.b == fyVar.b && this.c == fyVar.c && this.d == fyVar.d && this.e == fyVar.e && this.f.equals(fyVar.f) && this.g == fyVar.g && this.h == fyVar.h && this.i == fyVar.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + g21.c(this.h, gn4.c((Arrays.hashCode(this.f) + g21.c(this.e, g21.c(this.d, gn4.c(g21.c(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31)) * 31, 31, this.g), 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.f);
        StringBuilder sb = new StringBuilder("OggPageRef(offset=");
        sb.append(this.a);
        sb.append(", headerType=");
        sb.append(this.b);
        oj5.A(sb, ", granulePosition=", this.c, ", serialNumber=");
        gn4.A(sb, this.d, ", sequenceNumber=", this.e, ", lacing=");
        sb.append(string);
        sb.append(", dataStart=");
        sb.append(this.g);
        sb.append(", dataLength=");
        sb.append(this.h);
        sb.append(", totalLength=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
