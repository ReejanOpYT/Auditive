package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ke6 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ f82 m;

    public /* synthetic */ ke6(f82 f82Var, byte b) {
        this.i = b;
        this.m = f82Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        ie6 ie6Var;
        le6 le6Var;
        ne6 ne6Var;
        pe6 pe6Var;
        byte b = this.i;
        Unit unit = Unit.a;
        f82 f82Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof ie6) {
                    ie6Var = (ie6) cy0Var;
                    int i = ie6Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ie6Var.m = i - Integer.MIN_VALUE;
                    } else {
                        ie6Var = new ie6(this, cy0Var);
                    }
                } else {
                    ie6Var = new ie6(this, cy0Var);
                }
                Object obj = ie6Var.i;
                int i2 = ie6Var.m;
                if (i2 == 0) {
                    mt.R(obj);
                    ok4 ok4Var = new ok4(s72Var, (byte) 15);
                    ie6Var.m = 1;
                    return f82Var.collect(ok4Var, ie6Var) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (cy0Var instanceof le6) {
                    le6Var = (le6) cy0Var;
                    int i3 = le6Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        le6Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        le6Var = new le6(this, cy0Var);
                    }
                } else {
                    le6Var = new le6(this, cy0Var);
                }
                Object obj2 = le6Var.i;
                int i4 = le6Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    ok4 ok4Var2 = new ok4(s72Var, (byte) 16);
                    le6Var.m = 1;
                    return f82Var.collect(ok4Var2, le6Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (cy0Var instanceof ne6) {
                    ne6Var = (ne6) cy0Var;
                    int i5 = ne6Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ne6Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        ne6Var = new ne6(this, cy0Var);
                    }
                } else {
                    ne6Var = new ne6(this, cy0Var);
                }
                Object obj3 = ne6Var.i;
                int i6 = ne6Var.m;
                if (i6 == 0) {
                    mt.R(obj3);
                    ok4 ok4Var3 = new ok4(s72Var, (byte) 17);
                    ne6Var.m = 1;
                    return f82Var.collect(ok4Var3, ne6Var) == vz0Var ? vz0Var : unit;
                }
                if (i6 == 1) {
                    mt.R(obj3);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof pe6) {
                    pe6Var = (pe6) cy0Var;
                    int i7 = pe6Var.m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        pe6Var.m = i7 - Integer.MIN_VALUE;
                    } else {
                        pe6Var = new pe6(this, cy0Var);
                    }
                } else {
                    pe6Var = new pe6(this, cy0Var);
                }
                Object obj4 = pe6Var.i;
                int i8 = pe6Var.m;
                if (i8 == 0) {
                    mt.R(obj4);
                    ok4 ok4Var4 = new ok4(s72Var, (byte) 18);
                    pe6Var.m = 1;
                    return f82Var.collect(ok4Var4, pe6Var) == vz0Var ? vz0Var : unit;
                }
                if (i8 == 1) {
                    mt.R(obj4);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
