package defpackage;

import android.content.res.TypedArray;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nw2 implements uz0, Closeable {
    public static final /* synthetic */ long v = ur.a.objectFieldOffset(nw2.class.getDeclaredField("closed"));
    private volatile /* synthetic */ int closed;
    public final uw2 i;
    public final hc3 m;
    public final lz0 n;
    public final dy2 o;
    public final dy2 p;
    public final dy2 q;
    public final dy2 r;
    public final ku0 s;
    public final c81 t;
    public final rw2 u;

    public nw2(uw2 uw2Var, rw2 rw2Var, boolean z) {
        uw2Var.getClass();
        this.i = uw2Var;
        this.closed = 0;
        lz0 coroutineContext = uw2Var.getCoroutineContext();
        yr1 yr1Var = yr1.v;
        hc3 hc3Var = new hc3((fc3) coroutineContext.T(yr1Var));
        this.m = hc3Var;
        this.n = uw2Var.getCoroutineContext().R(hc3Var);
        this.o = new dy2(new oh1[]{dy2.i, dy2.j, dy2.k, dy2.l, dy2.m}, (byte) 1);
        byte b = 2;
        this.p = new dy2(new oh1[]{dy2.n, dy2.o, dy2.p, dy2.q, dy2.r}, b);
        oh1 oh1Var = dy2.s;
        oh1 oh1Var2 = dy2.t;
        oh1 oh1Var3 = dy2.u;
        oh1 oh1Var4 = dy2.v;
        oh1 oh1Var5 = dy2.w;
        oh1[] oh1VarArr = {oh1Var, oh1Var2, oh1Var3, oh1Var4, oh1Var5};
        byte b2 = 3;
        dy2 dy2Var = new dy2(oh1VarArr, b2);
        this.q = dy2Var;
        this.r = new dy2(new oh1[]{dy2.f, dy2.g, dy2.h}, (byte) 0);
        this.s = fu4.F(true);
        uw2Var.getConfig();
        this.t = new c81((byte) 9);
        rw2 rw2Var2 = new rw2();
        this.u = rw2Var2;
        uw2Var.install(this);
        cy0 cy0Var = null;
        dy2Var.f(oh1Var5, new p7(this, cy0Var, b));
        byte b3 = 25;
        rw2Var2.a(oy2.b, new l32(b3));
        rw2Var2.a(c60.c, new l32(b3));
        rw2Var2.a(xh1.d, new l32(b3));
        rw2Var2.c.put("DefaultTransformers", new l32((byte) 24));
        rw2Var2.a(gz2.b, new l32(b3));
        dm0 dm0Var = lw2.b;
        rw2Var2.a(dm0Var, new l32(b3));
        if (rw2Var.e) {
            rw2Var2.a(iy2.d, new l32(b3));
        }
        rw2Var2.e = rw2Var.e;
        rw2Var2.a.putAll(rw2Var.a);
        rw2Var2.b.putAll(rw2Var.b);
        rw2Var2.c.putAll(rw2Var.c);
        rw2Var2.a(by2.b, new l32(b3));
        pw pwVar = k91.a;
        rw2Var2.a(dm0Var, new yy0(rw2Var2));
        Iterator it = rw2Var2.a.values().iterator();
        while (it.hasNext()) {
            ((sf2) it.next()).invoke(this);
        }
        Iterator it2 = rw2Var2.c.values().iterator();
        while (it2.hasNext()) {
            ((sf2) it2.next()).invoke(this);
        }
        this.p.f(dy2.n, new zb(this, cy0Var, b2));
        if (z) {
            if (uw2Var instanceof ww2) {
                ww2.clientRefCount$FU$internal.incrementAndGet((ww2) uw2Var);
            }
            jz0 jz0VarT = this.n.T(yr1Var);
            jz0VarT.getClass();
            ((fc3) jz0VarT).W(new as1(uw2Var, (byte) 8));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ky2 ky2Var, dy0 dy0Var) {
        mw2 mw2Var;
        if (dy0Var instanceof mw2) {
            mw2Var = (mw2) dy0Var;
            int i = mw2Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mw2Var.n = i - Integer.MIN_VALUE;
            } else {
                mw2Var = new mw2(this, dy0Var);
            }
        } else {
            mw2Var = new mw2(this, dy0Var);
        }
        Object objA = mw2Var.i;
        int i2 = mw2Var.n;
        if (i2 == 0) {
            mt.R(objA);
            this.t.y(l13.g, ky2Var);
            Object obj = ky2Var.d;
            mw2Var.n = 1;
            objA = this.o.a(ky2Var, obj, mw2Var);
            vz0 vz0Var = vz0.i;
            if (objA == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objA);
        }
        objA.getClass();
        return (pw2) objA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        if (ur.a.compareAndSwapInt(this, v, 0, 1)) {
            qw qwVar = (qw) this.s.a(ex2.a);
            for (pw pwVar : on0.S0(((ku0) qwVar).c().keySet())) {
                pwVar.getClass();
                Object objA = qwVar.a(pwVar);
                if (objA instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objA;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        if (!(autoCloseable instanceof TypedArray)) {
                            cr4.m();
                            return;
                        }
                        ((TypedArray) autoCloseable).recycle();
                    }
                }
            }
            this.m.r0();
        }
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.n;
    }

    public final String toString() {
        return "HttpClient[" + this.i + ']';
    }
}
