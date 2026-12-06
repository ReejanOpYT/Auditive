package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import defpackage.cr4;
import defpackage.fd1;
import defpackage.fx5;
import defpackage.gx5;
import defpackage.z20;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends fx5> {
    public static final /* synthetic */ int k = 0;
    public gx5 e;
    public fx5 g;
    public volatile boolean h;
    public boolean i;
    public boolean j;
    public final Object a = new Object();
    public final CountDownLatch c = new CountDownLatch(1);
    public final ArrayList d = new ArrayList();
    public final AtomicReference f = new AtomicReference();
    public final z20 b = new z20(Looper.getMainLooper(), (byte) 1);

    public BasePendingResult() {
        new WeakReference(null);
    }

    public final void a() {
        synchronized (this.a) {
            try {
                if (!this.i && !this.h) {
                    this.i = true;
                    h(b(Status.r));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract fx5 b(Status status);

    public final void c(Status status) {
        synchronized (this.a) {
            try {
                if (!d()) {
                    e(b(status));
                    this.j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        return this.c.getCount() == 0;
    }

    public final void e(fx5 fx5Var) {
        synchronized (this.a) {
            try {
                if (this.j || this.i) {
                    return;
                }
                d();
                fd1.q("Results have already been set", !d());
                fd1.q("Result has already been consumed", !this.h);
                h(fx5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(gx5 gx5Var) {
        boolean z;
        synchronized (this.a) {
            try {
                fd1.q("Result has already been consumed.", !this.h);
                synchronized (this.a) {
                    z = this.i;
                }
                if (z) {
                    return;
                }
                if (d()) {
                    z20 z20Var = this.b;
                    z20Var.sendMessage(z20Var.obtainMessage(1, new Pair(gx5Var, g())));
                } else {
                    this.e = gx5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final fx5 g() {
        fx5 fx5Var;
        synchronized (this.a) {
            fd1.q("Result has already been consumed.", !this.h);
            fd1.q("Result is not ready.", d());
            fx5Var = this.g;
            this.g = null;
            this.e = null;
            this.h = true;
        }
        if (this.f.getAndSet(null) == null) {
            fd1.o(fx5Var);
            return fx5Var;
        }
        cr4.a();
        return null;
    }

    public final void h(fx5 fx5Var) {
        this.g = fx5Var;
        fx5Var.getClass();
        this.c.countDown();
        if (this.i) {
            this.e = null;
        } else {
            gx5 gx5Var = this.e;
            if (gx5Var != null) {
                z20 z20Var = this.b;
                z20Var.removeMessages(2);
                z20Var.sendMessage(z20Var.obtainMessage(1, new Pair(gx5Var, g())));
            }
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            cr4.a();
        }
    }
}
