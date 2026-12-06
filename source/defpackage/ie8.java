package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ie8 extends he8 {
    public final byte[] n;

    public ie8(byte[] bArr) {
        bArr.getClass();
        this.n = bArr;
    }

    @Override // defpackage.he8
    public final byte a(int i) {
        return this.n[i];
    }

    @Override // defpackage.he8
    public final byte b(int i) {
        return this.n[i];
    }

    @Override // defpackage.he8
    public final int d() {
        return this.n.length;
    }

    @Override // defpackage.he8
    public final he8 f(int i, int i2) {
        byte[] bArr = this.n;
        int iK = he8.k(0, i2, bArr.length);
        return iK == 0 ? he8.m : new ge8(0, bArr, iK);
    }

    @Override // defpackage.he8
    public final void g(je8 je8Var) {
        byte[] bArr = this.n;
        je8Var.S(0, bArr, bArr.length);
    }

    @Override // defpackage.he8
    public final boolean i(he8 he8Var) {
        boolean z = he8Var instanceof ie8;
        byte[] bArr = this.n;
        if (z) {
            return Arrays.equals(bArr, ((ie8) he8Var).n);
        }
        boolean z2 = he8Var instanceof ge8;
        if (!z2) {
            return he8Var.i(this);
        }
        ge8 ge8Var = (ge8) he8Var;
        int i = ge8Var.p;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            if (z) {
                return he8.l(0, 0, length, bArr, ((ie8) he8Var).n);
            }
            if (!z2) {
                return he8Var.f(0, length).equals(f(0, length));
            }
            return he8.l(0, ge8Var.o, length, bArr, ge8Var.n);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // defpackage.he8
    public final int j(int i, int i2) {
        Charset charset = ve8.a;
        for (int i3 = 0; i3 < i2; i3++) {
            i = (i * 31) + this.n[i3];
        }
        return i;
    }
}
