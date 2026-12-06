package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g75 extends Surface {
    public static int o;
    public static boolean p;
    public final boolean i;
    public final f75 m;
    public boolean n;

    public g75(f75 f75Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.m = f75Var;
        this.i = z;
    }

    public static synchronized boolean a(Context context) {
        int i;
        try {
            if (!p) {
                int i2 = nl7.a;
                if ((i2 >= 24 && (i2 >= 26 || !("samsung".equals(nl7.c) || "XT1650".equals(nl7.d))) && (i2 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance"))) ? cm2.l("EGL_EXT_protected_content") : false) {
                    i = (i2 < 17 || !cm2.l("EGL_KHR_surfaceless_context")) ? 2 : 1;
                } else {
                    i = 0;
                }
                o = i;
                p = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return o != 0;
    }

    public static g75 b(Context context, boolean z) {
        boolean z2 = false;
        l5.j(!z || a(context));
        f75 f75Var = new f75("ExoPlayer:PlaceholderSurface");
        int i = z ? o : 0;
        f75Var.start();
        Handler handler = new Handler(f75Var.getLooper(), f75Var);
        f75Var.m = handler;
        f75Var.i = new lr1(handler);
        synchronized (f75Var) {
            f75Var.m.obtainMessage(1, i, 0).sendToTarget();
            while (f75Var.p == null && f75Var.o == null && f75Var.n == null) {
                try {
                    f75Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = f75Var.o;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = f75Var.n;
        if (error != null) {
            throw error;
        }
        g75 g75Var = f75Var.p;
        g75Var.getClass();
        return g75Var;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.m) {
            try {
                if (!this.n) {
                    f75 f75Var = this.m;
                    f75Var.m.getClass();
                    f75Var.m.sendEmptyMessage(2);
                    this.n = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
