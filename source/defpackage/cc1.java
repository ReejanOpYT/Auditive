package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cc1 implements zr1 {
    public final int a;
    public final int b;

    public cc1(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        d43.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.zr1
    public final void a(bs1 bs1Var) {
        int i = bs1Var.c;
        xo xoVar = (xo) bs1Var.f;
        int i2 = this.b;
        int iE = i + i2;
        if (((i ^ iE) & (i2 ^ iE)) < 0) {
            iE = xoVar.e();
        }
        bs1Var.a(bs1Var.c, Math.min(iE, xoVar.e()));
        int i3 = bs1Var.b;
        int i4 = this.a;
        int i5 = i3 - i4;
        if (((i4 ^ i3) & (i3 ^ i5)) < 0) {
            i5 = 0;
        }
        bs1Var.a(Math.max(0, i5), bs1Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc1)) {
            return false;
        }
        cc1 cc1Var = (cc1) obj;
        return this.a == cc1Var.a && this.b == cc1Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return gn4.k(this.a, this.b, "DeleteSurroundingTextCommand(lengthBeforeCursor=", ", lengthAfterCursor=", ")");
    }
}
