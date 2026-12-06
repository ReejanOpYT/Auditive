package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c64 extends v74 {
    public final MediaRouter2 i;
    public final om2 j;
    public final ArrayMap k;
    public final MediaRouter2$RouteCallback l;
    public final b64 m;
    public final x54 n;
    public final ld o;
    public boolean p;
    public ArrayList q;
    public final ArrayMap r;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public c64(Context context, om2 om2Var) {
        super(context, null);
        this.k = new ArrayMap();
        this.m = new b64(this);
        this.n = new x54(this);
        this.q = new ArrayList();
        this.r = new ArrayMap();
        this.i = MediaRouter2.getInstance(context);
        this.j = om2Var;
        this.o = new ld(new Handler(Looper.getMainLooper()), (byte) 1);
        if (Build.VERSION.SDK_INT >= 34) {
            this.l = new a64(this, (byte) 1);
        } else {
            this.l = new a64(this, (byte) 0);
        }
    }

    public static Messenger h(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String j(t74 t74Var) {
        MediaRouter2.RoutingController routingController;
        if ((t74Var instanceof y54) && (routingController = ((y54) t74Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // defpackage.v74
    public final s74 a(String str, u74 u74Var) {
        Iterator it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            y54 y54Var = (y54) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, y54Var.f)) {
                return y54Var;
            }
        }
        return null;
    }

    @Override // defpackage.v74
    public final t74 b(String str) {
        return new z54((String) this.r.get(str), null);
    }

    @Override // defpackage.v74
    public final t74 d(String str, String str2) {
        String str3 = (String) this.r.get(str);
        for (y54 y54Var : this.k.values()) {
            if (TextUtils.equals(str2, y54Var.p())) {
                return new z54(str3, y54Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new z54(str3, null);
    }

    @Override // defpackage.v74
    public final void e(y64 y64Var) {
        ArrayList<String> arrayList;
        w74 w74Var;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        int i = e84.c == null ? 0 : e84.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.l;
        x54 x54Var = this.n;
        b64 b64Var = this.m;
        if (i <= 0) {
            this.i.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.i.unregisterTransferCallback(b64Var);
            this.i.unregisterControllerCallback(x54Var);
            return;
        }
        h84 h84Var = e84.c().u;
        boolean z = h84Var == null ? false : h84Var.c;
        if (y64Var == null) {
            y64Var = new y64(w74.c, false);
        }
        y64Var.a();
        ArrayList<String> arrayListC = y64Var.b.c();
        if (!z) {
            arrayListC.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!arrayListC.contains("android.media.intent.category.LIVE_AUDIO")) {
            arrayListC.add("android.media.intent.category.LIVE_AUDIO");
        }
        if (arrayListC.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = null;
            for (String str : arrayListC) {
                if (str == null) {
                    ed0.j("category must not be null");
                    return;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList<String> arrayList2 = arrayList;
                if (!arrayList.contains(str)) {
                    arrayList2.add(str);
                }
                arrayList = arrayList2;
            }
        }
        if (arrayList == null) {
            w74Var = w74.c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            w74Var = new w74(bundle, arrayList);
        }
        boolean zB = y64Var.b();
        if (w74Var == null) {
            ed0.j("selector must not be null");
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", w74Var.a);
        bundle2.putBoolean("activeScan", zB);
        MediaRouter2 mediaRouter2 = this.i;
        w74Var.a();
        if (w74Var.b.contains(null)) {
            routeDiscoveryPreferenceBuild = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle2.getBoolean("activeScan");
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : w74Var.c()) {
                str2.getClass();
                switch (str2) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str2 = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str2 = "android.media.route.feature.LIVE_VIDEO";
                        break;
                    case "android.media.intent.category.REMOTE_AUDIO_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK";
                        break;
                    case "android.media.intent.category.REMOTE_VIDEO_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK";
                        break;
                }
                arrayList3.add(str2);
            }
            routeDiscoveryPreferenceBuild = new RouteDiscoveryPreference.Builder(arrayList3, z2).build();
        }
        ld ldVar = this.o;
        mediaRouter2.registerRouteCallback(ldVar, mediaRouter2$RouteCallback, routeDiscoveryPreferenceBuild);
        this.i.registerTransferCallback(ldVar, b64Var);
        this.i.registerControllerCallback(ldVar, x54Var);
    }

    public final MediaRoute2Info i(String str) {
        if (str == null) {
            return null;
        }
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = b54.a(it.next());
            if (TextUtils.equals(mediaRoute2InfoA.getId(), str)) {
                return mediaRoute2InfoA;
            }
        }
        return null;
    }

    public final void k() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.i.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = b54.a(it.next());
            if (mediaRoute2InfoA != null && !arraySet.contains(mediaRoute2InfoA) && !mediaRoute2InfoA.isSystemRoute()) {
                if (this.p) {
                    if (!mediaRoute2InfoA.getId().startsWith(this.a.getPackageName() + "/")) {
                    }
                }
                arraySet.add(mediaRoute2InfoA);
                arrayList.add(mediaRoute2InfoA);
            }
        }
        if (arrayList.equals(this.q)) {
            return;
        }
        this.q = arrayList;
        ArrayMap arrayMap = this.r;
        arrayMap.clear();
        Iterator it2 = this.q.iterator();
        while (it2.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA2 = b54.a(it2.next());
            Bundle extras = mediaRoute2InfoA2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + mediaRoute2InfoA2);
            } else {
                arrayMap.put(mediaRoute2InfoA2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList<w64> arrayList2 = new ArrayList();
        Iterator it3 = this.q.iterator();
        while (it3.hasNext()) {
            w64 w64VarQ = r3.q(b54.a(it3.next()));
            if (w64VarQ != null) {
                arrayList2.add(w64VarQ);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            for (w64 w64Var : arrayList2) {
                if (w64Var == null) {
                    ed0.j("route must not be null");
                    return;
                } else {
                    if (arrayList3.contains(w64Var)) {
                        ed0.j("route descriptor already added");
                        return;
                    }
                    arrayList3.add(w64Var);
                }
            }
        }
        f(new cc2(arrayList3, true));
    }

    public final void l(MediaRouter2.RoutingController routingController) {
        je7 je7Var;
        y54 y54Var = (y54) this.k.get(routingController);
        if (y54Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList<String> arrayListD = r3.d(selectedRoutes);
        w64 w64VarQ = r3.q(b54.a(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        w64 w64Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    w64Var = new w64(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (w64Var == null) {
            je7Var = new je7(routingController.getId(), string);
            Bundle bundle2 = (Bundle) je7Var.i;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            je7 je7Var2 = new je7();
            je7Var2.m = new ArrayList();
            je7Var2.n = new ArrayList();
            je7Var2.o = new HashSet();
            je7Var2.i = new Bundle(w64Var.a);
            je7Var2.m = w64Var.c();
            je7Var2.n = w64Var.b();
            je7Var2.o = w64Var.a();
            je7Var = je7Var2;
        }
        Bundle bundle3 = (Bundle) je7Var.i;
        ArrayList arrayList = (ArrayList) je7Var.m;
        bundle3.putInt("volume", routingController.getVolume());
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        ((ArrayList) je7Var.n).clear();
        je7Var.x(w64VarQ.b());
        arrayList.clear();
        if (!arrayListD.isEmpty()) {
            for (String str : arrayListD) {
                if (TextUtils.isEmpty(str)) {
                    ed0.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        w64 w64VarG = je7Var.G();
        ArrayList arrayListD2 = r3.d(routingController.getSelectableRoutes());
        ArrayList arrayListD3 = r3.d(routingController.getDeselectableRoutes());
        cc2 cc2Var = this.g;
        if (cc2Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<w64> list = cc2Var.b;
        if (!list.isEmpty()) {
            for (w64 w64Var2 : list) {
                String strD = w64Var2.d();
                arrayList2.add(new r74(w64Var2, arrayListD.contains(strD) ? 3 : 1, arrayListD3.contains(strD), arrayListD2.contains(strD), true));
            }
        }
        y54Var.o = w64VarG;
        y54Var.l(w64VarG, arrayList2);
    }

    public final void m(String str) {
        MediaRoute2Info mediaRoute2InfoI = i(str);
        if (mediaRoute2InfoI != null) {
            this.i.transferTo(mediaRoute2InfoI);
            return;
        }
        Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
    }
}
