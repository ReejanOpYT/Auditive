package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zt2 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ rp5 m;

    public /* synthetic */ zt2(rp5 rp5Var, byte b) {
        this.i = b;
        this.m = rp5Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        xt2 xt2Var;
        mk4 mk4Var;
        pi6 pi6Var;
        ri6 ri6Var;
        byte b = this.i;
        byte b2 = 20;
        rp5 rp5Var = this.m;
        Unit unit = Unit.a;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof xt2) {
                    xt2Var = (xt2) cy0Var;
                    int i = xt2Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xt2Var.m = i - Integer.MIN_VALUE;
                    } else {
                        xt2Var = new xt2(this, cy0Var);
                    }
                } else {
                    xt2Var = new xt2(this, cy0Var);
                }
                Object obj = xt2Var.i;
                int i2 = xt2Var.m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mt.R(obj);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                xc xcVar = new xc(s72Var, b2);
                xt2Var.m = 1;
                rp5Var.collect(xcVar, xt2Var);
                return vz0Var;
            case 1:
                if (cy0Var instanceof mk4) {
                    mk4Var = (mk4) cy0Var;
                    int i3 = mk4Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        mk4Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        mk4Var = new mk4(this, cy0Var);
                    }
                } else {
                    mk4Var = new mk4(this, cy0Var);
                }
                Object obj2 = mk4Var.i;
                int i4 = mk4Var.m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mt.R(obj2);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj2);
                ok4 ok4Var = new ok4(s72Var, (byte) 0);
                mk4Var.m = 1;
                rp5Var.collect(ok4Var, mk4Var);
                return vz0Var;
            case 2:
                if (cy0Var instanceof pi6) {
                    pi6Var = (pi6) cy0Var;
                    int i5 = pi6Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        pi6Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        pi6Var = new pi6(this, cy0Var);
                    }
                } else {
                    pi6Var = new pi6(this, cy0Var);
                }
                Object obj3 = pi6Var.i;
                int i6 = pi6Var.m;
                if (i6 != 0) {
                    if (i6 == 1) {
                        mt.R(obj3);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj3);
                ok4 ok4Var2 = new ok4(s72Var, b2);
                pi6Var.m = 1;
                rp5Var.collect(ok4Var2, pi6Var);
                return vz0Var;
            default:
                if (cy0Var instanceof ri6) {
                    ri6Var = (ri6) cy0Var;
                    int i7 = ri6Var.m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ri6Var.m = i7 - Integer.MIN_VALUE;
                    } else {
                        ri6Var = new ri6(this, cy0Var);
                    }
                } else {
                    ri6Var = new ri6(this, cy0Var);
                }
                Object obj4 = ri6Var.i;
                int i8 = ri6Var.m;
                if (i8 != 0) {
                    if (i8 == 1) {
                        mt.R(obj4);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj4);
                ok4 ok4Var3 = new ok4(s72Var, (byte) 21);
                ri6Var.m = 1;
                rp5Var.collect(ok4Var3, ri6Var);
                return vz0Var;
        }
    }
}
