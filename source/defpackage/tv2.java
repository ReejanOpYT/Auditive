package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tv2 extends k27 {
    public final /* synthetic */ byte e = 1;
    public final /* synthetic */ vv2 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv2(String str, vv2 vv2Var, int i, List list, boolean z) {
        super(str, true);
        this.f = vv2Var;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.k27
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.v.getClass();
                try {
                    this.f.H.w(this.g, 9);
                    synchronized (this.f) {
                        this.f.J.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.v.getClass();
                try {
                    this.f.H.w(this.g, 9);
                    synchronized (this.f) {
                        this.f.J.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv2(String str, vv2 vv2Var, int i, List list) {
        super(str, true);
        this.f = vv2Var;
        this.g = i;
        this.h = list;
    }
}
