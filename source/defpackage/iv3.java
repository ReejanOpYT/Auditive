package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iv3 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ d82 m;
    public final /* synthetic */ nv3 n;

    public /* synthetic */ iv3(d82 d82Var, nv3 nv3Var, byte b) {
        this.i = b;
        this.m = d82Var;
        this.n = nv3Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        gv3 gv3Var;
        lv3 lv3Var;
        byte b = this.i;
        Unit unit = Unit.a;
        nv3 nv3Var = this.n;
        d82 d82Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof gv3) {
                    gv3Var = (gv3) cy0Var;
                    int i = gv3Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        gv3Var.m = i - Integer.MIN_VALUE;
                    } else {
                        gv3Var = new gv3(this, cy0Var);
                    }
                } else {
                    gv3Var = new gv3(this, cy0Var);
                }
                Object obj = gv3Var.i;
                int i2 = gv3Var.m;
                if (i2 == 0) {
                    mt.R(obj);
                    xc xcVar = new xc((byte) 25, s72Var, nv3Var);
                    gv3Var.m = 1;
                    return d82Var.collect(xcVar, gv3Var) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof lv3) {
                    lv3Var = (lv3) cy0Var;
                    int i3 = lv3Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lv3Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        lv3Var = new lv3(this, cy0Var);
                    }
                } else {
                    lv3Var = new lv3(this, cy0Var);
                }
                Object obj2 = lv3Var.i;
                int i4 = lv3Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    xc xcVar2 = new xc((byte) 27, s72Var, nv3Var);
                    lv3Var.m = 1;
                    return d82Var.collect(xcVar2, lv3Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
