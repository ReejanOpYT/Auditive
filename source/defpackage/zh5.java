package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zh5 {
    public final int a;
    public final qf2 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final jv0[] f;
    public final y96 g;
    public final zk0 h;

    public zh5(int i, qf2 qf2Var) {
        this.a = i;
        this.b = qf2Var;
        this.f = new jv0[i];
        int i2 = z96.a;
        this.g = new y96(i);
        zk0 zk0Var = new zk0((byte) 0);
        if (i < 1) {
            ed0.j("capacity must be >= 1");
            throw null;
        }
        if (i > 1073741824) {
            ed0.j("capacity must be <= 2^30");
            throw null;
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        zk0Var.d = i - 1;
        zk0Var.e = new Object[i];
        this.h = zk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) {
        yh5 yh5Var;
        if (dy0Var instanceof yh5) {
            yh5Var = (yh5) dy0Var;
            int i = yh5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                yh5Var.o = i - Integer.MIN_VALUE;
            } else {
                yh5Var = new yh5(this, dy0Var);
            }
        } else {
            yh5Var = new yh5(this, dy0Var);
        }
        Object obj = yh5Var.m;
        int i2 = yh5Var.o;
        if (i2 == 0) {
            mt.R(obj);
            yh5Var.i = this;
            yh5Var.o = 1;
            Object objA = this.g.a(yh5Var);
            vz0 vz0Var = vz0.i;
            if (objA == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = yh5Var.i;
            mt.R(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            zk0 zk0Var = this.h;
            reentrantLock.lock();
            try {
                if (this.e) {
                    nc1.F(21, "Connection pool is closed");
                    throw null;
                }
                if (zk0Var.b == zk0Var.c && this.d < this.a) {
                    jv0 jv0Var = new jv0((uz5) this.b.b());
                    jv0[] jv0VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    jv0VarArr[i3] = jv0Var;
                    zk0Var.a(jv0Var);
                }
                int i4 = zk0Var.b;
                if (i4 == zk0Var.c) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                Object[] objArr = (Object[]) zk0Var.e;
                Object obj2 = objArr[i4];
                objArr[i4] = null;
                zk0Var.b = (i4 + 1) & zk0Var.d;
                jv0 jv0Var2 = (jv0) obj2;
                reentrantLock.unlock();
                return jv0Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.g.d();
            throw th2;
        }
    }

    public final void b() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (jv0 jv0Var : this.f) {
                if (jv0Var != null) {
                    jv0Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void c(StringBuilder sb) {
        zk0 zk0Var = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            fp3 fp3VarR = o90.r();
            int i = (zk0Var.c - zk0Var.b) & zk0Var.d;
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 >= 0) {
                    int i3 = zk0Var.c;
                    int i4 = zk0Var.b;
                    int i5 = zk0Var.d;
                    if (i2 < ((i3 - i4) & i5)) {
                        Object obj = ((Object[]) zk0Var.e)[(i4 + i2) & i5];
                        obj.getClass();
                        fp3VarR.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            fp3 fp3VarL = o90.l(fp3VarR);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + Math.max(ur.a.getIntVolatile(this.g, x96.q), 0) + ", ");
            sb.append("queue=(size=" + fp3VarL.a() + ")[" + on0.s0(fp3VarL, null, null, null, null, 63) + "], ");
            sb.append(")");
            sb.append('\n');
            jv0[] jv0VarArr = this.f;
            int length = jv0VarArr.length;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                jv0 jv0Var = jv0VarArr[i7];
                i6++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i6);
                sb2.append("] - ");
                sb2.append(jv0Var != null ? jv0Var.i.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (jv0Var != null) {
                    jv0Var.h(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(jv0 jv0Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.a(jv0Var);
            reentrantLock.unlock();
            this.g.d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
