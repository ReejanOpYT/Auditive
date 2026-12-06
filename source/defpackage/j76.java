package defpackage;

import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j76 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public j76 f;
    public j76 g;

    public j76(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final j76 a() {
        j76 j76Var = this.f;
        if (j76Var == this) {
            j76Var = null;
        }
        j76 j76Var2 = this.g;
        j76Var2.getClass();
        j76Var2.f = this.f;
        j76 j76Var3 = this.f;
        j76Var3.getClass();
        j76Var3.g = this.g;
        this.f = null;
        this.g = null;
        return j76Var;
    }

    public final void b(j76 j76Var) {
        j76Var.getClass();
        j76Var.g = this;
        j76Var.f = this.f;
        j76 j76Var2 = this.f;
        j76Var2.getClass();
        j76Var2.g = j76Var;
        this.f = j76Var;
    }

    public final j76 c() {
        this.d = true;
        return new j76(this.a, this.b, this.c, true);
    }

    public final void d(j76 j76Var, int i) {
        j76Var.getClass();
        if (!j76Var.e) {
            ed0.l("only owner can write");
            return;
        }
        int i2 = j76Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (j76Var.d) {
                cr4.m();
                return;
            }
            int i4 = j76Var.b;
            if (i3 - i4 > 8192) {
                cr4.m();
                return;
            }
            byte[] bArr = j76Var.a;
            qr.Q(bArr, bArr, 0, i4, i2, 2);
            i2 = j76Var.c - j76Var.b;
            j76Var.c = i2;
            j76Var.b = 0;
        }
        byte[] bArr2 = j76Var.a;
        int i5 = this.b;
        qr.K(i2, i5, i5 + i, this.a, bArr2);
        j76Var.c += i;
        this.b += i;
    }

    public j76() {
        this.a = new byte[SharedConstants.DefaultBufferSize];
        this.e = true;
        this.d = false;
    }
}
