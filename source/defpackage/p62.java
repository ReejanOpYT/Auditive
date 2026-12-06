package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p62 implements bs7 {
    public final int a;

    public p62(int i) {
        this.a = i;
    }

    @Override // defpackage.bs7
    public final int a(jc1 jc1Var) {
        return this.a;
    }

    @Override // defpackage.bs7
    public final int b(jc1 jc1Var, th3 th3Var) {
        return 0;
    }

    @Override // defpackage.bs7
    public final int c(jc1 jc1Var) {
        return 0;
    }

    @Override // defpackage.bs7
    public final int d(jc1 jc1Var, th3 th3Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p62) && this.a == ((p62) obj).a;
    }

    public final int hashCode() {
        return this.a * 961;
    }

    public final String toString() {
        return gn4.m(this.a, "Insets(left=0, top=", ", right=0, bottom=0)");
    }
}
