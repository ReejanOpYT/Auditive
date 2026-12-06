package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bt6 implements l62 {
    public final float a;
    public final float b;
    public final Object c;

    public bt6(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.il
    public final xm7 a(fh7 fh7Var) {
        Object obj = this.c;
        return new dx6(this.a, this.b, obj == null ? null : (ol) fh7Var.a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bt6) {
            bt6 bt6Var = (bt6) obj;
            if (bt6Var.a == this.a && bt6Var.b == this.b && ua3.m(bt6Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + g21.b(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ bt6(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
