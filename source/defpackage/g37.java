package defpackage;

import android.content.Context;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g37 implements om0, bf8 {
    public c3 a(Context context, jr1 jr1Var) {
        c3 c3Var = new c3();
        c3Var.a = 0;
        c3Var.b = 0;
        c3Var.c = 0;
        int iA = jr1Var.a(context, true);
        c3Var.b = iA;
        if (iA != 0) {
            c3Var.c = 1;
            return c3Var;
        }
        int iB = jr1Var.b(context);
        c3Var.a = iB;
        if (iB != 0) {
            c3Var.c = -1;
        }
        return c3Var;
    }

    @Override // defpackage.om0
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.bf8
    public boolean k(Class cls) {
        return false;
    }

    @Override // defpackage.bf8
    public if8 n(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }
}
