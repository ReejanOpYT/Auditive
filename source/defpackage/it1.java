package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class it1 implements t23 {
    public final boolean i;

    public it1(boolean z) {
        this.i = z;
    }

    @Override // defpackage.t23
    public final mt4 b() {
        return null;
    }

    @Override // defpackage.t23
    public final boolean c() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.i ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
