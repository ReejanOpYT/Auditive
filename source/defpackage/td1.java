package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class td1 {
    public final boolean a;
    public final boolean b;
    public final y66 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final byte g;

    public td1(int i, y66 y66Var, boolean z, boolean z2) {
        y66Var = (i & 4) != 0 ? y66.i : y66Var;
        this.a = true;
        this.b = true;
        this.c = y66Var;
        this.d = z;
        this.e = z2;
        this.f = VideoStream.RESOLUTION_UNKNOWN;
        this.g = (byte) 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td1)) {
            return false;
        }
        td1 td1Var = (td1) obj;
        return this.a == td1Var.a && this.b == td1Var.b && this.c == td1Var.c && this.d == td1Var.d && this.e == td1Var.e && this.g == td1Var.g;
    }

    public final int hashCode() {
        return (gn4.e(gn4.e((this.c.hashCode() + gn4.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 31;
    }

    public td1() {
        this(224, y66.i, true, true);
    }
}
