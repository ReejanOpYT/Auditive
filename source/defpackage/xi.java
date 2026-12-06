package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xi implements pf4 {
    public final /* synthetic */ byte i;
    public final Object m;
    public final Object n;

    public xi(qf2 qf2Var) {
        this.i = (byte) 1;
        this.m = qf2Var;
        this.n = new xn0((byte) 2);
    }

    @Override // defpackage.lz0
    public final Object C(Object obj, gg2 gg2Var) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return gg2Var.invoke(obj, this);
    }

    @Override // defpackage.lz0
    public final lz0 E(kz0 kz0Var) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return kh7.D(this, kz0Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // defpackage.pf4
    public final Object M(sf2 sf2Var, cy0 cy0Var) {
        l55 l55Var;
        boolean z;
        Object objR;
        byte b = 1;
        switch (this.i) {
            case 0:
                vi viVar = (vi) this.n;
                me0 me0Var = new me0(1, zc1.I(cy0Var));
                me0Var.t();
                wi wiVar = new wi(me0Var, this, sf2Var);
                if (ua3.m(viVar.n, (Choreographer) this.m)) {
                    synchronized (viVar.p) {
                        viVar.r.add(wiVar);
                        if (!viVar.u) {
                            viVar.u = true;
                            viVar.n.postFrameCallback(viVar.v);
                        }
                        break;
                    }
                    me0Var.v(new t8((Object) viVar, (Object) wiVar, (byte) 3));
                } else {
                    ((Choreographer) this.m).postFrameCallback(wiVar);
                    me0Var.v(new t8((Object) this, (Object) wiVar, (byte) 4));
                }
                return me0Var.r();
            case 1:
                me0 me0Var2 = new me0(1, zc1.I(cy0Var));
                me0Var2.t();
                xn0 xn0Var = (xn0) this.n;
                n80 n80Var = new n80();
                n80Var.a = me0Var2;
                n80Var.b = sf2Var;
                me0Var2.v(new mh(xn0Var.h(n80Var, (qf2) this.m), b));
                return me0Var2.r();
            default:
                if (cy0Var instanceof l55) {
                    l55Var = (l55) cy0Var;
                    int i = l55Var.o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        l55Var.o = i - Integer.MIN_VALUE;
                    } else {
                        l55Var = new l55(this, cy0Var);
                    }
                } else {
                    l55Var = new l55(this, cy0Var);
                }
                Object obj = l55Var.m;
                vz0 vz0Var = vz0.i;
                int i2 = l55Var.o;
                if (i2 == 0) {
                    mt.R(obj);
                    eg1 eg1Var = (eg1) this.n;
                    l55Var.i = sf2Var;
                    l55Var.o = 1;
                    synchronized (eg1Var.n) {
                        z = eg1Var.i;
                    }
                    if (z) {
                        objR = Unit.a;
                    } else {
                        me0 me0Var3 = new me0(1, zc1.I(l55Var));
                        me0Var3.t();
                        synchronized (eg1Var.n) {
                            ((ArrayList) eg1Var.m).add(me0Var3);
                        }
                        me0Var3.v(new sl2((Object) eg1Var, (Object) me0Var3, (byte) 6));
                        objR = me0Var3.r();
                        if (objR != vz0Var) {
                            objR = Unit.a;
                        }
                    }
                    if (objR != vz0Var) {
                    }
                    return vz0Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        mt.R(obj);
                        return obj;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sf2Var = l55Var.i;
                mt.R(obj);
                pf4 pf4Var = (pf4) this.m;
                l55Var.i = null;
                l55Var.o = 2;
                Object objM = pf4Var.M(sf2Var, l55Var);
                if (objM != vz0Var) {
                    return objM;
                }
                return vz0Var;
        }
    }

    @Override // defpackage.lz0
    public final lz0 R(lz0 lz0Var) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return kh7.G(this, lz0Var);
    }

    @Override // defpackage.lz0
    public final jz0 T(kz0 kz0Var) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return kh7.t(this, kz0Var);
    }

    public xi(pf4 pf4Var) {
        this.i = (byte) 2;
        this.m = pf4Var;
        this.n = new eg1();
    }

    public xi(Choreographer choreographer, vi viVar) {
        this.i = (byte) 0;
        this.m = choreographer;
        this.n = viVar;
    }
}
