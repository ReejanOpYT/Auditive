package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 implements ScrollCaptureCallback {
    public final k96 a;
    public final g83 b;
    public final yw0 c;
    public final ae d;
    public final jc0 e;
    public final pu2 f;

    public qs0(k96 k96Var, g83 g83Var, jc0 jc0Var, yw0 yw0Var, ae aeVar) {
        this.a = k96Var;
        this.b = g83Var;
        this.c = yw0Var;
        this.d = aeVar;
        this.e = new jc0(jc0Var.m.R(ie1.m));
        this.f = new pu2(g83Var.b(), new ps0(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, g83 g83Var, dy0 dy0Var) {
        os0 os0Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSession2;
        int i3;
        g83 g83Var2;
        int i4;
        int iM;
        int iM2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (dy0Var instanceof os0) {
            os0Var = (os0) dy0Var;
            int i7 = os0Var.r;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                os0Var.r = i7 - Integer.MIN_VALUE;
            } else {
                os0Var = new os0(this, dy0Var);
            }
        } else {
            os0Var = new os0(this, dy0Var);
        }
        Object obj = os0Var.p;
        int i8 = os0Var.r;
        pu2 pu2Var = this.f;
        vz0 vz0Var = vz0.i;
        if (i8 == 0) {
            mt.R(obj);
            i = g83Var.b;
            i2 = g83Var.d;
            os0Var.i = scrollCaptureSession;
            os0Var.m = g83Var;
            os0Var.n = i;
            os0Var.o = i2;
            os0Var.r = 1;
            if (i > i2) {
                pu2Var.getClass();
                throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
            }
            int i9 = i2 - i;
            int i10 = pu2Var.a;
            if (i9 > i10) {
                ed0.d(oj5.k("Expected range (", i9, ") to be ≤ viewportSize=", i10));
                return null;
            }
            Object objB = pu2Var.b((((i9 / 2) + i) - (i10 / 2)) - pu2Var.b, os0Var);
            Object obj2 = Unit.a;
            if (objB != vz0Var) {
                objB = obj2;
            }
            if (objB == vz0Var) {
                obj2 = objB;
            }
            if (obj2 != vz0Var) {
            }
            return vz0Var;
        }
        if (i8 == 1) {
            int i11 = os0Var.o;
            int i12 = os0Var.n;
            g83 g83Var3 = os0Var.m;
            ScrollCaptureSession scrollCaptureSession3 = (ScrollCaptureSession) os0Var.i;
            mt.R(obj);
            i = i12;
            g83Var = g83Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSession3;
        } else {
            if (i8 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = os0Var.o;
            i4 = os0Var.n;
            g83Var2 = os0Var.m;
            scrollCaptureSession2 = (ScrollCaptureSession) os0Var.i;
            mt.R(obj);
        }
        iM = zc1.m(i4 - u14.D(pu2Var.b), 0, pu2Var.a);
        iM2 = zc1.m(i3 - u14.D(pu2Var.b), 0, pu2Var.a);
        i5 = g83Var2.a;
        i6 = g83Var2.c;
        if (iM == iM2) {
            return g83.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM);
            g83 g83Var4 = this.b;
            canvasLockHardwareCanvas.translate(-g83Var4.a, -g83Var4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iD = u14.D(pu2Var.b);
            return new g83(i5, iM + iD, i6, iM2 + iD);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        o70 o70Var = new o70((byte) 20);
        os0Var.i = scrollCaptureSession;
        os0Var.m = g83Var;
        os0Var.n = i;
        os0Var.o = i2;
        os0Var.r = 2;
        if (y91.E(os0Var.getContext()).M(o70Var, os0Var) != vz0Var) {
            scrollCaptureSession2 = scrollCaptureSession;
            i3 = i2;
            g83Var2 = g83Var;
            i4 = i;
            iM = zc1.m(i4 - u14.D(pu2Var.b), 0, pu2Var.a);
            iM2 = zc1.m(i3 - u14.D(pu2Var.b), 0, pu2Var.a);
            i5 = g83Var2.a;
            i6 = g83Var2.c;
            if (iM == iM2) {
                return g83.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM);
            g83 g83Var5 = this.b;
            canvasLockHardwareCanvas.translate(-g83Var5.a, -g83Var5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iD2 = u14.D(pu2Var.b);
            return new g83(i5, iM + iD2, i6, iM2 + iD2);
        }
        return vz0Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        ua3.Y(this.e, qt4.m, null, new s(this, runnable, null, (byte) 23), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        rt6 rt6VarY = ua3.Y(this.e, null, null, new c6(this, scrollCaptureSession, rect, consumer, null, (byte) 9), 3);
        rt6VarY.W(new b0(cancellationSignal, (byte) 20));
        cancellationSignal.setOnCancelListener(new rs0(rt6VarY, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(y81.S(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((r35) this.c.b).setValue(Boolean.TRUE);
        runnable.run();
    }
}
