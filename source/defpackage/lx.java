package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lx {
    public static final lx d = new kx().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public lx(kx kxVar) {
        this.a = kxVar.a;
        this.b = kxVar.b;
        this.c = kxVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lx.class != obj.getClass()) {
            return false;
        }
        lx lxVar = (lx) obj;
        return this.a == lxVar.a && this.b == lxVar.b && this.c == lxVar.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
