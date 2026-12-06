package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import com.auditive.app.R;
import com.metrolist.innertubex.sabr.UmpReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n75 extends v74 {
    public static final ArrayList s;
    public static final ArrayList t;
    public final tm2 i;
    public final MediaRouter j;
    public final i84 k;
    public final j84 l;
    public final MediaRouter.RouteCategory m;
    public int n;
    public boolean o;
    public boolean p;
    public final ArrayList q;
    public final ArrayList r;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        s = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        t = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public n75(Context context, tm2 tm2Var) {
        super(context, new p44((Object) new ComponentName("android", n75.class.getName()), (byte) 2));
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.i = tm2Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.j = mediaRouter;
        this.k = new i84(this);
        this.l = new j84();
        this.m = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        s();
    }

    public static q75 m(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof q75) {
            return (q75) tag;
        }
        return null;
    }

    public static void t(q75 q75Var) {
        MediaRouter.UserRouteInfo userRouteInfo = q75Var.b;
        c84 c84Var = q75Var.a;
        userRouteInfo.setName(c84Var.d);
        userRouteInfo.setPlaybackType(c84Var.l);
        userRouteInfo.setPlaybackStream(c84Var.m);
        userRouteInfo.setVolume(c84Var.p);
        userRouteInfo.setVolumeMax(c84Var.q);
        userRouteInfo.setVolumeHandling((!c84Var.e() || e84.g()) ? c84Var.o : 0);
        userRouteInfo.setDescription(c84Var.e);
    }

    @Override // defpackage.v74
    public final t74 b(String str) {
        int iJ = j(str);
        if (iJ >= 0) {
            return new o75(((p75) this.q.get(iJ)).a);
        }
        return null;
    }

    @Override // defpackage.v74
    public final void e(y64 y64Var) {
        boolean zB;
        int i = 0;
        if (y64Var != null) {
            y64Var.a();
            ArrayList arrayListC = y64Var.b.c();
            int size = arrayListC.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) arrayListC.get(i);
                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                    i2 |= 1;
                } else {
                    i2 = str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | UmpReader.DEFAULT_MAX_PART_SIZE;
                }
                i++;
            }
            zB = y64Var.b();
            i = i2;
        } else {
            zB = false;
        }
        if (this.n == i && this.o == zB) {
            return;
        }
        this.n = i;
        this.o = zB;
        s();
    }

    public final boolean h(MediaRouter.RouteInfo routeInfo) {
        String str;
        if (m(routeInfo) != null || i(routeInfo) >= 0) {
            return false;
        }
        String str2 = this.j.getDefaultRoute() == routeInfo ? "DEFAULT_ROUTE" : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(l(routeInfo).hashCode()));
        if (j(str2) >= 0) {
            int i = 2;
            while (true) {
                Locale locale = Locale.US;
                str = str2 + "_" + i;
                if (j(str) < 0) {
                    break;
                }
                i++;
            }
            str2 = str;
        }
        p75 p75Var = new p75(routeInfo, str2);
        r(p75Var);
        this.q.add(p75Var);
        return true;
    }

    public final int i(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((p75) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int j(String str) {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((p75) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int k(c84 c84Var) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((q75) arrayList.get(i)).a == c84Var) {
                return i;
            }
        }
        return -1;
    }

    public final String l(MediaRouter.RouteInfo routeInfo) {
        int i;
        Context context = this.a;
        CharSequence name = routeInfo.getName(context);
        if (!TextUtils.isEmpty(name)) {
            return name.toString();
        }
        if ((routeInfo.getSupportedTypes() & UmpReader.DEFAULT_MAX_PART_SIZE) != 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        int deviceType = routeInfo.getDeviceType();
        if (deviceType == 1) {
            i = R.string.mr_route_name_tv;
        } else if (deviceType != 2) {
            i = deviceType != 3 ? R.string.mr_route_name_unknown : R.string.mr_route_name_bluetooth;
        } else {
            i = R.string.mr_route_name_speaker;
        }
        return context.getString(i);
    }

    public final void n(c84 c84Var) {
        v74 v74VarC = c84Var.c();
        MediaRouter mediaRouter = this.j;
        if (v74VarC == this) {
            int i = i(mediaRouter.getSelectedRoute(8388611));
            if (i < 0 || !((p75) this.q.get(i)).b.equals(c84Var.b)) {
                return;
            }
            c84Var.l(false);
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.m);
        q75 q75Var = new q75(c84Var, userRouteInfoCreateUserRoute);
        userRouteInfoCreateUserRoute.setTag(q75Var);
        userRouteInfoCreateUserRoute.setVolumeCallback(this.l);
        t(q75Var);
        this.r.add(q75Var);
        mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
    }

    public final void o(c84 c84Var) {
        int iK;
        if (c84Var.c() == this || (iK = k(c84Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((q75) this.r.remove(iK)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.j.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void p(c84 c84Var) {
        if (c84Var.g()) {
            v74 v74VarC = c84Var.c();
            MediaRouter mediaRouter = this.j;
            if (v74VarC != this) {
                int iK = k(c84Var);
                if (iK >= 0) {
                    mediaRouter.selectRoute(8388611, ((q75) this.r.get(iK)).b);
                    return;
                }
                return;
            }
            int iJ = j(c84Var.b);
            if (iJ >= 0) {
                mediaRouter.selectRoute(8388611, ((p75) this.q.get(iJ)).a);
            }
        }
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.q;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            w64 w64Var = ((p75) arrayList2.get(i)).c;
            if (w64Var == null) {
                ed0.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(w64Var)) {
                    ed0.j("route descriptor already added");
                    return;
                }
                arrayList.add(w64Var);
            }
        }
        f(new cc2(arrayList, false));
    }

    public final void r(p75 p75Var) {
        String str = p75Var.b;
        MediaRouter.RouteInfo routeInfo = p75Var.a;
        je7 je7Var = new je7(str, l(routeInfo));
        Bundle bundle = (Bundle) je7Var.i;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            je7Var.x(s);
        }
        if ((supportedTypes & 2) != 0) {
            je7Var.x(t);
        }
        bundle.putInt("playbackType", routeInfo.getPlaybackType());
        bundle.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle.putInt("volume", routeInfo.getVolume());
        bundle.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle.putBoolean("isSystemRoute", (supportedTypes & UmpReader.DEFAULT_MAX_PART_SIZE) == 0);
        if (!routeInfo.isEnabled()) {
            bundle.putBoolean("enabled", false);
        }
        if (routeInfo.isConnecting()) {
            bundle.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle.putString("status", description.toString());
        }
        bundle.putInt("deviceType", routeInfo.getDeviceType());
        p75Var.c = je7Var.G();
    }

    public final void s() {
        boolean z = this.p;
        i84 i84Var = this.k;
        MediaRouter mediaRouter = this.j;
        if (z) {
            mediaRouter.removeCallback(i84Var);
        }
        this.p = true;
        mediaRouter.addCallback(this.n, i84Var, (this.o ? 1 : 0) | 2);
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean zH = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zH |= h((MediaRouter.RouteInfo) it.next());
        }
        if (zH) {
            q();
        }
    }
}
