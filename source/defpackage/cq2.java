package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 implements j02 {
    public final /* synthetic */ byte a;
    public final y35 b;
    public final rm6 c;

    public cq2(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new y35(4);
                this.c = new rm6(-1, -1, "image/webp");
                break;
            default:
                this.b = new y35(4);
                this.c = new rm6(-1, -1, "image/heif");
                break;
        }
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // defpackage.j02
    public final void a() {
        byte b = this.a;
    }

    @Override // defpackage.j02
    public final int d(k02 k02Var, y62 y62Var) {
        byte b = this.a;
        rm6 rm6Var = this.c;
        switch (b) {
            case 0:
                break;
        }
        return rm6Var.d(k02Var, y62Var);
    }

    @Override // defpackage.j02
    public final boolean f(k02 k02Var) throws EOFException, InterruptedIOException {
        byte b = this.a;
        y35 y35Var = this.b;
        switch (b) {
            case 0:
                l71 l71Var = (l71) k02Var;
                l71Var.t(4, false);
                y35Var.C(4);
                l71Var.g(y35Var.a, 0, 4, false);
                if (y35Var.v() == 1718909296) {
                    y35Var.C(4);
                    l71Var.g(y35Var.a, 0, 4, false);
                    if (y35Var.v() == 1751476579) {
                        return true;
                    }
                }
                return false;
            default:
                y35Var.C(4);
                l71 l71Var2 = (l71) k02Var;
                l71Var2.g(y35Var.a, 0, 4, false);
                if (y35Var.v() == 1380533830) {
                    l71Var2.t(4, false);
                    y35Var.C(4);
                    l71Var2.g(y35Var.a, 0, 4, false);
                    if (y35Var.v() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.j02
    public final void g(long j, long j2) {
        byte b = this.a;
        rm6 rm6Var = this.c;
        switch (b) {
            case 0:
                rm6Var.g(j, j2);
                break;
            default:
                rm6Var.g(j, j2);
                break;
        }
    }

    @Override // defpackage.j02
    public final void j(l02 l02Var) {
        byte b = this.a;
        rm6 rm6Var = this.c;
        switch (b) {
            case 0:
                rm6Var.j(l02Var);
                break;
            default:
                rm6Var.j(l02Var);
                break;
        }
    }
}
