package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lf implements View.OnDragListener, nm1 {
    public final qm1 a;
    public final pr b;
    public final kf c;

    public lf() {
        qm1 qm1Var = new qm1();
        qm1Var.n = 0L;
        this.a = qm1Var;
        this.b = new pr(0);
        this.c = new kf(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        c81 c81Var = new c81(dragEvent, (byte) 5);
        int action = dragEvent.getAction();
        tf7 tf7Var = tf7.i;
        pr prVar = this.b;
        qm1 qm1Var = this.a;
        switch (action) {
            case 1:
                vs5 vs5Var = new vs5();
                om1 om1Var = new om1(c81Var, qm1Var, vs5Var);
                if (om1Var.invoke(qm1Var) == tf7Var) {
                    dk6.s(qm1Var, om1Var);
                }
                boolean z = vs5Var.i;
                jr jrVar = new jr(prVar);
                while (jrVar.hasNext()) {
                    ((qm1) jrVar.next()).n0();
                }
                return z;
            case 2:
                qm1Var.m0(c81Var);
                return false;
            case 3:
                return qm1Var.j0();
            case 4:
                b0 b0Var = new b0(c81Var, (byte) 26);
                if (b0Var.invoke(qm1Var) == tf7Var) {
                    dk6.s(qm1Var, b0Var);
                }
                prVar.clear();
                return false;
            case 5:
                qm1Var.k0();
                return false;
            case 6:
                qm1Var.l0();
                return false;
            default:
                return false;
        }
    }
}
