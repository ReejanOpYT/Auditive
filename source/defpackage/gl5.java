package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gl5 {
    public static final gl5 d = new gl5(0.0f, new wm0(0.0f, 0.0f), 0);
    public final float a;
    public final wm0 b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public gl5(float f, wm0 wm0Var, int i) {
        this.a = f;
        this.b = wm0Var;
        this.c = i;
        if (Float.isNaN(f)) {
            ed0.j("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl5)) {
            return false;
        }
        gl5 gl5Var = (gl5) obj;
        return this.a == gl5Var.a && ua3.m(this.b, gl5Var.b) && this.c == gl5Var.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return gn4.n(this.c, ")", sb);
    }
}
