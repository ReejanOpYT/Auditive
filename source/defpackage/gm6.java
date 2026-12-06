package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gm6 implements k51 {
    public final fm6 a;
    public final q51[] e;
    public final r51[] f;
    public int g;
    public int h;
    public q51 i;
    public o51 j;
    public boolean k;
    public boolean l;
    public int m;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public gm6(q51[] q51VarArr, r51[] r51VarArr) {
        this.e = q51VarArr;
        this.g = q51VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = r51VarArr;
        this.h = r51VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        fm6 fm6Var = new fm6(this);
        this.a = fm6Var;
        fm6Var.start();
    }

    @Override // defpackage.k51
    public void a() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // defpackage.k51
    public final Object c() {
        synchronized (this.b) {
            try {
                o51 o51Var = this.j;
                if (o51Var != null) {
                    throw o51Var;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (r51) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.k51
    public final Object d() {
        q51 q51Var;
        synchronized (this.b) {
            try {
                o51 o51Var = this.j;
                if (o51Var != null) {
                    throw o51Var;
                }
                l5.j(this.i == null);
                int i = this.g;
                if (i == 0) {
                    q51Var = null;
                } else {
                    q51[] q51VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    q51Var = q51VarArr[i2];
                }
                this.i = q51Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q51Var;
    }

    @Override // defpackage.k51
    public final void e(Object obj) {
        q51 q51Var = (q51) obj;
        synchronized (this.b) {
            try {
                o51 o51Var = this.j;
                if (o51Var != null) {
                    throw o51Var;
                }
                l5.f(q51Var == this.i);
                this.c.addLast(q51Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public q51 f() {
        return new fx6();
    }

    @Override // defpackage.k51
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                q51 q51Var = this.i;
                if (q51Var != null) {
                    q51Var.o();
                    q51[] q51VarArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    q51VarArr[i] = q51Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    q51 q51Var2 = (q51) this.c.removeFirst();
                    q51Var2.o();
                    q51[] q51VarArr2 = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    q51VarArr2[i2] = q51Var2;
                }
                while (!this.d.isEmpty()) {
                    ((r51) this.d.removeFirst()).p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract r51 g();

    public o51 h(Throwable th) {
        return new cx6("Unexpected decode error", th);
    }

    public abstract o51 i(q51 q51Var, r51 r51Var, boolean z);

    public final boolean j() {
        o51 o51VarH;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            q51 q51Var = (q51) this.c.removeFirst();
            r51[] r51VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            r51 r51Var = r51VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (q51Var.e(4)) {
                r51Var.a(4);
            } else {
                long j = q51Var.r;
                r51Var.n = j;
                if (!k(j) || q51Var.e(Integer.MIN_VALUE)) {
                    r51Var.a(Integer.MIN_VALUE);
                }
                if (q51Var.e(134217728)) {
                    r51Var.a(134217728);
                }
                try {
                    o51VarH = i(q51Var, r51Var, z);
                } catch (OutOfMemoryError e) {
                    o51VarH = h(e);
                } catch (RuntimeException e2) {
                    o51VarH = h(e2);
                }
                if (o51VarH != null) {
                    synchronized (this.b) {
                        this.j = o51VarH;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        r51Var.p();
                    } else if ((!r51Var.e(4) && !k(r51Var.n)) || r51Var.e(Integer.MIN_VALUE) || r51Var.p) {
                        this.m++;
                        r51Var.p();
                    } else {
                        r51Var.o = this.m;
                        this.m = 0;
                        this.d.addLast(r51Var);
                    }
                    q51Var.o();
                    q51[] q51VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    q51VarArr[i2] = q51Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    public final boolean k(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    public final void l(r51 r51Var) {
        synchronized (this.b) {
            r51Var.o();
            r51[] r51VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            r51VarArr[i] = r51Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void m(long j) {
        synchronized (this.b) {
            try {
                l5.j(this.g == this.e.length || this.k);
                this.n = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
