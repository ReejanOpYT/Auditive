package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c41 {
    public final /* synthetic */ an4 a;
    public final /* synthetic */ vs5 b;
    public final /* synthetic */ at5 c;
    public final /* synthetic */ v41 d;

    public c41(an4 an4Var, vs5 vs5Var, at5 at5Var, v41 v41Var) {
        this.a = an4Var;
        this.b = vs5Var;
        this.c = at5Var;
        this.d = v41Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(m9 m9Var, dy0 dy0Var) throws Throwable {
        b41 b41Var;
        an4 an4Var;
        vs5 vs5Var;
        at5 at5Var;
        v41 v41Var;
        gg2 gg2Var;
        an4 an4Var2;
        an4 an4Var3;
        at5 at5Var2;
        Object obj;
        if (dy0Var instanceof b41) {
            b41Var = (b41) dy0Var;
            int i = b41Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                b41Var.s = i - Integer.MIN_VALUE;
            } else {
                b41Var = new b41(this, dy0Var);
            }
        } else {
            b41Var = new b41(this, dy0Var);
        }
        Object obj2 = b41Var.q;
        int i2 = b41Var.s;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj2);
                b41Var.i = m9Var;
                an4Var = this.a;
                b41Var.m = an4Var;
                vs5Var = this.b;
                b41Var.n = vs5Var;
                at5Var = this.c;
                b41Var.o = at5Var;
                v41Var = this.d;
                b41Var.p = v41Var;
                b41Var.s = 1;
                gg2Var = m9Var;
                if (an4Var.c(b41Var) != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = b41Var.n;
                    at5Var2 = (at5) b41Var.m;
                    an4Var2 = (an4) b41Var.i;
                    try {
                        mt.R(obj2);
                        at5Var2.i = obj;
                        Object obj3 = at5Var2.i;
                        an4Var2.e(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        an4Var2.e(null);
                        throw th;
                    }
                }
                v41Var = (v41) b41Var.n;
                at5Var2 = (at5) b41Var.m;
                an4Var3 = (an4) b41Var.i;
                try {
                    mt.R(obj2);
                    if (!ua3.m(obj2, at5Var2.i)) {
                        b41Var.i = an4Var3;
                        b41Var.m = at5Var2;
                        b41Var.n = obj2;
                        b41Var.s = 3;
                        if (v41Var.g(obj2, false, b41Var) != vz0Var) {
                            obj = obj2;
                            an4Var2 = an4Var3;
                            at5Var2.i = obj;
                        }
                        return vz0Var;
                    }
                    an4Var2 = an4Var3;
                    Object obj4 = at5Var2.i;
                    an4Var2.e(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    an4Var2 = an4Var3;
                    an4Var2.e(null);
                    throw th;
                }
            }
            v41Var = b41Var.p;
            at5 at5Var3 = b41Var.o;
            vs5Var = (vs5) b41Var.n;
            an4 an4Var4 = (an4) b41Var.m;
            gg2 gg2Var2 = (gg2) b41Var.i;
            mt.R(obj2);
            at5Var = at5Var3;
            gg2Var = gg2Var2;
            an4Var = an4Var4;
            if (vs5Var.i) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = at5Var.i;
            b41Var.i = an4Var;
            b41Var.m = at5Var;
            b41Var.n = v41Var;
            b41Var.o = null;
            b41Var.p = null;
            b41Var.s = 2;
            Object objInvoke = gg2Var.invoke(obj5, b41Var);
            if (objInvoke != vz0Var) {
                an4Var3 = an4Var;
                obj2 = objInvoke;
                at5Var2 = at5Var;
                if (!ua3.m(obj2, at5Var2.i)) {
                    b41Var.i = an4Var3;
                    b41Var.m = at5Var2;
                    b41Var.n = obj2;
                    b41Var.s = 3;
                    if (v41Var.g(obj2, false, b41Var) != vz0Var) {
                        obj = obj2;
                        an4Var2 = an4Var3;
                        at5Var2.i = obj;
                    }
                } else {
                    an4Var2 = an4Var3;
                }
                Object obj6 = at5Var2.i;
                an4Var2.e(null);
                return obj6;
            }
            return vz0Var;
        } catch (Throwable th3) {
            th = th3;
            an4Var2 = an4Var;
            an4Var2.e(null);
            throw th;
        }
    }
}
