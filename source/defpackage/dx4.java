package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dx4 {
    public final Runnable a;
    public final hr b = new hr();
    public vw4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public dx4(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallbackA = ax4.a.a(new ww4(this, (byte) 0), new ww4(this, (byte) 1), new xw4(this, (byte) 0), new xw4(this, (byte) 1));
            } else {
                onBackInvokedCallbackA = yw4.a.a(new xw4(this, (byte) 2));
            }
            this.d = onBackInvokedCallbackA;
        }
    }

    public final void a(ym3 ym3Var, vw4 vw4Var) {
        ym3Var.getClass();
        vw4Var.getClass();
        ts0 ts0VarH = ym3Var.h();
        if (ts0VarH.p() == pm3.i) {
            return;
        }
        vw4Var.b.add(new bx4(this, ts0VarH, vw4Var));
        e();
        vw4Var.c = new cq4(0, this, dx4.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 7);
    }

    public final void b() {
        Object objPrevious;
        vw4 vw4Var = this.c;
        if (vw4Var == null) {
            hr hrVar = this.b;
            ListIterator<E> listIterator = hrVar.listIterator(hrVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((vw4) objPrevious).a);
            vw4Var = (vw4) objPrevious;
        }
        this.c = null;
        if (vw4Var != null) {
            vw4Var.a();
        }
    }

    public final void c() {
        Object objPrevious;
        vw4 vw4Var = this.c;
        if (vw4Var == null) {
            hr hrVar = this.b;
            ListIterator listIterator = hrVar.listIterator(hrVar.a());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((vw4) objPrevious).a);
            vw4Var = (vw4) objPrevious;
        }
        this.c = null;
        if (vw4Var != null) {
            vw4Var.b();
        } else {
            this.a.run();
        }
    }

    public final void d(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        yw4 yw4Var = yw4.a;
        if (z && !this.f) {
            yw4Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            yw4Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void e() {
        boolean z = this.g;
        boolean z2 = false;
        hr hrVar = this.b;
        if (hrVar == null || !hrVar.isEmpty()) {
            Iterator it = hrVar.iterator();
            while (it.hasNext()) {
                if (((vw4) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z2);
    }
}
