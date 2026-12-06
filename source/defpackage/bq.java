package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bq {
    public static final zp Companion = new zp();
    public final Context a;
    public final hw4 b;
    public final jc0 c;
    public final SharedPreferences d;
    public final iu6 e;
    public final rp5 f;

    public bq(Context context, hw4 hw4Var) {
        String str;
        hw4Var.getClass();
        this.a = context;
        this.b = hw4Var;
        px6 px6VarI = tl6.i();
        n91 n91Var = wg1.a;
        this.c = oe.b(kh7.G(px6VarI, e81.n));
        byte b = 0;
        this.d = context.getSharedPreferences("auditive_updates", 0);
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            str = str == null ? "5.0" : str;
        } catch (Exception unused) {
        }
        iu6 iu6VarF = ua3.f(new ck7(false, false, VideoStream.RESOLUTION_UNKNOWN, str, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, null, null, false, null));
        this.e = iu6VarF;
        this.f = vf1.l(iu6VarF);
        ua3.Y(this.c, null, null, new aq((Object) this, true, (cy0) null, b), 3);
    }

    public static boolean a(String str, String str2) {
        if (!wv6.f0(str) && !wv6.f0(str2)) {
            String strD0 = wv6.D0(wv6.n0("V", wv6.n0("v", str)), "-");
            String strD1 = wv6.D0(wv6.n0("V", wv6.n0("v", str2)), "-");
            if (!strD0.equals(strD1)) {
                List listU0 = wv6.u0(strD0, new String[]{"."}, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listU0.iterator();
                while (it.hasNext()) {
                    Integer numN = dw6.N((String) it.next());
                    if (numN != null) {
                        arrayList.add(numN);
                    }
                }
                List listU1 = wv6.u0(strD1, new String[]{"."}, 6);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = listU1.iterator();
                while (it2.hasNext()) {
                    Integer numN2 = dw6.N((String) it2.next());
                    if (numN2 != null) {
                        arrayList2.add(numN2);
                    }
                }
                int iMax = Math.max(arrayList.size(), arrayList2.size());
                int i = 0;
                while (i < iMax) {
                    int iIntValue = ((Number) ((i < 0 || i >= arrayList.size()) ? 0 : arrayList.get(i))).intValue();
                    int iIntValue2 = ((Number) ((i < 0 || i >= arrayList2.size()) ? 0 : arrayList2.get(i))).intValue();
                    if (iIntValue > iIntValue2) {
                        return true;
                    }
                    if (iIntValue < iIntValue2) {
                        break;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    public final boolean b() {
        String string = this.d.getString("preferred_variant", null);
        if (string != null) {
            return string.equalsIgnoreCase("uncompressed") || string.equalsIgnoreCase("raw");
        }
        String str = "release" instanceof dx5 ? VideoStream.RESOLUTION_UNKNOWN : "release";
        return str.equalsIgnoreCase("rawRelease") || wv6.P(str, "raw", true) || wv6.P(str, "uncompressed", true);
    }

    public final void c(Context context) {
        context.getClass();
        iu6 iu6Var = this.e;
        String str = ((ck7) iu6Var.getValue()).g;
        if (str == null) {
            String str2 = ((ck7) iu6Var.getValue()).f;
            if (wv6.f0(str2)) {
                str2 = "https://github.com/Clash-Projects/LastWave-native/releases";
            }
            str = str2;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }
}
