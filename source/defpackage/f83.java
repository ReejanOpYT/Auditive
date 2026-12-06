package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f83 extends d83 {
    public static final f83 o = new f83(1, 0, 1);

    public final boolean a(int i) {
        return this.i <= i && i <= this.m;
    }

    @Override // defpackage.d83
    public final boolean equals(Object obj) {
        if (!(obj instanceof f83)) {
            return false;
        }
        if (isEmpty() && ((f83) obj).isEmpty()) {
            return true;
        }
        f83 f83Var = (f83) obj;
        return this.i == f83Var.i && this.m == f83Var.m;
    }

    @Override // defpackage.d83
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.i * 31) + this.m;
    }

    @Override // defpackage.d83
    public final boolean isEmpty() {
        return this.i > this.m;
    }

    @Override // defpackage.d83
    public final String toString() {
        return this.i + ".." + this.m;
    }
}
