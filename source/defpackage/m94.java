package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m94 {
    public static final k94 Companion = new k94();
    public static final gt5 b;
    public static final gt5 c;
    public static final gt5 d;
    public static final gt5 e;
    public final hw4 a;

    static {
        ht5 ht5Var = ht5.IGNORE_CASE;
        b = new gt5("href=[\"'](/lrc/maker/download/[^\"']+)[\"']", ht5Var);
        c = new gt5("id=[\"']lrc_[^\"']*_details[\"'][^>]*>(.*?)</span>", qr.m0(new ht5[]{ht5Var, ht5.DOT_MATCHES_ALL}));
        d = new gt5("(?i)<br\\s*/?>");
        e = new gt5("<[^>]+>");
    }

    public m94(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, dy0 dy0Var) {
        l94 l94Var;
        if (dy0Var instanceof l94) {
            l94Var = (l94) dy0Var;
            int i = l94Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                l94Var.n = i - Integer.MIN_VALUE;
            } else {
                l94Var = new l94(this, dy0Var);
            }
        } else {
            l94Var = new l94(this, dy0Var);
        }
        Object objS = l94Var.i;
        int i2 = l94Var.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(str);
                xn0Var.A("User-Agent", "LastWave-Android/1.0 (https://github.com/clash-projects/lastwave)");
                xn0Var.A("Accept", "text/html,application/xhtml+xml;q=0.9,*/*;q=0.8");
                xn0Var.u();
                vn vnVarM = xn0Var.m();
                hw4 hw4Var = this.a;
                hw4Var.getClass();
                yp5 yp5Var = new yp5(hw4Var, vnVarM);
                l94Var.n = 1;
                objS = y91.s(yp5Var, l94Var);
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
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return null;
        }
    }
}
