package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ge8 extends he8 {
    public final byte[] n;
    public final int o;
    public final int p;

    public ge8(int i, byte[] bArr, int i2) {
        he8.k(i, i + i2, bArr.length);
        this.n = bArr;
        this.o = i;
        this.p = i2;
    }

    @Override // defpackage.he8
    public final byte a(int i) {
        int i2 = this.p;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.n[this.o + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ph7.e(i, "Index < 0: ", new StringBuilder(String.valueOf(i).length() + 11)));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i2).length());
        sb.append("Index > length: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb.toString());
    }

    @Override // defpackage.he8
    public final byte b(int i) {
        return this.n[this.o + i];
    }

    @Override // defpackage.he8
    public final int d() {
        return this.p;
    }

    @Override // defpackage.he8
    public final he8 f(int i, int i2) {
        int iK = he8.k(i, i2, this.p);
        return iK == 0 ? he8.m : new ge8(this.o + i, this.n, iK);
    }

    @Override // defpackage.he8
    public final void g(je8 je8Var) {
        je8Var.S(this.o, this.n, this.p);
    }

    @Override // defpackage.he8
    public final boolean i(he8 he8Var) {
        boolean z = he8Var instanceof ie8;
        if (!z && !(he8Var instanceof ge8)) {
            return he8Var.i(this);
        }
        int iD = he8Var.d();
        int i = this.p;
        if (i > iD) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i > he8Var.d()) {
            int iD2 = he8Var.d();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iD2).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(iD2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.n;
        int i2 = this.o;
        if (z) {
            return he8.l(i2, 0, i, bArr, ((ie8) he8Var).n);
        }
        if (!(he8Var instanceof ge8)) {
            return he8Var.f(0, i).equals(f(i2, i + i2));
        }
        ge8 ge8Var = (ge8) he8Var;
        return he8.l(i2, ge8Var.o, i, bArr, ge8Var.n);
    }

    @Override // defpackage.he8
    public final int j(int i, int i2) {
        Charset charset = ve8.a;
        int i3 = this.o;
        for (int i4 = i3; i4 < i3 + i2; i4++) {
            i = (i * 31) + this.n[i4];
        }
        return i;
    }
}
