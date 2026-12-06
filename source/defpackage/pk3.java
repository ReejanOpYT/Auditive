package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pk3 {
    public final sf2 a;
    public eg1 c;
    public int f;
    public final dm0 b = new dm0((byte) 19);
    public int d = -1;
    public int e = -1;

    public pk3(sf2 sf2Var) {
        this.a = sf2Var;
    }

    public final ok3 a(int i, long j, boolean z, sf2 sf2Var) {
        eg1 eg1Var = this.c;
        if (eg1Var == null) {
            return rq1.a;
        }
        wj5 wj5Var = (wj5) eg1Var.o;
        boolean z2 = wj5Var instanceof qh;
        sj5 sj5Var = new sj5(eg1Var, i, this.b, sf2Var);
        sj5Var.d = new dw0(j);
        if (!z2) {
            wj5Var.a(sj5Var);
        } else if (z) {
            qh qhVar = (qh) wj5Var;
            qhVar.m.add(new nk5(1, sj5Var));
            if (!qhVar.n) {
                qhVar.n = true;
                qhVar.i.post(qhVar);
            }
        } else {
            qh qhVar2 = (qh) wj5Var;
            qhVar2.m.add(new nk5(0, sj5Var));
            if (!qhVar2.n) {
                qhVar2.n = true;
                qhVar2.i.post(qhVar2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return sj5Var;
    }
}
