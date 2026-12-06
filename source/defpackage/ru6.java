package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ru6 implements u31 {
    public final u31 i;
    public long m;
    public Uri n;

    public ru6(u31 u31Var) {
        u31Var.getClass();
        this.i = u31Var;
        this.n = Uri.EMPTY;
        Map map = Collections.EMPTY_MAP;
    }

    @Override // defpackage.u31
    public final void close() {
        this.i.close();
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) {
        this.n = y31Var.a;
        Map map = Collections.EMPTY_MAP;
        u31 u31Var = this.i;
        long jF = u31Var.f(y31Var);
        Uri uriU = u31Var.u();
        uriU.getClass();
        this.n = uriU;
        u31Var.n();
        return jF;
    }

    @Override // defpackage.u31
    public final Map n() {
        return this.i.n();
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.i.read(bArr, i, i2);
        if (i3 != -1) {
            this.m += (long) i3;
        }
        return i3;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.i.u();
    }

    @Override // defpackage.u31
    public final void w(n61 n61Var) {
        n61Var.getClass();
        this.i.w(n61Var);
    }
}
