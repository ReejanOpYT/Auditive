package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class da3 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public da3(int i, boolean z, boolean z2, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
    }

    public final boolean a() {
        return this.a == 0 && this.b && this.d > 0 && this.f >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da3)) {
            return false;
        }
        da3 da3Var = (da3) obj;
        return this.a == da3Var.a && this.b == da3Var.b && this.c == da3Var.c && this.d == da3Var.d && this.e == da3Var.e && this.f == da3Var.f && this.g == da3Var.g && this.h == da3Var.h && this.i == da3Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + g21.c(this.h, g21.c(this.g, g21.c(this.f, g21.c(this.e, g21.c(this.d, gn4.e(gn4.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Probe(status=");
        sb.append(this.a);
        sb.append(", exclusive=");
        sb.append(this.b);
        sb.append(", mmap=");
        sb.append(this.c);
        sb.append(", sampleRateHz=");
        sb.append(this.d);
        sb.append(", channelCount=");
        gn4.A(sb, this.e, ", encoding=", this.f, ", deviceId=");
        gn4.A(sb, this.g, ", framesPerBurst=", this.h, ", bufferCapacityFrames=");
        return gn4.n(this.i, ")", sb);
    }
}
