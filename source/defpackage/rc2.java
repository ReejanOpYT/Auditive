package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc2 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float i;
    public final int m;
    public final int n;
    public final View o;
    public qc2 p;
    public qc2 q;
    public boolean r;
    public int s;
    public final int[] t = new int[2];

    public rc2(View view) {
        this.o = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.i = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.m = tapTimeout;
        this.n = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        qc2 qc2Var = this.q;
        View view = this.o;
        if (qc2Var != null) {
            view.removeCallbacks(qc2Var);
        }
        qc2 qc2Var2 = this.p;
        if (qc2Var2 != null) {
            view.removeCallbacks(qc2Var2);
        }
    }

    public abstract il6 b();

    public abstract boolean c();

    public boolean d() {
        il6 il6VarB = b();
        if (il6VarB == null || !il6VarB.b()) {
            return true;
        }
        il6VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        lq1 lq1VarJ;
        boolean z2 = this.r;
        View view2 = this.o;
        if (z2) {
            il6 il6VarB = b();
            if (il6VarB != null && il6VarB.b() && (lq1VarJ = il6VarB.j()) != null && lq1VarJ.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.t;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                lq1VarJ.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = lq1VarJ.b(motionEventObtainNoHistory, this.s);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.s = motionEvent.getPointerId(0);
                    qc2 qc2Var = this.p;
                    if (qc2Var == null) {
                        qc2Var = new qc2(this, (byte) 0);
                        this.p = qc2Var;
                    }
                    view2.postDelayed(qc2Var, this.m);
                    qc2 qc2Var2 = this.q;
                    if (qc2Var2 == null) {
                        qc2Var2 = new qc2(this, (byte) 1);
                        this.q = qc2Var2;
                    }
                    view2.postDelayed(qc2Var2, this.n);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.s);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.i;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.r = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.r = false;
        this.s = -1;
        qc2 qc2Var = this.p;
        if (qc2Var != null) {
            this.o.removeCallbacks(qc2Var);
        }
    }
}
