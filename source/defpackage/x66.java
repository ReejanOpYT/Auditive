package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x66 implements tg7 {
    public final w66 a;
    public final y35 b = new y35(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public x66(w66 w66Var) {
        this.a = w66Var;
    }

    @Override // defpackage.tg7
    public final void a(int i, y35 y35Var) {
        int iU;
        boolean z = (i & 1) != 0;
        if (z) {
            iU = y35Var.b + y35Var.u();
        } else {
            iU = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            y35Var.F(iU);
            this.d = 0;
        }
        while (y35Var.a() > 0) {
            int i2 = this.d;
            y35 y35Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iU2 = y35Var.u();
                    y35Var.F(y35Var.b - 1);
                    if (iU2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(y35Var.a(), 3 - this.d);
                y35Var.e(this.d, y35Var2.a, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    y35Var2.F(0);
                    y35Var2.E(3);
                    y35Var2.G(1);
                    int iU3 = y35Var2.u();
                    int iU4 = y35Var2.u();
                    this.e = (iU3 & Token.CASE) != 0;
                    int i4 = (((iU3 & 15) << 8) | iU4) + 3;
                    this.c = i4;
                    byte[] bArr = y35Var2.a;
                    if (bArr.length < i4) {
                        y35Var2.b(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(y35Var.a(), this.c - this.d);
                y35Var.e(this.d, y35Var2.a, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        y35Var2.E(i6);
                    } else {
                        if (nl7.m(0, i6, -1, y35Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        y35Var2.E(this.c - 4);
                    }
                    y35Var2.F(0);
                    this.a.a(y35Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.tg7
    public final void b(ga7 ga7Var, l02 l02Var, sg7 sg7Var) {
        this.a.b(ga7Var, l02Var, sg7Var);
        this.f = true;
    }

    @Override // defpackage.tg7
    public final void c() {
        this.f = true;
    }
}
