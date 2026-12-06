package defpackage;

import com.auditive.app.data.local.db.DownloadedTrackEntity;
import com.kyant.backdrop.DrawBackdropModifierKt;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed1 implements gg2 {
    public final /* synthetic */ byte i;

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj2;
                stackTraceElementArr.getClass();
                try {
                    fc8.o(gt3.r, "Diagnostics", "Main thread stalled for " + jLongValue + "ms", null);
                    ThreadLocal threadLocal = f01.a;
                    g01 g01Var = g01.ANR;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Main thread unresponsive for " + jLongValue + "ms.");
                    sb.append('\n');
                    sb.append('\n');
                    sb.append("--- main thread stack ---");
                    sb.append('\n');
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        sb.append("  at " + stackTraceElement);
                        sb.append('\n');
                    }
                    f01.d(g01Var, null, null, sb.toString(), 6);
                    break;
                } catch (Throwable unused) {
                }
                return unit;
            case 1:
                ((Integer) obj).intValue();
                nk2 nk2Var = (nk2) obj2;
                nk2Var.getClass();
                return nk2Var.b();
            case 2:
                ((Integer) obj2).getClass();
                ec1.F(be1.t0(1), (ct0) obj);
                return unit;
            case 3:
                ((Integer) obj).intValue();
                ri1 ri1Var = (ri1) obj2;
                ri1Var.getClass();
                return g21.A(ri1Var.a, "_", ri1Var.b);
            case 4:
                ((Integer) obj).intValue();
                DownloadedTrackEntity downloadedTrackEntity = (DownloadedTrackEntity) obj2;
                downloadedTrackEntity.getClass();
                return Long.valueOf(downloadedTrackEntity.getId());
            case 5:
                ((Integer) obj).intValue();
                si1 si1Var = (si1) obj2;
                si1Var.getClass();
                return si1Var.a;
            case 6:
                ((Integer) obj).intValue();
                DownloadedTrackEntity downloadedTrackEntity2 = (DownloadedTrackEntity) obj2;
                downloadedTrackEntity2.getClass();
                return Long.valueOf(downloadedTrackEntity2.getId());
            case 7:
                ((Integer) obj).intValue();
                DownloadedTrackEntity downloadedTrackEntity3 = (DownloadedTrackEntity) obj2;
                downloadedTrackEntity3.getClass();
                return Long.valueOf(downloadedTrackEntity3.getId());
            case 8:
                return DrawBackdropModifierKt.DefaultOnDrawBackdrop$lambda$0((ep1) obj, (sf2) obj2);
            case 9:
                ((Integer) obj2).getClass();
                se.d(be1.t0(1), (ct0) obj);
                return unit;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                ((i02) obj2).getClass();
                return "ext_row_" + iIntValue;
            case 11:
                int iIntValue2 = ((Integer) obj).intValue();
                kw7 kw7Var = (kw7) obj2;
                kw7Var.getClass();
                return kw7Var.a + ":" + iIntValue2;
            case 12:
                ((Integer) obj2).getClass();
                be1.e(be1.t0(1), (ct0) obj);
                return unit;
            case 13:
                return Boolean.valueOf(ua3.m(obj, obj2));
            case 14:
                Integer num = (Integer) obj;
                num.intValue();
                ut2 ut2Var = (ut2) obj2;
                ut2Var.getClass();
                String strA = ut2Var.a();
                Long l = ut2Var.d;
                Object obj3 = num;
                if (l != null) {
                    obj3 = l;
                }
                return "recent_" + strA + "_" + obj3;
            case 15:
                int iIntValue3 = ((Integer) obj).intValue();
                ds2 ds2Var = (ds2) obj2;
                ds2Var.getClass();
                return "artist_" + ds2Var.a + "_" + iIntValue3;
            case 16:
                int iIntValue4 = ((Integer) obj).intValue();
                nk2 nk2Var2 = (nk2) obj2;
                nk2Var2.getClass();
                return nk2Var2.b() + "_" + iIntValue4;
            case 17:
                int iIntValue5 = ((Integer) obj).intValue();
                String str = (String) obj2;
                str.getClass();
                return str + "_" + iIntValue5;
            case 18:
                ((Integer) obj).getClass();
                zs2 zs2Var = (zs2) obj2;
                zs2Var.getClass();
                if (zs2Var instanceof xs2) {
                    return "date_".concat(((xs2) zs2Var).a);
                }
                if (!(zs2Var instanceof ys2)) {
                    if (zs2Var instanceof vs2) {
                        cs2 cs2Var = ((vs2) zs2Var).a;
                        return g21.p("album_", cs2Var.b, "_", cs2Var.a);
                    }
                    if (zs2Var instanceof ws2) {
                        return gn4.p("artist_", ((ws2) zs2Var).a.a);
                    }
                    ed0.b();
                    return null;
                }
                ut2 ut2Var2 = ((ys2) zs2Var).a;
                if (ut2Var2.f) {
                    return "nowplaying_".concat(ut2Var2.a());
                }
                return "track_" + ut2Var2.a() + "_" + ut2Var2.d;
            case 19:
                char cCharValue = ((Character) obj).charValue();
                ((Integer) obj2).intValue();
                return Boolean.valueOf(cCharValue == ' ');
            case 20:
                ((az2) obj).getClass();
                ((ky2) obj2).getClass();
                return unit;
            case 21:
                int iIntValue6 = ((Integer) obj2).intValue();
                ((zy2) obj).getClass();
                return Long.valueOf(uo5.m.g(1000L) + Math.min((long) (Math.pow(2.0d, iIntValue6 - 1) * 1000.0d), 60000L));
            case 22:
                pl3 pl3Var = (pl3) obj2;
                return o90.E(Integer.valueOf(pl3Var.h()), Integer.valueOf(pl3Var.i()));
            case 23:
                Map mapD = ((sl3) obj2).d();
                if (mapD.isEmpty()) {
                    return null;
                }
                return mapD;
            case 24:
                ep1 ep1Var = (ep1) obj;
                sf2 sf2Var = (sf2) obj2;
                ep1Var.getClass();
                sf2Var.getClass();
                sf2Var.invoke(ep1Var);
                return unit;
            case 25:
                int iIntValue7 = ((Integer) obj).intValue();
                yv3 yv3Var = (yv3) obj2;
                yv3Var.getClass();
                return iIntValue7 + ":" + yv3Var.a;
            case 26:
                ((Integer) obj2).getClass();
                y91.l(be1.t0(1), (ct0) obj);
                return unit;
            case 27:
                int iIntValue8 = ((Integer) obj).intValue();
                kw7 kw7Var2 = (kw7) obj2;
                kw7Var2.getClass();
                return kw7Var2.a + ":" + iIntValue8;
            case 28:
                return Integer.valueOf(((la3) obj).c0(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((la3) obj).r(((Integer) obj2).intValue()));
        }
    }

    public /* synthetic */ ed1(int i, byte b) {
        this.i = b;
    }

    public /* synthetic */ ed1(byte b) {
        this.i = b;
    }
}
