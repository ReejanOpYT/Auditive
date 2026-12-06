package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ca3 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public ca3(int i, int i2, int i3, boolean z, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca3)) {
            return false;
        }
        ca3 ca3Var = (ca3) obj;
        return this.a == ca3Var.a && this.b == ca3Var.b && this.c == ca3Var.c && this.d == ca3Var.d && this.e == ca3Var.e && this.f == ca3Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + g21.c(this.e, g21.c(this.d, g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "Info(sampleRateHz=", ", channelCount=", ", encoding=");
        gn4.A(sbR, this.c, ", deviceId=", this.d, ", deviceBufferFrames=");
        sbR.append(this.e);
        sbR.append(", mmap=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
