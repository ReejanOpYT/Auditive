package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.metrolist.innertubex.extraction.PlayerClientDirector;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq4 implements sf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ bq4(oc1 oc1Var) {
        this.i = (byte) 23;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) throws Throwable {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                ((jq4) obj).b = true;
                return unit;
            case 1:
                jq4 jq4Var = (jq4) obj;
                jq4Var.getClass();
                jq4Var.b("splash");
                jq4Var.a(-1);
                jq4Var.e = true;
                jq4Var.f = false;
                return unit;
            case 2:
                jq4 jq4Var2 = (jq4) obj;
                jq4Var2.getClass();
                jq4Var2.b("splash");
                jq4Var2.a(-1);
                jq4Var2.e = true;
                jq4Var2.f = false;
                return unit;
            case 3:
                jq4 jq4Var3 = (jq4) obj;
                jq4Var3.getClass();
                jq4Var3.b("login");
                jq4Var3.a(-1);
                jq4Var3.e = true;
                jq4Var3.f = false;
                return unit;
            case 4:
                return unit;
            case 5:
                pi3 pi3Var = ((at4) obj).a;
                if (pi3Var != null) {
                    pi3Var.b();
                }
                return unit;
            case 6:
                kt4 kt4Var = (kt4) obj;
                ki3 ki3Var = kt4Var.F;
                try {
                    if (kt4Var.m()) {
                        kt4Var.q1(true);
                        break;
                    }
                    return unit;
                } catch (Throwable th) {
                    ki3Var.a0(th);
                    throw null;
                }
            case 7:
                q05 q05Var = ((kt4) obj).e0;
                if (q05Var != null) {
                    ((vn2) q05Var).c();
                }
                return unit;
            case 8:
                ((Long) obj).getClass();
                return unit;
            case 9:
                jv4 jv4Var = (jv4) obj;
                if (jv4Var.m()) {
                    jv4Var.i.onObservedReadsChanged();
                }
                return unit;
            case 10:
                o73 o73Var = (o73) obj;
                o73Var.a = "offset";
                sr srVar = o73Var.c;
                srVar.c(new hm1(2.0f), "x");
                srVar.c(new hm1(-2.0f), "y");
                return unit;
            case 11:
                return unit;
            case 12:
                y55 y55Var = (y55) obj;
                int i = og.a;
                gr1 gr1Var = AndroidCompositionLocals_androidKt.b;
                y55Var.getClass();
                Context context = (Context) l5.O(y55Var, gr1Var);
                jc1 jc1Var = (jc1) l5.O(y55Var, au0.h);
                l05 l05Var = (l05) l5.O(y55Var, m05.a);
                if (l05Var == null) {
                    return null;
                }
                return new qf(context, jc1Var, l05Var.a, l05Var.b);
            case 13:
                ki3 ki3Var2 = (ki3) obj;
                if (ki3Var2.J()) {
                    ki3.V(ki3Var2, false, 7);
                }
                return unit;
            case 14:
                ki3 ki3Var3 = (ki3) obj;
                if (ki3Var3.J()) {
                    ki3.X(ki3Var3, false, 7);
                }
                return unit;
            case 15:
                ki3 ki3Var4 = (ki3) obj;
                if (ki3Var4.J()) {
                    ki3Var4.H();
                }
                return unit;
            case 16:
                ki3 ki3Var5 = (ki3) obj;
                if (ki3Var5.J()) {
                    ki3Var5.W(false);
                }
                return unit;
            case 17:
                ki3 ki3Var6 = (ki3) obj;
                if (ki3Var6.J()) {
                    ki3Var6.W(false);
                }
                return unit;
            case 18:
                ki3 ki3Var7 = (ki3) obj;
                if (ki3Var7.J()) {
                    ki3Var7.U(false);
                }
                return unit;
            case 19:
                ki3 ki3Var8 = (ki3) obj;
                if (ki3Var8.J()) {
                    ki3Var8.U(false);
                }
                return unit;
            case 20:
                obj.getClass();
                return Boolean.valueOf(!((s05) obj).m());
            case 21:
                return unit;
            case 22:
                return unit;
            case 23:
                wb2 wb2Var = (wb2) obj;
                return "'" + wb2Var.b() + "' " + wb2Var.a();
            case 24:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.c = true;
                zc3Var.a = true;
                return unit;
            case 25:
                return PlayerClientDirector.json$lambda$0((zc3) obj);
            case 26:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.85f));
            case 27:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.85f));
            case 28:
                ((Float) obj).getClass();
                return unit;
            default:
                ((jk) obj).getClass();
                return dr7.A(zu1.e(b70.A(160, 6, null), 2).a(zu1.g(b70.x(0.65f, 200.0f, null, 4), 0.7f, 4)), zu1.f(b70.A(160, 6, null), 2).a(zu1.h(b70.A(160, 6, null), 0.7f, 4)));
        }
    }

    public /* synthetic */ bq4(byte b) {
        this.i = b;
    }
}
