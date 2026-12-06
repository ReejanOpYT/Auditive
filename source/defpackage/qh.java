package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qh implements wj5, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long s;
    public final View i;
    public boolean n;
    public boolean q;
    public long r;
    public final PriorityQueue m = new PriorityQueue(11, new ph((byte) 0));
    public final Choreographer o = Choreographer.getInstance();
    public final hx6 p = new hx6();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public qh(View view) {
        float refreshRate;
        this.i = view;
        if (s == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            s = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.q = true;
        }
    }

    @Override // defpackage.wj5
    public final void a(sj5 sj5Var) {
        this.m.add(new nk5(1, sj5Var));
        if (this.n) {
            return;
        }
        this.n = true;
        this.i.post(this);
    }

    public final boolean b() {
        hx6 hx6Var = this.p;
        long jA = hx6Var.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.m;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((nk5) objPeek).b.c(hx6Var)) {
                priorityQueue.poll();
                z = false;
            }
            hx6Var.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.q) {
            this.r = j;
            this.i.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.q = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.q = false;
        this.i.removeCallbacks(this);
        this.o.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.m;
        if (!priorityQueue.isEmpty() && this.n && this.q) {
            View view = this.i;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * s) + nanos;
                hx6 hx6Var = this.p;
                hx6Var.a = z;
                hx6Var.b = Math.max(this.r, nanos) + s;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (hx6Var.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.o.postFrameCallback(this);
                } else {
                    this.n = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.n = false;
    }
}
