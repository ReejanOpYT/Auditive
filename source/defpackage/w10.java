package defpackage;

import com.auditive.app.data.backup.BackupPrefsSnapshot;
import com.metrolist.innertubex.extraction.strategy.ClientFailureKind;
import com.metrolist.innertubex.extraction.strategy.ClientHealthContent;
import com.metrolist.innertubex.extraction.strategy.ClientHealthScope;
import com.metrolist.innertubex.models.response.ChannelSwitcherPageRenderer;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w10 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ w10(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return BackupPrefsSnapshot._childSerializers$_anonymous_$1();
            case 1:
                return BackupPrefsSnapshot._childSerializers$_anonymous_$2();
            case 2:
                return BackupPrefsSnapshot._childSerializers$_anonymous_$3();
            case 3:
                return null;
            case 4:
                return Float.valueOf(1.0f);
            case 5:
                return ChannelSwitcherPageRenderer._childSerializers$_anonymous_();
            case 6:
                return ClientFailureKind._init_$_anonymous_();
            case 7:
                return ClientHealthContent._init_$_anonymous_();
            case 8:
                return ClientHealthScope._childSerializers$_anonymous_();
            case 9:
            case 10:
                return unit;
            case 11:
                return ho0.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
            case 12:
                return Boolean.TRUE;
            case 13:
                return new ki3(2);
            case 14:
            case 15:
            case 16:
                return null;
            case 17:
                au0.b("LocalViewConfiguration");
                throw null;
            case 18:
                au0.b("LocalWindowInfo");
                throw null;
            case 19:
                return new yt0();
            case 20:
                return null;
            case 21:
                au0.b("LocalAutofillTree");
                throw null;
            case 22:
                au0.b("LocalAutofillManager");
                throw null;
            case 23:
                au0.b("LocalClipboardManager");
                throw null;
            case 24:
                au0.b("LocalClipboard");
                throw null;
            case 25:
                au0.b("LocalGraphicsContext");
                throw null;
            case 26:
                au0.b("LocalFontFamilyResolver");
                throw null;
            case 27:
                au0.b("LocalDensity");
                throw null;
            case 28:
                au0.b("LocalFocusManager");
                throw null;
            default:
                au0.b("LocalFontLoader");
                throw null;
        }
    }
}
