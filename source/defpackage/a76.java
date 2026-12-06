package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a76 {
    public final d76 a;
    public final d76 b;

    public a76(d76 d76Var, d76 d76Var2) {
        this.a = d76Var;
        this.b = d76Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a76.class != obj.getClass()) {
            return false;
        }
        a76 a76Var = (a76) obj;
        return this.a.equals(a76Var.a) && this.b.equals(a76Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        d76 d76Var = this.a;
        sb.append(d76Var);
        d76 d76Var2 = this.b;
        if (d76Var.equals(d76Var2)) {
            str = VideoStream.RESOLUTION_UNKNOWN;
        } else {
            str = ", " + d76Var2;
        }
        return oj5.o(sb, str, "]");
    }
}
