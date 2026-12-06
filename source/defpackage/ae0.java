package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ae0 extends zh0 {
    public final gg2 q;

    public ae0(gg2 gg2Var, lz0 lz0Var, int i, v80 v80Var) {
        super(gg2Var, lz0Var, i, v80Var, (byte) 0);
        this.q = gg2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.zh0, defpackage.yh0
    public final Object d(zk5 zk5Var, cy0 cy0Var) {
        zd0 zd0Var;
        if (cy0Var instanceof zd0) {
            zd0Var = (zd0) cy0Var;
            int i = zd0Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd0Var.o = i - Integer.MIN_VALUE;
            } else {
                zd0Var = new zd0(this, (dy0) cy0Var);
            }
        } else {
            zd0Var = new zd0(this, (dy0) cy0Var);
        }
        Object obj = zd0Var.m;
        int i2 = zd0Var.o;
        if (i2 == 0) {
            mt.R(obj);
            zd0Var.i = zk5Var;
            zd0Var.o = 1;
            Object objD = super.d(zk5Var, zd0Var);
            Object obj2 = vz0.i;
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zk5Var = zd0Var.i;
            mt.R(obj);
        }
        if (zk5Var.p.z()) {
            return Unit.a;
        }
        ed0.l("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.zh0, defpackage.yh0
    public final yh0 g(lz0 lz0Var, int i, v80 v80Var) {
        return new ae0(this.q, lz0Var, i, v80Var);
    }
}
