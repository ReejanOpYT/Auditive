package defpackage;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mv4 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ov4 m;
    public final /* synthetic */ jc6 n;
    public final /* synthetic */ up1 o;

    public /* synthetic */ mv4(ov4 ov4Var, up1 up1Var, jc6 jc6Var) {
        this.i = (byte) 2;
        this.m = ov4Var;
        this.o = up1Var;
        this.n = jc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        Pair pair;
        byte b = this.i;
        jc6 jc6Var = this.n;
        up1 up1Var = this.o;
        ov4 ov4Var = this.m;
        switch (b) {
            case 0:
                xp1 xp1Var = ov4Var.e;
                try {
                    Map mapE = up1Var.e();
                    if (mapE == null) {
                        pair = null;
                    } else {
                        long j2 = -9223372036854775807L;
                        try {
                            String str = (String) mapE.get("LicenseDurationRemaining");
                            j = str != null ? Long.parseLong(str) : -9223372036854775807L;
                            break;
                        } catch (NumberFormatException unused) {
                        }
                        Long lValueOf = Long.valueOf(j);
                        try {
                            String str2 = (String) mapE.get("PlaybackDurationRemaining");
                            if (str2 != null) {
                                j2 = Long.parseLong(str2);
                            }
                            break;
                        } catch (NumberFormatException unused2) {
                        }
                        pair = new Pair(lValueOf, Long.valueOf(j2));
                    }
                    pair.getClass();
                    jc6Var.j(pair);
                    break;
                } catch (Throwable th) {
                    try {
                        jc6Var.k(th);
                    } finally {
                        up1Var.d(xp1Var);
                    }
                    break;
                }
                return;
            case 1:
                xp1 xp1Var2 = ov4Var.e;
                try {
                    jc6Var.j(up1Var.h());
                    break;
                } catch (Throwable th2) {
                    try {
                        jc6Var.k(th2);
                    } finally {
                        up1Var.d(xp1Var2);
                    }
                    break;
                }
                return;
            default:
                g71 g71Var = ov4Var.b;
                xp1 xp1Var3 = ov4Var.e;
                try {
                    tp1 tp1VarJ = up1Var.j();
                    if (up1Var.g() == 1) {
                        up1Var.d(xp1Var3);
                        g71Var.a();
                    }
                    jc6Var.j(tp1VarJ);
                    return;
                } catch (Throwable th3) {
                    jc6Var.k(th3);
                    up1Var.d(xp1Var3);
                    g71Var.a();
                    return;
                }
        }
    }

    public /* synthetic */ mv4(ov4 ov4Var, jc6 jc6Var, up1 up1Var, byte b) {
        this.i = b;
        this.m = ov4Var;
        this.n = jc6Var;
        this.o = up1Var;
    }
}
