package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zi7 implements bs7 {
    public final bs7 a;
    public final bs7 b;

    public zi7(bs7 bs7Var, bs7 bs7Var2) {
        this.a = bs7Var;
        this.b = bs7Var2;
    }

    @Override // defpackage.bs7
    public final int a(jc1 jc1Var) {
        return Math.max(this.a.a(jc1Var), this.b.a(jc1Var));
    }

    @Override // defpackage.bs7
    public final int b(jc1 jc1Var, th3 th3Var) {
        return Math.max(this.a.b(jc1Var, th3Var), this.b.b(jc1Var, th3Var));
    }

    @Override // defpackage.bs7
    public final int c(jc1 jc1Var) {
        return Math.max(this.a.c(jc1Var), this.b.c(jc1Var));
    }

    @Override // defpackage.bs7
    public final int d(jc1 jc1Var, th3 th3Var) {
        return Math.max(this.a.d(jc1Var, th3Var), this.b.d(jc1Var, th3Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi7)) {
            return false;
        }
        zi7 zi7Var = (zi7) obj;
        return ua3.m(zi7Var.a, this.a) && ua3.m(zi7Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
