package defpackage;

import java.io.Closeable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface uw2 extends uz0, Closeable {
    Object execute(ly2 ly2Var, cy0 cy0Var);

    zw2 getConfig();

    default Set getSupportedCapabilities() {
        return wt1.i;
    }

    void install(nw2 nw2Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    default Object l(ly2 ly2Var, dy0 dy0Var) {
        sw2 sw2Var;
        if (dy0Var instanceof sw2) {
            sw2Var = (sw2) dy0Var;
            int i = sw2Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sw2Var.o = i - Integer.MIN_VALUE;
            } else {
                sw2Var = new sw2(this, dy0Var);
            }
        } else {
            sw2Var = new sw2(this, dy0Var);
        }
        Object objR = sw2Var.m;
        int i2 = sw2Var.o;
        cy0 cy0Var = null;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(objR);
            px6 px6Var = ly2Var.e;
            sw2Var.i = ly2Var;
            sw2Var.o = 1;
            qz0 qz0Var = cx2.a;
            hc3 hc3Var = new hc3(px6Var);
            objR = getCoroutineContext().R(hc3Var).R(cx2.a);
            fc3 fc3Var = (fc3) sw2Var.getContext().T(yr1.v);
            if (fc3Var != null) {
                hc3Var.W(new mh(fc3Var.n(new mh(hc3Var, (byte) 8), true, true), (byte) 7));
            }
            if (objR != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(objR);
                return objR;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ly2Var = sw2Var.i;
        mt.R(objR);
        lz0 lz0Var = (lz0) objR;
        db1 db1VarN = ua3.n(this, lz0Var.R(new fg3(lz0Var)), new s41((Object) this, (Object) ly2Var, cy0Var, (byte) 15), 2);
        sw2Var.i = null;
        sw2Var.o = 2;
        Object objU = db1VarN.u(sw2Var);
        return objU == obj ? obj : objU;
    }
}
