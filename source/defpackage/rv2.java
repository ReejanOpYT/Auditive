package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rv2 extends k27 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ vv2 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rv2(String str, vv2 vv2Var, int i, int i2, byte b) {
        super(str, true);
        this.e = b;
        this.f = vv2Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.k27
    public final long a() {
        switch (this.e) {
            case 0:
                vv2 vv2Var = this.f;
                try {
                    vv2Var.H.r(this.g, this.h, true);
                    break;
                } catch (IOException e) {
                    vv2Var.c(2, 2, e);
                }
                return -1L;
            case 1:
                qy2 qy2Var = this.f.v;
                int i = this.h;
                qy2Var.getClass();
                if (i == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.J.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                vv2 vv2Var2 = this.f;
                try {
                    int i2 = this.g;
                    int i3 = this.h;
                    if (i3 == 0) {
                        throw null;
                    }
                    vv2Var2.H.w(i2, i3);
                    return -1L;
                } catch (IOException e2) {
                    vv2Var2.c(2, 2, e2);
                }
                break;
        }
    }
}
