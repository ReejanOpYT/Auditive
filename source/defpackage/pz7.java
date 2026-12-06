package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pz7 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ d82 m;
    public final /* synthetic */ f08 n;

    public /* synthetic */ pz7(d82 d82Var, f08 f08Var, byte b) {
        this.i = b;
        this.m = d82Var;
        this.n = f08Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        mz7 mz7Var;
        wz7 wz7Var;
        yz7 yz7Var;
        a08 a08Var;
        c08 c08Var;
        byte b = this.i;
        Unit unit = Unit.a;
        f08 f08Var = this.n;
        d82 d82Var = this.m;
        vz0 vz0Var = vz0.i;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (cy0Var instanceof mz7) {
                    mz7Var = (mz7) cy0Var;
                    int i = mz7Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mz7Var.m = i - Integer.MIN_VALUE;
                    } else {
                        mz7Var = new mz7(this, cy0Var);
                    }
                } else {
                    mz7Var = new mz7(this, cy0Var);
                }
                Object obj = mz7Var.i;
                int i2 = mz7Var.m;
                if (i2 == 0) {
                    mt.R(obj);
                    oz7 oz7Var = new oz7(s72Var, f08Var, (byte) 0);
                    mz7Var.m = 1;
                    return d82Var.collect(oz7Var, mz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (cy0Var instanceof wz7) {
                    wz7Var = (wz7) cy0Var;
                    int i3 = wz7Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        wz7Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        wz7Var = new wz7(this, cy0Var);
                    }
                } else {
                    wz7Var = new wz7(this, cy0Var);
                }
                Object obj2 = wz7Var.i;
                int i4 = wz7Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    oz7 oz7Var2 = new oz7(s72Var, f08Var, b2);
                    wz7Var.m = 1;
                    return d82Var.collect(oz7Var2, wz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (cy0Var instanceof yz7) {
                    yz7Var = (yz7) cy0Var;
                    int i5 = yz7Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        yz7Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        yz7Var = new yz7(this, cy0Var);
                    }
                } else {
                    yz7Var = new yz7(this, cy0Var);
                }
                Object obj3 = yz7Var.i;
                int i6 = yz7Var.m;
                if (i6 == 0) {
                    mt.R(obj3);
                    oz7 oz7Var3 = new oz7(s72Var, f08Var, (byte) 2);
                    yz7Var.m = 1;
                    return d82Var.collect(oz7Var3, yz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i6 == 1) {
                    mt.R(obj3);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (cy0Var instanceof a08) {
                    a08Var = (a08) cy0Var;
                    int i7 = a08Var.m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        a08Var.m = i7 - Integer.MIN_VALUE;
                    } else {
                        a08Var = new a08(this, cy0Var);
                    }
                } else {
                    a08Var = new a08(this, cy0Var);
                }
                Object obj4 = a08Var.i;
                int i8 = a08Var.m;
                if (i8 == 0) {
                    mt.R(obj4);
                    oz7 oz7Var4 = new oz7(s72Var, f08Var, (byte) 3);
                    a08Var.m = 1;
                    return d82Var.collect(oz7Var4, a08Var) == vz0Var ? vz0Var : unit;
                }
                if (i8 == 1) {
                    mt.R(obj4);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof c08) {
                    c08Var = (c08) cy0Var;
                    int i9 = c08Var.m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c08Var.m = i9 - Integer.MIN_VALUE;
                    } else {
                        c08Var = new c08(this, cy0Var);
                    }
                } else {
                    c08Var = new c08(this, cy0Var);
                }
                Object obj5 = c08Var.i;
                int i10 = c08Var.m;
                if (i10 == 0) {
                    mt.R(obj5);
                    oz7 oz7Var5 = new oz7(s72Var, f08Var, (byte) 4);
                    c08Var.m = 1;
                    return d82Var.collect(oz7Var5, c08Var) == vz0Var ? vz0Var : unit;
                }
                if (i10 == 1) {
                    mt.R(obj5);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
