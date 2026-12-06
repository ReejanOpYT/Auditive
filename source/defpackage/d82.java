package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d82 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ r72 m;
    public final /* synthetic */ ig2 n;

    public /* synthetic */ d82(r72 r72Var, ig2 ig2Var, byte b) {
        this.i = b;
        this.m = r72Var;
        this.n = ig2Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) throws Throwable {
        c82 c82Var;
        i06 i06Var;
        i06 i06Var2;
        g82 g82Var;
        s72 s72Var2 = s72Var;
        byte b = this.i;
        Unit unit = Unit.a;
        ig2 ig2Var = this.n;
        r72 r72Var = this.m;
        int i = 0;
        Object obj = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof c82) {
                    c82Var = (c82) cy0Var;
                    int i2 = c82Var.m;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c82Var.m = i2 - Integer.MIN_VALUE;
                    } else {
                        c82Var = new c82(this, cy0Var);
                    }
                } else {
                    c82Var = new c82(this, cy0Var);
                }
                Object obj2 = c82Var.i;
                int i3 = c82Var.m;
                try {
                    try {
                        if (i3 == 0) {
                            mt.R(obj2);
                            c82Var.o = s72Var2;
                            c82Var.q = 0;
                            c82Var.m = 1;
                            if (r72Var.collect(s72Var2, c82Var) != obj) {
                            }
                            return obj;
                        }
                        if (i3 != 1) {
                            if (i3 == 2) {
                                Throwable th = (Throwable) c82Var.p;
                                mt.R(obj2);
                                throw th;
                            }
                            if (i3 != 3) {
                                ed0.l("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i06Var2 = (i06) c82Var.p;
                            try {
                                mt.R(obj2);
                                i06Var2.releaseIntercepted();
                                return unit;
                            } catch (Throwable th2) {
                                th = th2;
                                i06Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        i = c82Var.q;
                        s72Var2 = c82Var.o;
                        mt.R(obj2);
                        c82Var.o = null;
                        c82Var.p = i06Var;
                        c82Var.q = i;
                        c82Var.m = 3;
                        if (ig2Var.invoke(i06Var, null, c82Var) != obj) {
                            i06Var2 = i06Var;
                            i06Var2.releaseIntercepted();
                            return unit;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i06Var2 = i06Var;
                        i06Var2.releaseIntercepted();
                        throw th;
                    }
                    i06Var = new i06(s72Var2, c82Var.getContext());
                } catch (Throwable th4) {
                    d97 d97Var = new d97(th4);
                    c82Var.o = null;
                    c82Var.p = th4;
                    c82Var.q = i;
                    c82Var.m = 2;
                    if (fd1.L(d97Var, ig2Var, th4, c82Var) != obj) {
                        throw th4;
                    }
                }
                return obj;
            default:
                if (cy0Var instanceof g82) {
                    g82Var = (g82) cy0Var;
                    int i4 = g82Var.m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        g82Var.m = i4 - Integer.MIN_VALUE;
                    } else {
                        g82Var = new g82(this, cy0Var);
                    }
                } else {
                    g82Var = new g82(this, cy0Var);
                }
                Object objP = g82Var.i;
                int i5 = g82Var.m;
                if (i5 == 0) {
                    mt.R(objP);
                    g82Var.o = s72Var2;
                    g82Var.p = 0;
                    g82Var.m = 1;
                    objP = pd1.p(r72Var, s72Var2, g82Var);
                    if (objP != obj) {
                    }
                    return obj;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        mt.R(objP);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = g82Var.p;
                s72Var2 = g82Var.o;
                mt.R(objP);
                Throwable th5 = (Throwable) objP;
                if (th5 == null) {
                    return unit;
                }
                g82Var.o = null;
                g82Var.p = i;
                g82Var.m = 2;
                if (ig2Var.invoke(s72Var2, th5, g82Var) != obj) {
                    return unit;
                }
                return obj;
        }
    }
}
