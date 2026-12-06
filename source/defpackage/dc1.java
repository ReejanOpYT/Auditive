package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dc1 implements zr1 {
    public final int a;
    public final int b;

    public dc1(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        d43.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.zr1
    public final void a(bs1 bs1Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = bs1Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(bs1Var.b((i4 - i3) + (-1))) && Character.isLowSurrogate(bs1Var.b(bs1Var.b - i3))) ? i + 2 : i3;
        }
        int iE = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iE + 1;
            int i7 = bs1Var.c;
            xo xoVar = (xo) bs1Var.f;
            if (i7 + i6 >= xoVar.e()) {
                iE = xoVar.e() - bs1Var.c;
                break;
            }
            iE = (Character.isHighSurrogate(bs1Var.b((bs1Var.c + i6) + (-1))) && Character.isLowSurrogate(bs1Var.b(bs1Var.c + i6))) ? iE + 2 : i6;
        }
        int i8 = bs1Var.c;
        bs1Var.a(i8, iE + i8);
        int i9 = bs1Var.b;
        bs1Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc1)) {
            return false;
        }
        dc1 dc1Var = (dc1) obj;
        return this.a == dc1Var.a && this.b == dc1Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return gn4.k(this.a, this.b, "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", ", lengthAfterCursor=", ")");
    }
}
