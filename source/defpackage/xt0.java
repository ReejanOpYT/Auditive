package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.auditive.app.data.model.FriendEntry;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.metrolist.innertubex.models.Context;
import com.metrolist.innertubex.models.body.CreatePlaylistBody;
import com.metrolist.innertubex.models.body.EditPlaylistBody;
import com.metrolist.innertubex.models.body.FeedbackBody;
import com.metrolist.innertubex.models.body.GetQueueBody;
import com.metrolist.innertubex.models.response.GetQueueResponse;
import com.metrolist.innertubex.models.response.GetSearchSuggestionsResponse;
import io.ktor.http.Cookie;
import io.ktor.util.date.GMTDate;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xt0 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ xt0(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        Class<?> returnType;
        switch (this.i) {
            case 0:
                au0.b("LocalHapticFeedback");
                throw null;
            case 1:
                au0.b("LocalInputManager");
                throw null;
            case 2:
                au0.b("LocalLayoutDirection");
                throw null;
            case 3:
                au0.b("LocalProvidableLocaleList");
                throw null;
            case 4:
            case 5:
                return null;
            case 6:
                au0.b("LocalTextToolbar");
                throw null;
            case 7:
                au0.b("LocalUriHandler");
                throw null;
            case 8:
                gt0.b("Unexpected call to default provider");
                throw new dq0();
            case 9:
                return Context.Request._childSerializers$_anonymous_();
            case 10:
                return Cookie._childSerializers$_anonymous_();
            case 11:
                return Cookie._childSerializers$_anonymous_$0();
            case 12:
                return CreatePlaylistBody._childSerializers$_anonymous_();
            case 13:
                return Unit.a;
            case 14:
                return Float.valueOf(1.0f);
            case 15:
                return tt3.b("io.ktor.client.plugins.SaveBody");
            case 16:
                return Boolean.TRUE;
            case 17:
                return DrawBackdropModifierKt.DefaultHighlight$lambda$0();
            case 18:
                return DrawBackdropModifierKt.DefaultShadow$lambda$0();
            case 19:
                return EditPlaylistBody._childSerializers$_anonymous_();
            case 20:
                return FeedbackBody._childSerializers$_anonymous_();
            case 21:
                return Boolean.FALSE;
            case 22:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 23:
                try {
                    Method method = (Method) ke2.n.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 24:
                return FriendEntry._childSerializers$_anonymous_();
            case 25:
                return GMTDate._childSerializers$_anonymous_();
            case 26:
                return GMTDate._childSerializers$_anonymous_$0();
            case 27:
                return GetQueueBody._childSerializers$_anonymous_();
            case 28:
                return GetQueueResponse._childSerializers$_anonymous_();
            default:
                return GetSearchSuggestionsResponse._childSerializers$_anonymous_();
        }
    }
}
