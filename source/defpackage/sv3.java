package defpackage;

import com.auditive.app.data.lyrics.e;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sv3 {
    public final hw4 a;
    public final e b;

    public sv3(hw4 hw4Var, e eVar) {
        hw4Var.getClass();
        eVar.getClass();
        this.a = hw4Var;
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, dy0 dy0Var) {
        rv3 rv3Var;
        if (dy0Var instanceof rv3) {
            rv3Var = (rv3) dy0Var;
            int i = rv3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                rv3Var.n = i - Integer.MIN_VALUE;
            } else {
                rv3Var = new rv3(this, dy0Var);
            }
        } else {
            rv3Var = new rv3(this, dy0Var);
        }
        Object objS = rv3Var.i;
        int i2 = rv3Var.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(str);
                xn0Var.A("User-Agent", "LastWave-Android/1.0 (https://github.com/clash-projects/lastwave)");
                xn0Var.A("Accept", "*/*");
                xn0Var.u();
                vn vnVarM = xn0Var.m();
                hw4 hw4Var = this.a;
                hw4Var.getClass();
                yp5 yp5Var = new yp5(hw4Var, vnVarM);
                rv3Var.n = 1;
                objS = y91.s(yp5Var, rv3Var);
                vz0 vz0Var = vz0.i;
                if (objS == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objS);
            }
            return (String) objS;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
