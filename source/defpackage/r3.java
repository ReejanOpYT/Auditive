package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import com.auditive.app.LastWaveApplication;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r3 {
    public static Icon a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static void b(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    public static MediaRouter2 c(Context context) {
        return MediaRouter2.getInstance(context);
    }

    public static ArrayList d(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) it.next();
            if (mediaRoute2Info != null) {
                arrayList.add(mediaRoute2Info.getId());
            }
        }
        return arrayList;
    }

    public static CharSequence e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static Insets f(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    public static boolean g(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.quickReject(f, f2, f3, f4);
    }

    public static boolean h(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean i(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }

    public static void j(LastWaveApplication lastWaveApplication) {
        Object dx5Var;
        Long lValueOf;
        g01 g01Var;
        String str;
        Object dx5Var2;
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object systemService = lastWaveApplication.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return;
        }
        SharedPreferences sharedPreferences = lastWaveApplication.getSharedPreferences("diagnostics", 0);
        final long j = sharedPreferences.getLong("last_exit_timestamp", 0L);
        try {
            dx5Var = activityManager.getHistoricalProcessExitReasons(lastWaveApplication.getPackageName(), 0, 10);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        List list = (List) dx5Var;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((ApplicationExitInfo) it.next()).getTimestamp());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((ApplicationExitInfo) it.next()).getTimestamp());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
        i62 i62Var = new i62(new i62(new sr(list, (byte) 1), true, new sf2() { // from class: sx1
            @Override // defpackage.sf2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ApplicationExitInfo) obj).getTimestamp() > j);
            }
        }), true, new tx1());
        ux1 ux1Var = new ux1();
        ArrayList<ApplicationExitInfo> arrayList = new ArrayList();
        h62 h62Var = new h62(i62Var);
        while (h62Var.hasNext()) {
            arrayList.add(h62Var.next());
        }
        sn0.V(arrayList, ux1Var);
        for (ApplicationExitInfo applicationExitInfo : arrayList) {
            ThreadLocal threadLocal = f01.a;
            int reason = applicationExitInfo.getReason();
            if (reason == 3) {
                g01Var = g01.LOW_MEMORY;
            } else if (reason == 4) {
                g01Var = g01.UNCAUGHT_EXCEPTION;
            } else if (reason == 5) {
                g01Var = g01.NATIVE_CRASH;
            } else if (reason != 6) {
                g01Var = reason != 9 ? null : g01.EXCESSIVE_RESOURCE_USE;
            } else {
                g01Var = g01.ANR;
            }
            g01Var.getClass();
            int reason2 = applicationExitInfo.getReason();
            int reason3 = applicationExitInfo.getReason();
            if (reason3 == 3) {
                str = "low memory";
            } else if (reason3 == 4) {
                str = "crash";
            } else if (reason3 == 5) {
                str = "native crash";
            } else if (reason3 == 6) {
                str = "ANR";
            } else if (reason3 != 14) {
                switch (reason3) {
                    case 9:
                        str = "excessive resource usage";
                        break;
                    case 10:
                        str = "user requested";
                        break;
                    case 11:
                        str = "user stopped";
                        break;
                    default:
                        str = "other";
                        break;
                }
            } else {
                str = "frozen";
            }
            StringBuilder sb = new StringBuilder("Reason      : " + reason2 + " (" + str + ")");
            sb.append('\n');
            long timestamp = applicationExitInfo.getTimestamp();
            StringBuilder sb2 = new StringBuilder("Timestamp   : ");
            sb2.append(timestamp);
            sb.append(sb2.toString());
            sb.append('\n');
            sb.append("Pid         : " + applicationExitInfo.getPid());
            sb.append('\n');
            sb.append("Process     : " + applicationExitInfo.getProcessName());
            sb.append('\n');
            sb.append("Status      : " + applicationExitInfo.getStatus());
            sb.append('\n');
            sb.append("Importance  : " + applicationExitInfo.getImportance());
            sb.append('\n');
            sb.append("PSS         : " + (applicationExitInfo.getPss() / 1048576) + "MB");
            sb.append('\n');
            sb.append("RSS         : " + (applicationExitInfo.getRss() / 1048576) + "MB");
            sb.append('\n');
            String description = applicationExitInfo.getDescription();
            if (description != null) {
                if (wv6.f0(description)) {
                    description = null;
                }
                if (description != null) {
                    sb.append("System says : ".concat(description));
                    sb.append('\n');
                }
            }
            sb.append("\n--- system trace ---\n");
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                if (traceInputStream != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream, cj0.a), SharedConstants.DefaultBufferSize);
                        try {
                            String string = wv6.I0(pk6.k(bufferedReader)).toString();
                            String strConcat = string.length() <= 48000 ? string : wv6.H0(48000, string).concat("\n… trace truncated");
                            bufferedReader.close();
                            traceInputStream.close();
                            dx5Var2 = strConcat;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                m35.k(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            m35.k(traceInputStream, th4);
                            throw th5;
                        }
                    }
                } else {
                    dx5Var2 = null;
                }
            } catch (Throwable th6) {
                dx5Var2 = new dx5(th6);
            }
            boolean z = dx5Var2 instanceof dx5;
            Object obj = dx5Var2;
            if (z) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null || wv6.f0(str2)) {
                str2 = "(no trace attached to this exit record)";
            }
            sb.append(str2);
            f01.d(g01Var, null, null, wv6.K0(sb.toString()).toString(), 6);
        }
        if (jLongValue > j) {
            sharedPreferences.edit().putLong("last_exit_timestamp", jLongValue).apply();
        }
    }

    public static void k(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    public static void l(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    public static void m(View view) {
        view.setImportantForContentCapture(1);
    }

    public static void n(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void o(Outline outline, n45 n45Var) {
        if (n45Var instanceof wg) {
            outline.setPath(((wg) n45Var).a);
        } else {
            ed0.h("Unable to obtain android.graphics.Path");
        }
    }

    public static void p(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    public static w64 q(MediaRoute2Info mediaRoute2Info) {
        int i;
        if (mediaRoute2Info != null) {
            je7 je7Var = new je7(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString());
            Bundle bundle = (Bundle) je7Var.i;
            bundle.putInt("connectionState", mediaRoute2Info.getConnectionState());
            bundle.putInt("volumeHandling", mediaRoute2Info.getVolumeHandling());
            bundle.putInt("volumeMax", mediaRoute2Info.getVolumeMax());
            bundle.putInt("volume", mediaRoute2Info.getVolume());
            Bundle extras = mediaRoute2Info.getExtras();
            if (extras == null) {
                bundle.putBundle("extras", null);
            } else {
                bundle.putBundle("extras", new Bundle(extras));
            }
            bundle.putBoolean("enabled", true);
            bundle.putBoolean("canDisconnect", false);
            if (Build.VERSION.SDK_INT >= 34) {
                bundle.putStringArrayList("deduplicationIds", new ArrayList<>(k3.h(mediaRoute2Info)));
                int iN = k3.n(mediaRoute2Info);
                i = 2;
                if (iN == 2) {
                    i = 12;
                } else if (iN == 3) {
                    i = 13;
                } else if (iN == 4) {
                    i = 14;
                } else if (iN == 22) {
                    i = 20;
                } else if (iN == 23) {
                    i = 21;
                } else if (iN == 26) {
                    i = 22;
                } else if (iN == 29) {
                    i = 24;
                } else if (iN != 2000) {
                    switch (iN) {
                        case 8:
                            i = 3;
                            break;
                        case 9:
                            i = 16;
                            break;
                        case 10:
                            i = 23;
                            break;
                        case 11:
                            i = 17;
                            break;
                        case 12:
                            i = 18;
                            break;
                        case 13:
                            i = 19;
                            break;
                        default:
                            switch (iN) {
                                case 1001:
                                    i = 1;
                                    break;
                                case 1002:
                                    break;
                                case 1003:
                                    i = 4;
                                    break;
                                case 1004:
                                    i = 5;
                                    break;
                                case 1005:
                                    i = 6;
                                    break;
                                case 1006:
                                    i = 7;
                                    break;
                                case 1007:
                                    i = 8;
                                    break;
                                case 1008:
                                    i = 9;
                                    break;
                                case 1009:
                                    i = 10;
                                    break;
                                case 1010:
                                    i = 11;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            break;
                    }
                } else {
                    i = 1000;
                }
            } else {
                i = 0;
            }
            CharSequence description = mediaRoute2Info.getDescription();
            if (description != null) {
                bundle.putString("status", description.toString());
            }
            Uri iconUri = mediaRoute2Info.getIconUri();
            if (iconUri != null) {
                bundle.putString("iconUri", iconUri.toString());
            }
            Bundle extras2 = mediaRoute2Info.getExtras();
            if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
                Bundle bundle2 = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                if (bundle2 == null) {
                    bundle.putBundle("extras", null);
                } else {
                    bundle.putBundle("extras", new Bundle(bundle2));
                }
                if (i == 0) {
                    i = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
                }
                bundle.putInt("deviceType", i);
                bundle.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                ArrayList parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                if (parcelableArrayList != null) {
                    je7Var.x(parcelableArrayList);
                }
                return je7Var.G();
            }
        }
        return null;
    }
}
