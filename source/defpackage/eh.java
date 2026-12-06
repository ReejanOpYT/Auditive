package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eh implements uz0 {
    public final View i;
    public final h67 m;
    public final uz0 n;
    public final AtomicReference o = new AtomicReference(null);

    public eh(View view, h67 h67Var, uz0 uz0Var) {
        this.i = view;
        this.m = h67Var;
        this.n = uz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(im3 im3Var, dy0 dy0Var) {
        dh dhVar;
        if (dy0Var instanceof dh) {
            dhVar = (dh) dy0Var;
            int i = dhVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhVar.n = i - Integer.MIN_VALUE;
            } else {
                dhVar = new dh(this, dy0Var);
            }
        } else {
            dhVar = new dh(this, dy0Var);
        }
        Object obj = dhVar.i;
        int i2 = dhVar.n;
        if (i2 == 0) {
            mt.R(obj);
            byte b = 4;
            r rVar = new r(im3Var, this, b);
            cy0 cy0Var = null;
            s sVar = new s(this, cy0Var, b);
            dhVar.n = 1;
            if (oe.q(new o9((Object) rVar, (Object) this.o, (Object) sVar, cy0Var, (byte) 21, false), dhVar) == vz0.i) {
                return;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            mt.R(obj);
        }
        lo0.n();
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.n.getCoroutineContext();
    }
}
