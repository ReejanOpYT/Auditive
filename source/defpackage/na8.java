package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class na8 {
    public static final rt3 i = new rt3("FeatureUsageAnalytics", null);
    public static final String j = "22.3.1";
    public static na8 k;
    public final g88 a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final lt5 e = new lt5(Looper.getMainLooper(), (byte) 3);
    public final r98 d = new r98(this, (byte) 0);

    public na8(SharedPreferences sharedPreferences, g88 g88Var, String str) {
        this.b = sharedPreferences;
        this.a = g88Var;
        this.c = str;
    }

    public static void a(k98 k98Var) {
        na8 na8Var;
        if (!g88.k || (na8Var = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = na8Var.b;
        String string = Integer.toString(k98Var.i);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strP = gn4.p("feature_usage_timestamp_reported_feature_", string);
        if (!sharedPreferences.contains(strP)) {
            strP = gn4.p("feature_usage_timestamp_detected_feature_", string);
        }
        editorEdit.putLong(strP, System.currentTimeMillis()).apply();
        na8Var.f.add(k98Var);
        na8Var.e.post(na8Var.d);
    }

    public static k98 c(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    return k98.DEVELOPER_FEATURE_FLAG_UNKNOWN;
                case 1:
                    return k98.CAF_CAST_BUTTON;
                case 2:
                    return k98.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return k98.CAF_MINI_CONTROLLER;
                case 4:
                    return k98.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return k98.CAST_CONTEXT;
                case 6:
                    return k98.IMAGE_CACHE;
                case 7:
                    return k98.IMAGE_PICKER;
                case 8:
                    return k98.AD_BREAK_PARSER;
                case 9:
                    return k98.UI_STYLE;
                case 10:
                    return k98.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return k98.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return k98.PAUSE_CONTROLLER;
                case 13:
                    return k98.SEEK_CONTROLLER;
                case 14:
                    return k98.STREAM_VOLUME;
                case 15:
                    return k98.UI_MEDIA_CONTROLLER;
                case 16:
                    return k98.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return k98.PRECACHE;
                case 18:
                    return k98.INSTRUCTIONS_VIEW;
                case 19:
                    return k98.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return k98.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return k98.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return k98.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return k98.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return k98.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return k98.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return k98.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return k98.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return k98.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return k98.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return k98.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return k98.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return k98.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case Token.GETPROP /* 33 */:
                    return k98.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case Token.GETPROPNOWARN /* 34 */:
                    return k98.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return k98.CAST_OUTPUT_SWITCHER_ENABLED;
                case Token.GETPROPNOWARN_SUPER /* 36 */:
                    return k98.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case Token.SETPROP /* 37 */:
                    return k98.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case Token.SETPROP_SUPER /* 38 */:
                    return k98.CAST_BUTTON_DELEGATE;
                case Token.GETELEM /* 39 */:
                    return k98.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case Token.GETELEM_SUPER /* 40 */:
                    return k98.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case Token.SETELEM /* 41 */:
                    return k98.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return k98.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return k98.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return k98.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case Token.NUMBER /* 45 */:
                    return k98.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return k98.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case Token.NULL /* 47 */:
                    return k98.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case Token.THIS /* 48 */:
                    return k98.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case Token.FALSE /* 49 */:
                    return k98.CAF_NOTIFICATION_SERVICE;
                case Token.TRUE /* 50 */:
                    return k98.HARDWARE_VOLUME_BUTTON_PRESS;
                case Token.SHEQ /* 51 */:
                    return k98.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case Token.SHNE /* 52 */:
                    return k98.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case Token.REGEXP /* 53 */:
                    return k98.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case Token.BINDNAME /* 54 */:
                    return k98.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case Token.THROW /* 55 */:
                    return k98.CAF_MEDIA_NOTIFICATION_PROXY;
                case Token.RETHROW /* 56 */:
                    return k98.REMOTE_CONNECTION_MANAGER_ACQUIRED;
                case 57:
                    return k98.REMOTE_CONNECTION_CALLBACK_SET;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
    }

    public final void b(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }
}
