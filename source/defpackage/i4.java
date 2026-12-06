package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.auditive.app.data.addon.AddonManifest;
import com.auditive.app.data.addon.AddonSearchResponse;
import com.auditive.app.data.addon.AddonStream;
import com.auditive.app.data.addon.AddonTrack;
import com.auditive.app.data.backup.BackupFile;
import com.auditive.app.data.backup.BackupPrefsSnapshot;
import com.metrolist.innertubex.models.response.AccountItemSectionRenderer;
import com.metrolist.innertubex.models.response.AccountMenuResponse;
import com.metrolist.innertubex.models.response.AccountSectionListRenderer;
import com.metrolist.innertubex.models.response.AccountsListResponse;
import java.util.Locale;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i4 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ i4(byte b) {
        this.i = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qf2
    public final Object b() {
        Choreographer choreographer;
        byte b = this.i;
        int i = 2;
        Unit unit = Unit.a;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                return AccountItemSectionRenderer._childSerializers$_anonymous_();
            case 1:
                return AccountMenuResponse._childSerializers$_anonymous_();
            case 2:
                return AccountSectionListRenderer._childSerializers$_anonymous_();
            case 3:
                return AccountsListResponse._childSerializers$_anonymous_();
            case 4:
                return AddonManifest._childSerializers$_anonymous_();
            case 5:
                return AddonSearchResponse._childSerializers$_anonymous_();
            case 6:
                return AddonStream._childSerializers$_anonymous_();
            case 7:
                return AddonTrack._childSerializers$_anonymous_();
            case 8:
                f15 f15Var = ga.a;
                return o61.a;
            case 9:
                AndroidCompositionLocals_androidKt.a("LocalConfiguration");
                throw null;
            case 10:
                AndroidCompositionLocals_androidKt.a("LocalContext");
                throw null;
            case 11:
                AndroidCompositionLocals_androidKt.a("LocalImageVectorCache");
                throw null;
            case 12:
                AndroidCompositionLocals_androidKt.a("LocalResourceIdCache");
                throw null;
            case 13:
                AndroidCompositionLocals_androidKt.a("LocalView");
                throw null;
            case 14:
                return UUID.randomUUID();
            case 15:
                return UUID.randomUUID();
            case 16:
                return "DEFAULT_TEST_TAG";
            case 17:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    n91 n91Var = wg1.a;
                    choreographer = (Choreographer) u14.F(gz3.a, new si(i, objArr == true ? 1 : 0, (byte) 0));
                }
                vi viVar = new vi(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return kh7.G(viVar, viVar.w);
            case 18:
            case 19:
            case 20:
                return unit;
            case 21:
                gr1 gr1Var = zm.a;
                return w91.a;
            case 22:
                gr1 gr1Var2 = zm.a;
                return nn2.t;
            case 23:
                String country = Locale.getDefault().getCountry();
                String str = country.length() == 2 ? country : null;
                if (str == null) {
                    return "us";
                }
                Locale locale = Locale.ROOT;
                return oj5.q(locale, str, locale);
            case 24:
                return jm6.k(Boolean.FALSE);
            case 25:
                return new br6(l13.b(1308617531));
            case 26:
                return BackupFile._childSerializers$_anonymous_();
            case 27:
                return BackupFile._childSerializers$_anonymous_$0();
            case 28:
                return BackupPrefsSnapshot._childSerializers$_anonymous_();
            default:
                return BackupPrefsSnapshot._childSerializers$_anonymous_$0();
        }
    }
}
