package defpackage;

import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i76 {
    public final byte[] a;
    public int b;
    public int c;
    public bt5 d;
    public boolean e;
    public i76 f;
    public i76 g;

    public i76() {
        this.a = new byte[SharedConstants.DefaultBufferSize];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i) {
        return this.a[this.b + i];
    }

    public final i76 d() {
        i76 i76Var = this.f;
        i76 i76Var2 = this.g;
        if (i76Var2 != null) {
            i76Var2.getClass();
            i76Var2.f = this.f;
        }
        i76 i76Var3 = this.f;
        if (i76Var3 != null) {
            i76Var3.getClass();
            i76Var3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return i76Var;
    }

    public final void e(i76 i76Var) {
        i76Var.getClass();
        i76Var.g = this;
        i76Var.f = this.f;
        i76 i76Var2 = this.f;
        if (i76Var2 != null) {
            i76Var2.g = i76Var;
        }
        this.f = i76Var;
    }

    public final i76 f() {
        bt5 bt5Var = this.d;
        if (bt5Var == null) {
            i76 i76Var = t76.a;
            bt5Var = new bt5();
            this.d = bt5Var;
        }
        int i = this.b;
        int i2 = this.c;
        bt5.b.incrementAndGet(bt5Var);
        return new i76(this.a, i, i2, bt5Var);
    }

    public final void g(i76 i76Var, int i) {
        i76Var.getClass();
        if (!i76Var.e) {
            ed0.l("only owner can write");
            return;
        }
        int i2 = i76Var.c;
        if (i2 + i > 8192) {
            bt5 bt5Var = i76Var.d;
            if (bt5Var != null && bt5Var.a > 0) {
                cr4.m();
                return;
            }
            int i3 = i76Var.c;
            int i4 = i76Var.b;
            if ((i3 + i) - i4 > 8192) {
                cr4.m();
                return;
            }
            byte[] bArr = i76Var.a;
            qr.Q(bArr, bArr, 0, i4, i3, 2);
            i2 = i76Var.c - i76Var.b;
            i76Var.c = i2;
            i76Var.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = i76Var.a;
        int i5 = this.b;
        qr.K(i2, i5, i5 + i, bArr2, bArr3);
        i76Var.c += i;
        this.b += i;
    }

    public i76(byte[] bArr, int i, int i2, bt5 bt5Var) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = bt5Var;
        this.e = false;
    }
}
