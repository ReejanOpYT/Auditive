package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 extends ub0 {
    public final byte[] o;

    public vb0(byte[] bArr) {
        bArr.getClass();
        this.o = bArr;
    }

    @Override // defpackage.xb0
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.o, 0, bArr, 0, i);
    }

    @Override // defpackage.xb0
    public final boolean i(xb0 xb0Var) {
        boolean z = xb0Var instanceof vb0;
        byte[] bArr = this.o;
        if (z) {
            return Arrays.equals(bArr, ((vb0) xb0Var).o);
        }
        if (!(xb0Var instanceof qb0)) {
            return xb0Var.i(this);
        }
        int length = bArr.length;
        qb0 qb0Var = (qb0) xb0Var;
        int i = qb0Var.q;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > i) {
            ed0.j(oj5.k("Ran off end of other: 0, ", length, ", ", i));
            return false;
        }
        if (xb0Var instanceof vb0) {
            return xb0.o(0, 0, length, bArr, ((vb0) xb0Var).o);
        }
        return xb0.o(0, qb0Var.p, length, bArr, qb0Var.o);
    }

    @Override // defpackage.xb0
    public final byte j(int i) {
        return this.o[i];
    }

    @Override // defpackage.xb0
    public final boolean k() {
        km6 km6Var = jl7.a;
        byte[] bArr = this.o;
        return km6Var.z(0, bArr, bArr.length);
    }

    @Override // defpackage.xb0
    public final dn0 l() {
        byte[] bArr = this.o;
        return gn0.f(bArr, 0, bArr.length, true);
    }

    @Override // defpackage.xb0
    public final int m(int i, int i2) {
        return i93.b(i, 0, i2, this.o);
    }

    @Override // defpackage.xb0
    public final ub0 p(int i, int i2) {
        byte[] bArr = this.o;
        int iA = xb0.a(0, i2, bArr.length);
        return iA == 0 ? xb0.m : new qb0(0, bArr, iA);
    }

    @Override // defpackage.xb0
    public final String q() {
        return new String(this.o, StandardCharsets.UTF_8);
    }

    @Override // defpackage.xb0
    public final int size() {
        return this.o.length;
    }

    @Override // defpackage.xb0
    public final void t(ln0 ln0Var) {
        byte[] bArr = this.o;
        ln0Var.r(0, bArr, bArr.length);
    }
}
