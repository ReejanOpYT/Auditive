package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ol1 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ rp5 m;
    public final /* synthetic */ fm1 n;

    public /* synthetic */ ol1(rp5 rp5Var, fm1 fm1Var, byte b) {
        this.i = b;
        this.m = rp5Var;
        this.n = fm1Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        il1 il1Var;
        pl1 pl1Var;
        byte b = this.i;
        fm1 fm1Var = this.n;
        rp5 rp5Var = this.m;
        Unit unit = Unit.a;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof il1) {
                    il1Var = (il1) cy0Var;
                    int i = il1Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        il1Var.m = i - Integer.MIN_VALUE;
                    } else {
                        il1Var = new il1(this, cy0Var);
                    }
                } else {
                    il1Var = new il1(this, cy0Var);
                }
                Object obj = il1Var.i;
                int i2 = il1Var.m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mt.R(obj);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                xc xcVar = new xc((byte) 6, s72Var, fm1Var);
                il1Var.m = 1;
                rp5Var.collect(xcVar, il1Var);
                return vz0Var;
            default:
                if (cy0Var instanceof pl1) {
                    pl1Var = (pl1) cy0Var;
                    int i3 = pl1Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        pl1Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        pl1Var = new pl1(this, cy0Var);
                    }
                } else {
                    pl1Var = new pl1(this, cy0Var);
                }
                Object obj2 = pl1Var.i;
                int i4 = pl1Var.m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mt.R(obj2);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj2);
                xc xcVar2 = new xc((byte) 9, s72Var, fm1Var);
                pl1Var.m = 1;
                rp5Var.collect(xcVar2, pl1Var);
                return vz0Var;
        }
    }
}
