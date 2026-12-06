package defpackage;

import android.database.SQLException;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ii5 implements se7, ap5 {
    public final jv0 a;
    public final boolean b;
    public final hr c = new hr();
    public final AtomicBoolean d = new AtomicBoolean(false);

    public ii5(jv0 jv0Var, boolean z) {
        this.a = jv0Var;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ai5
    public final Object a(String str, sf2 sf2Var, dy0 dy0Var) {
        hi5 hi5Var;
        jv0 jv0Var;
        if (dy0Var instanceof hi5) {
            hi5Var = (hi5) dy0Var;
            int i = hi5Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                hi5Var.r = i - Integer.MIN_VALUE;
            } else {
                hi5Var = new hi5(this, dy0Var);
            }
        } else {
            hi5Var = new hi5(this, dy0Var);
        }
        Object obj = hi5Var.p;
        int i2 = hi5Var.r;
        if (i2 == 0) {
            mt.R(obj);
            if (this.d.get()) {
                nc1.F(21, "Connection is recycled");
                throw null;
            }
            xu0 xu0Var = (xu0) hi5Var.getContext().T(xu0.m);
            if (xu0Var == null || xu0Var.i != this) {
                nc1.F(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            hi5Var.i = this;
            hi5Var.m = str;
            hi5Var.n = sf2Var;
            jv0Var = this.a;
            hi5Var.o = jv0Var;
            hi5Var.r = 1;
            Object objC = jv0Var.m.c(hi5Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jv0 jv0Var2 = hi5Var.o;
            sf2Var = hi5Var.n;
            str = hi5Var.m;
            ii5 ii5Var = hi5Var.i;
            mt.R(obj);
            jv0Var = jv0Var2;
            this = ii5Var;
        }
        try {
            bi5 bi5Var = new bi5(this, this.a.b0(str));
            try {
                Object objInvoke = sf2Var.invoke(bi5Var);
                d18.t(bi5Var, null);
                jv0Var.e(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    d18.t(bi5Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            jv0Var.e(null);
            throw th3;
        }
    }

    @Override // defpackage.ap5
    public final uz5 b() {
        return this.a;
    }

    @Override // defpackage.se7
    public final Object c(uy6 uy6Var) {
        if (this.d.get()) {
            nc1.F(21, "Connection is recycled");
            throw null;
        }
        xu0 xu0Var = (xu0) uy6Var.getContext().T(xu0.m);
        if (xu0Var != null && xu0Var.i == this) {
            return Boolean.valueOf(!this.c.isEmpty());
        }
        nc1.F(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.se7
    public final Object d(re7 re7Var, gg2 gg2Var, uy6 uy6Var) {
        if (this.d.get()) {
            nc1.F(21, "Connection is recycled");
            throw null;
        }
        xu0 xu0Var = (xu0) uy6Var.getContext().T(xu0.m);
        if (xu0Var != null && xu0Var.i == this) {
            return g(re7Var, gg2Var, uy6Var);
        }
        nc1.F(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(re7 re7Var, dy0 dy0Var) {
        ei5 ei5Var;
        jv0 jv0Var;
        if (dy0Var instanceof ei5) {
            ei5Var = (ei5) dy0Var;
            int i = ei5Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ei5Var.q = i - Integer.MIN_VALUE;
            } else {
                ei5Var = new ei5(this, dy0Var);
            }
        } else {
            ei5Var = new ei5(this, dy0Var);
        }
        Object obj = ei5Var.o;
        int i2 = ei5Var.q;
        if (i2 == 0) {
            mt.R(obj);
            ei5Var.i = this;
            ei5Var.m = re7Var;
            jv0Var = this.a;
            ei5Var.n = jv0Var;
            ei5Var.q = 1;
            Object objC = jv0Var.m.c(ei5Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jv0 jv0Var2 = ei5Var.n;
            re7Var = ei5Var.m;
            ii5 ii5Var = ei5Var.i;
            mt.R(obj);
            jv0Var = jv0Var2;
            this = ii5Var;
        }
        try {
            hr hrVar = this.c;
            jv0 jv0Var3 = this.a;
            int i3 = hrVar.n;
            if (hrVar.isEmpty()) {
                int iOrdinal = re7Var.ordinal();
                if (iOrdinal == 0) {
                    nc1.r(jv0Var3, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    nc1.r(jv0Var3, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new dq0();
                    }
                    nc1.r(jv0Var3, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                nc1.r(jv0Var3, "SAVEPOINT '" + i3 + '\'');
            }
            hrVar.addLast(new di5(i3));
            Unit unit = Unit.a;
            jv0Var.e(null);
            return unit;
        } catch (Throwable th) {
            jv0Var.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(boolean z, dy0 dy0Var) {
        fi5 fi5Var;
        jv0 jv0Var;
        if (dy0Var instanceof fi5) {
            fi5Var = (fi5) dy0Var;
            int i = fi5Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                fi5Var.q = i - Integer.MIN_VALUE;
            } else {
                fi5Var = new fi5(this, dy0Var);
            }
        } else {
            fi5Var = new fi5(this, dy0Var);
        }
        Object obj = fi5Var.o;
        int i2 = fi5Var.q;
        if (i2 == 0) {
            mt.R(obj);
            fi5Var.i = this;
            jv0Var = this.a;
            fi5Var.m = jv0Var;
            fi5Var.n = z;
            fi5Var.q = 1;
            Object objC = jv0Var.m.c(fi5Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = fi5Var.n;
            jv0 jv0Var2 = fi5Var.m;
            ii5 ii5Var = fi5Var.i;
            mt.R(obj);
            jv0Var = jv0Var2;
            this = ii5Var;
        }
        try {
            hr hrVar = this.c;
            jv0 jv0Var3 = this.a;
            if (hrVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            di5 di5Var = (di5) tn0.Z(hrVar);
            if (z) {
                di5Var.getClass();
                if (hrVar.isEmpty()) {
                    nc1.r(jv0Var3, "END TRANSACTION");
                } else {
                    nc1.r(jv0Var3, "RELEASE SAVEPOINT '" + di5Var.a + '\'');
                }
            } else if (hrVar.isEmpty()) {
                nc1.r(jv0Var3, "ROLLBACK TRANSACTION");
            } else {
                nc1.r(jv0Var3, "ROLLBACK TRANSACTION TO SAVEPOINT '" + di5Var.a + '\'');
            }
            Unit unit = Unit.a;
            jv0Var.e(null);
            return unit;
        } catch (Throwable th) {
            jv0Var.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
    public final Object g(re7 re7Var, gg2 gg2Var, dy0 dy0Var) throws Throwable {
        gi5 gi5Var;
        SQLException e;
        Throwable th;
        ?? r10;
        ii5 ii5Var;
        if (dy0Var instanceof gi5) {
            gi5Var = (gi5) dy0Var;
            int i = gi5Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                gi5Var.q = i - Integer.MIN_VALUE;
            } else {
                gi5Var = new gi5(this, dy0Var);
            }
        } else {
            gi5Var = new gi5(this, dy0Var);
        }
        Object objInvoke = gi5Var.o;
        int i2 = gi5Var.q;
        boolean z = true;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(objInvoke);
                if (re7Var == null) {
                    re7Var = re7.i;
                }
                gi5Var.i = this;
                gi5Var.m = (Serializable) gg2Var;
                gi5Var.q = 1;
                Object objE = e(re7Var, gi5Var);
                this = this;
                if (objE != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 == 1) {
                gg2Var = (gg2) gi5Var.m;
                ii5 ii5Var2 = (ii5) gi5Var.i;
                mt.R(objInvoke);
                r10 = ii5Var2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj = gi5Var.i;
                        mt.R(objInvoke);
                        return obj;
                    }
                    if (i2 != 5) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) gi5Var.m;
                    th = (Throwable) gi5Var.i;
                    try {
                        mt.R(objInvoke);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        bc1.f(th, e);
                        throw th;
                    }
                }
                z = gi5Var.n;
                ii5 ii5Var3 = (ii5) gi5Var.i;
                mt.R(objInvoke);
                ii5Var = ii5Var3;
            }
            gi5Var.i = objInvoke;
            gi5Var.q = 3;
            this = ii5Var.f(z, gi5Var);
            if (this != vz0Var) {
                return vz0Var;
            }
            return objInvoke;
            ci5 ci5Var = new ci5(r10, (byte) 0);
            gi5Var.i = r10;
            gi5Var.m = null;
            gi5Var.n = true;
            gi5Var.q = 2;
            objInvoke = gg2Var.invoke(ci5Var, gi5Var);
            ii5Var = r10;
            if (objInvoke != vz0Var) {
                gi5Var.i = objInvoke;
                gi5Var.q = 3;
                this = ii5Var.f(z, gi5Var);
                if (this != vz0Var) {
                    return objInvoke;
                }
            }
            return vz0Var;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    gi5Var.i = th;
                    gi5Var.m = th3;
                    gi5Var.q = 5;
                    if (this.f(false, gi5Var) != vz0Var) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    bc1.f(th, e);
                    throw th;
                }
            }
        }
    }
}
