package defpackage;

import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mx2 {
    public final qi0 a;
    public int b;
    public int c;
    public zp2 d;

    public mx2(qi0 qi0Var) {
        qi0Var.getClass();
        this.a = qi0Var;
        this.d = (zp2) px2.b.o();
    }

    public final pi0 a(String str) {
        if (this.b == 0) {
            return null;
        }
        long[] jArr = bj0.a;
        int iAbs = Math.abs(bj0.b(str, 0, str.length()));
        int i = this.c;
        while (true) {
            int i2 = iAbs % i;
            int i3 = i2 * 6;
            if (this.d.a(i3) == -1) {
                return null;
            }
            if (b(str, i3)) {
                return f(i3);
            }
            iAbs = i2 + 1;
            i = this.c;
        }
    }

    public final boolean b(CharSequence charSequence, int i) {
        return bj0.a(this.a, this.d.a(i + 1), this.d.a(i + 2), charSequence);
    }

    public final pi0 c(int i) {
        return (pi0) this.a.subSequence(this.d.a(i + 1), this.d.a(i + 2));
    }

    public final void d(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.b;
        double d = i6;
        int i7 = this.c;
        if (d >= ((double) i7) * 0.75d) {
            zp2 zp2Var = this.d;
            this.b = 0;
            this.c = (i7 * 2) | Token.CASE;
            zp2 zp2Var2 = (zp2) px2.b.o();
            int size = (zp2Var.a.size() * 2) | 1;
            for (int i8 = 0; i8 < size; i8++) {
                zp2Var2.a.add(px2.a.o());
            }
            this.d = zp2Var2;
            ga6 ga6VarB = ad1.B((gg2) zp2Var.b().b);
            while (ga6VarB.hasNext()) {
                int iIntValue = ((Number) ga6VarB.next()).intValue();
                d(zp2Var.a(iIntValue + 1), zp2Var.a(iIntValue + 2), zp2Var.a(iIntValue + 3), zp2Var.a(iIntValue + 4));
            }
            px2.b.U(zp2Var);
            if (i6 != this.b) {
                ed0.j("Failed requirement.");
                return;
            }
        }
        qi0 qi0Var = this.a;
        int iAbs = Math.abs(bj0.b(qi0Var, i, i2));
        CharSequence charSequenceSubSequence = qi0Var.subSequence(i, i2);
        int i9 = iAbs % this.c;
        int i10 = -1;
        while (true) {
            i5 = i9 * 6;
            if (this.d.a(i5) == -1) {
                break;
            }
            if (b(charSequenceSubSequence, i5)) {
                i10 = i9;
            }
            i9 = (i9 + 1) % this.c;
        }
        this.d.c(i5, iAbs);
        this.d.c(i5 + 1, i);
        this.d.c(i5 + 2, i2);
        this.d.c(i5 + 3, i3);
        this.d.c(i5 + 4, i4);
        this.d.c(i5 + 5, -1);
        if (i10 != -1) {
            this.d.c((i10 * 6) + 5, i9);
        }
        this.b++;
    }

    public final void e() {
        this.b = 0;
        this.c = 0;
        nx2 nx2Var = px2.b;
        nx2Var.U(this.d);
        this.d = (zp2) nx2Var.o();
    }

    public final pi0 f(int i) {
        return (pi0) this.a.subSequence(this.d.a(i + 3), this.d.a(i + 4));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ox2 ox2Var = px2.a;
        ga6 ga6VarB = ad1.B((gg2) this.d.b().b);
        while (ga6VarB.hasNext()) {
            int iIntValue = ((Number) ga6VarB.next()).intValue();
            sb.append((CharSequence) VideoStream.RESOLUTION_UNKNOWN);
            sb.append((CharSequence) c(iIntValue));
            sb.append((CharSequence) " => ");
            sb.append((CharSequence) f(iIntValue));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
