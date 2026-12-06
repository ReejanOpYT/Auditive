package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u84 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public u84(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final u84 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new u84(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u84)) {
            return false;
        }
        u84 u84Var = (u84) obj;
        return this.a.equals(u84Var.a) && this.b == u84Var.b && this.c == u84Var.c && this.d == u84Var.d && this.e == u84Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public u84(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public u84(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public u84(Object obj) {
        this(-1L, obj);
    }
}
