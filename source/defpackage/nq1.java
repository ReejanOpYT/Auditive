package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nq1 implements fa6, oq1 {
    public final /* synthetic */ byte a;
    public final fa6 b;
    public final int c;

    public nq1(fa6 fa6Var, int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = fa6Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                lo0.k(i, 46, "count must be non-negative, but was ");
                throw null;
            default:
                fa6Var.getClass();
                this.b = fa6Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                lo0.k(i, 46, "count must be non-negative, but was ");
                throw null;
        }
    }

    @Override // defpackage.oq1
    public final fa6 a(int i) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        int i2 = this.c;
        switch (b) {
            case 0:
                int i3 = i2 + i;
                return i3 < 0 ? new nq1(this, i, (byte) 1) : new ow6(fa6Var, i2, i3);
            default:
                return i >= i2 ? this : new nq1(fa6Var, i, (byte) 1);
        }
    }

    @Override // defpackage.oq1
    public final fa6 b(int i) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        int i2 = this.c;
        switch (b) {
            case 0:
                int i3 = i2 + i;
                return i3 < 0 ? new nq1(this, i, (byte) 0) : new nq1(fa6Var, i3, (byte) 0);
            default:
                return i >= i2 ? vt1.a : new ow6(fa6Var, i, i2);
        }
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new mq1(this);
            default:
                return new mq1(this, (byte) 0);
        }
    }
}
