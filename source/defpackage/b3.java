package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b3 implements j02 {
    public final a3 a = new a3(null, (byte) 1);
    public final y35 b = new y35(16384);
    public boolean c;

    @Override // defpackage.j02
    public final void a() {
    }

    @Override // defpackage.j02
    public final int d(k02 k02Var, y62 y62Var) {
        y35 y35Var = this.b;
        int i = k02Var.read(y35Var.a, 0, 16384);
        if (i == -1) {
            return -1;
        }
        y35Var.F(0);
        y35Var.E(i);
        boolean z = this.c;
        a3 a3Var = this.a;
        if (!z) {
            a3Var.e(4, 0L);
            this.c = true;
        }
        a3Var.a(y35Var);
        return 0;
    }

    @Override // defpackage.j02
    public final boolean f(k02 k02Var) throws EOFException, InterruptedIOException {
        l71 l71Var;
        int i;
        y35 y35Var = new y35(10);
        int i2 = 0;
        while (true) {
            l71Var = (l71) k02Var;
            l71Var.g(y35Var.a, 0, 10, false);
            y35Var.F(0);
            if (y35Var.w() != 4801587) {
                break;
            }
            y35Var.G(3);
            int iT = y35Var.t();
            i2 += iT + 10;
            l71Var.t(iT, false);
        }
        l71Var.q = 0;
        l71Var.t(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            l71Var.g(y35Var.a, 0, 7, false);
            y35Var.F(0);
            int iZ = y35Var.z();
            if (iZ == 44096 || iZ == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = y35Var.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iZ == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    break;
                }
                l71Var.t(i - 7, false);
            } else {
                l71Var.q = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                l71Var.t(i4, false);
                i3 = 0;
            }
        }
        return false;
    }

    @Override // defpackage.j02
    public final void g(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // defpackage.j02
    public final void j(l02 l02Var) {
        this.a.f(l02Var, new sg7(0, 1));
        l02Var.v();
        l02Var.H(new v00(-9223372036854775807L));
    }
}
