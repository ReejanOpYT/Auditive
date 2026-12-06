package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ce2 {
    public final ae7 a;
    public be7 d;
    public l91 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean l;
    public final od7 b = new od7();
    public final y35 c = new y35();
    public final y35 j = new y35(1);
    public final y35 k = new y35();

    public ce2(ae7 ae7Var, be7 be7Var, l91 l91Var) {
        this.a = ae7Var;
        this.d = be7Var;
        this.e = l91Var;
        this.d = be7Var;
        this.e = l91Var;
        ae7Var.d(be7Var.a.f);
        d();
    }

    public final nd7 a() {
        if (!this.l) {
            return null;
        }
        od7 od7Var = this.b;
        l91 l91Var = od7Var.a;
        int i = nl7.a;
        int i2 = l91Var.a;
        nd7 nd7Var = od7Var.m;
        if (nd7Var == null) {
            nd7Var = this.d.a.k[i2];
        }
        if (nd7Var == null || !nd7Var.a) {
            return null;
        }
        return nd7Var;
    }

    public final boolean b() {
        this.f++;
        if (!this.l) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int c(int i, int i2) {
        y35 y35Var;
        nd7 nd7VarA = a();
        if (nd7VarA == null) {
            return 0;
        }
        int length = nd7VarA.d;
        od7 od7Var = this.b;
        if (length != 0) {
            y35Var = od7Var.n;
        } else {
            byte[] bArr = nd7VarA.e;
            int i3 = nl7.a;
            int length2 = bArr.length;
            y35 y35Var2 = this.k;
            y35Var2.D(length2, bArr);
            length = bArr.length;
            y35Var = y35Var2;
        }
        boolean z = od7Var.k && od7Var.l[this.f];
        boolean z2 = z || i2 != 0;
        y35 y35Var3 = this.j;
        y35Var3.a[0] = (byte) ((z2 ? Token.CASE : 0) | length);
        y35Var3.F(0);
        ae7 ae7Var = this.a;
        ae7Var.b(y35Var3, 1, 1);
        ae7Var.b(y35Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        y35 y35Var4 = this.c;
        if (!z) {
            y35Var4.C(8);
            byte[] bArr2 = y35Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            ae7Var.b(y35Var4, 8, 1);
            return length + 9;
        }
        y35 y35Var5 = od7Var.n;
        int iZ = y35Var5.z();
        y35Var5.G(-2);
        int i4 = (iZ * 6) + 2;
        if (i2 != 0) {
            y35Var4.C(i4);
            byte[] bArr3 = y35Var4.a;
            y35Var5.e(0, bArr3, i4);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & 255);
            bArr3[3] = (byte) (i5 & 255);
        } else {
            y35Var4 = y35Var5;
        }
        ae7Var.b(y35Var4, i4, 1);
        return length + 1 + i4;
    }

    public final void d() {
        od7 od7Var = this.b;
        od7Var.d = 0;
        od7Var.p = 0L;
        od7Var.q = false;
        od7Var.k = false;
        od7Var.o = false;
        od7Var.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.l = false;
    }
}
