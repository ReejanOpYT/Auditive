package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ut implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ r72 m;
    public final /* synthetic */ String n;

    public /* synthetic */ ut(rp5 rp5Var, String str, byte b) {
        this.i = b;
        this.m = rp5Var;
        this.n = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        rt rtVar;
        i92 i92Var;
        gb5 gb5Var;
        byte b = this.i;
        Unit unit = Unit.a;
        String str = this.n;
        r72 r72Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof rt) {
                    rtVar = (rt) cy0Var;
                    int i = rtVar.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        rtVar.m = i - Integer.MIN_VALUE;
                    } else {
                        rtVar = new rt(this, cy0Var);
                    }
                } else {
                    rtVar = new rt(this, cy0Var);
                }
                Object obj = rtVar.i;
                int i2 = rtVar.m;
                if (i2 == 0) {
                    mt.R(obj);
                    tt ttVar = new tt(s72Var, str, (byte) 0);
                    rtVar.m = 1;
                    return r72Var.collect(ttVar, rtVar) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (cy0Var instanceof i92) {
                    i92Var = (i92) cy0Var;
                    int i3 = i92Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        i92Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        i92Var = new i92(this, cy0Var);
                    }
                } else {
                    i92Var = new i92(this, cy0Var);
                }
                Object obj2 = i92Var.i;
                int i4 = i92Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    tt ttVar2 = new tt(s72Var, str, (byte) 1);
                    i92Var.m = 1;
                    return r72Var.collect(ttVar2, i92Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof gb5) {
                    gb5Var = (gb5) cy0Var;
                    int i5 = gb5Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        gb5Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        gb5Var = new gb5(this, cy0Var);
                    }
                } else {
                    gb5Var = new gb5(this, cy0Var);
                }
                Object obj3 = gb5Var.i;
                int i6 = gb5Var.m;
                if (i6 == 0) {
                    mt.R(obj3);
                    tt ttVar3 = new tt(s72Var, str, (byte) 2);
                    gb5Var.m = 1;
                    return r72Var.collect(ttVar3, gb5Var) == vz0Var ? vz0Var : unit;
                }
                if (i6 == 1) {
                    mt.R(obj3);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
