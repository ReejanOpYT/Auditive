package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pp7 {
    public Interpolator c;
    public qp7 d;
    public boolean e;
    public long b = -1;
    public final op7 f = new op7(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (this.e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((np7) it.next()).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        for (np7 np7Var : this.a) {
            long j = this.b;
            if (j >= 0) {
                np7Var.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) np7Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                np7Var.d(this.f);
            }
            View view2 = (View) np7Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
