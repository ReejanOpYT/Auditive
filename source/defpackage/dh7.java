package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dh7 implements uq1 {
    public final int a;
    public final int b;
    public final mr1 c;

    public dh7(int i, int i2, mr1 mr1Var) {
        this.a = i;
        this.b = i2;
        this.c = mr1Var;
    }

    @Override // defpackage.il
    public final xm7 a(fh7 fh7Var) {
        return new yv4(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dh7) {
            dh7 dh7Var = (dh7) obj;
            if (dh7Var.a == this.a && dh7Var.b == this.b && ua3.m(dh7Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.uq1, defpackage.il
    public final zm7 a(fh7 fh7Var) {
        return new yv4(this.a, this.b, this.c);
    }
}
