package defpackage;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aw {
    public static final ArrayDeque g = new ArrayDeque();
    public static final Object h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public yv c;
    public final AtomicReference d;
    public final lu0 e;
    public boolean f;

    public aw(MediaCodec mediaCodec, HandlerThread handlerThread) {
        lu0 lu0Var = new lu0();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = lu0Var;
        this.d = new AtomicReference();
    }

    public static zv b() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new zv();
                }
                return (zv) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f) {
            try {
                yv yvVar = this.c;
                yvVar.getClass();
                yvVar.removeCallbacksAndMessages(null);
                lu0 lu0Var = this.e;
                lu0Var.a();
                yv yvVar2 = this.c;
                yvVar2.getClass();
                yvVar2.obtainMessage(2).sendToTarget();
                synchronized (lu0Var) {
                    while (!lu0Var.a) {
                        lu0Var.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }
}
