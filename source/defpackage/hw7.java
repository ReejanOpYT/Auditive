package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hw7 {
    public final o63 a;

    static {
        Set set = o63.s;
    }

    public hw7(o63 o63Var) {
        o63Var.getClass();
        this.a = o63Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(String str, dy0 dy0Var) {
        fw7 fw7Var;
        String string;
        if (dy0Var instanceof fw7) {
            fw7Var = (fw7) dy0Var;
            int i = fw7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                fw7Var.n = i - Integer.MIN_VALUE;
            } else {
                fw7Var = new fw7(this, dy0Var);
            }
        } else {
            fw7Var = new fw7(this, dy0Var);
        }
        Object objU = fw7Var.i;
        int i2 = fw7Var.n;
        try {
            if (i2 == 0) {
                mt.R(objU);
                if (str != null && (string = wv6.I0(str).toString()) != null) {
                    if (wv6.f0(string)) {
                        string = null;
                    }
                    if (string != null) {
                        o63 o63Var = this.a;
                        fw7Var.n = 1;
                        objU = o63Var.u(string, fw7Var);
                        vz0 vz0Var = vz0.i;
                        if (objU == vz0Var) {
                            return vz0Var;
                        }
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objU);
            List<Pair> list = (List) objU;
            if (list != null) {
                ArrayList arrayList = new ArrayList(pn0.S(list, 10));
                for (Pair pair : list) {
                    arrayList.add(new yv3(((Number) pair.i).longValue(), 0L, (String) pair.m, (List) null, 58));
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, dy0 dy0Var) {
        gw7 gw7Var;
        String string;
        if (dy0Var instanceof gw7) {
            gw7Var = (gw7) dy0Var;
            int i = gw7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                gw7Var.n = i - Integer.MIN_VALUE;
            } else {
                gw7Var = new gw7(this, dy0Var);
            }
        } else {
            gw7Var = new gw7(this, dy0Var);
        }
        Object objQ = gw7Var.i;
        int i2 = gw7Var.n;
        try {
            if (i2 == 0) {
                mt.R(objQ);
                if (str != null && (string = wv6.I0(str).toString()) != null) {
                    if (wv6.f0(string)) {
                        string = null;
                    }
                    if (string != null) {
                        o63 o63Var = this.a;
                        gw7Var.n = 1;
                        objQ = o63Var.q(string, gw7Var);
                        vz0 vz0Var = vz0.i;
                        if (objQ == vz0Var) {
                            return vz0Var;
                        }
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objQ);
            return (String) objQ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }
}
