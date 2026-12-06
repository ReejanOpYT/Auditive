package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fw1 implements Runnable, Comparable, fh1 {
    private volatile Object _heap;
    public long i;
    public int m = -1;

    public fw1(long j) {
        this.i = j;
    }

    @Override // defpackage.fh1
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                oh1 oh1Var = vx4.h0;
                if (obj == oh1Var) {
                    return;
                }
                gw1 gw1Var = obj instanceof gw1 ? (gw1) obj : null;
                if (gw1Var != null) {
                    synchronized (gw1Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof w87 ? (w87) obj2 : null) != null) {
                            gw1Var.c(this.m);
                        }
                    }
                }
                this._heap = oh1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, gw1 gw1Var, hw1 hw1Var) {
        synchronized (this) {
            if (this._heap == vx4.h0) {
                return 2;
            }
            synchronized (gw1Var) {
                try {
                    fw1[] fw1VarArr = gw1Var.a;
                    fw1 fw1Var = fw1VarArr != null ? fw1VarArr[0] : null;
                    int i = hw1.u;
                    if (ur.a.getIntVolatile(hw1Var, hw1.s) == 1) {
                        return 1;
                    }
                    if (fw1Var == null) {
                        gw1Var.c = j;
                    } else {
                        long j2 = fw1Var.i;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = gw1Var.c;
                        if (j - j3 > 0) {
                            gw1Var.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.i - j < 0) {
                        this.i = j;
                    }
                    gw1Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(gw1 gw1Var) {
        if (this._heap != vx4.h0) {
            this._heap = gw1Var;
        } else {
            ed0.j("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.i - ((fw1) obj).i;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public String toString() {
        return "Delayed[nanos=" + this.i + ']';
    }
}
