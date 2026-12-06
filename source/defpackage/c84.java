package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class c84 {
    public final b84 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Bundle s;
    public IntentSender t;
    public w64 u;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public c84(b84 b84Var, String str, String str2, boolean z) {
        this.a = b84Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static s74 b() {
        e84.b();
        t74 t74Var = e84.c().e;
        if (t74Var instanceof s74) {
            return (s74) t74Var;
        }
        return null;
    }

    public final z74 a() {
        if (this instanceof z74) {
            return (z74) this;
        }
        return null;
    }

    public final v74 c() {
        e84.b();
        return this.a.a;
    }

    public final boolean d() {
        e84.b();
        c84 c84Var = e84.c().v;
        if (c84Var == null) {
            ed0.l("There is no default route.  The media router has not yet been fully initialized.");
            return false;
        }
        if (c84Var == this || this.n == 3) {
            return true;
        }
        return TextUtils.equals(((ComponentName) c().b.m).getPackageName(), "android") && m("android.media.intent.category.LIVE_AUDIO") && !m("android.media.intent.category.LIVE_VIDEO");
    }

    public final boolean e() {
        return !this.v.isEmpty();
    }

    public final boolean f() {
        return this.u != null && this.g;
    }

    public final boolean g() {
        e84.b();
        return e84.c().h() == this;
    }

    public final boolean h(w74 w74Var) {
        if (w74Var == null) {
            ed0.j("selector must not be null");
            return false;
        }
        e84.b();
        w74Var.a();
        if (!w74Var.b.isEmpty()) {
            for (IntentFilter intentFilter : this.k) {
                if (intentFilter != null) {
                    Iterator it = w74Var.b.iterator();
                    while (it.hasNext()) {
                        if (intentFilter.hasCategory((String) it.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int i(w64 w64Var) {
        int i;
        c84 c84Var;
        int iCountActions;
        if (this.u != w64Var) {
            this.u = w64Var;
            if (w64Var != null) {
                Bundle bundle = w64Var.a;
                if (Objects.equals(this.d, bundle.getString("name"))) {
                    i = 0;
                } else {
                    this.d = bundle.getString("name");
                    i = 1;
                }
                if (!Objects.equals(this.e, bundle.getString("status"))) {
                    this.e = bundle.getString("status");
                    i = 1;
                }
                Uri uri = this.f;
                String string = bundle.getString("iconUri");
                if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
                    String string2 = bundle.getString("iconUri");
                    this.f = string2 == null ? null : Uri.parse(string2);
                    i = 1;
                }
                if (this.g != bundle.getBoolean("enabled", true)) {
                    this.g = bundle.getBoolean("enabled", true);
                    i = 1;
                }
                if (this.i != bundle.getInt("connectionState", 0)) {
                    this.i = bundle.getInt("connectionState", 0);
                    i = 1;
                }
                ArrayList arrayListB = w64Var.b();
                ArrayList arrayList = this.k;
                if (arrayList != arrayListB) {
                    ListIterator listIterator = arrayList.listIterator();
                    ListIterator listIterator2 = arrayListB.listIterator();
                    while (true) {
                        if (listIterator.hasNext() && listIterator2.hasNext()) {
                            IntentFilter intentFilter = (IntentFilter) listIterator.next();
                            IntentFilter intentFilter2 = (IntentFilter) listIterator2.next();
                            if (intentFilter != intentFilter2) {
                                if (intentFilter != null && intentFilter2 != null && (iCountActions = intentFilter.countActions()) == intentFilter2.countActions()) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= iCountActions) {
                                            int iCountCategories = intentFilter.countCategories();
                                            if (iCountCategories == intentFilter2.countCategories()) {
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 >= iCountCategories) {
                                                        continue;
                                                    } else if (intentFilter.getCategory(i3).equals(intentFilter2.getCategory(i3))) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        } else if (intentFilter.getAction(i2).equals(intentFilter2.getAction(i2))) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        } else if (listIterator.hasNext() || listIterator2.hasNext()) {
                        }
                        arrayList.clear();
                        arrayList.addAll(w64Var.b());
                        i = 1;
                    }
                }
                if (this.l != bundle.getInt("playbackType", 1)) {
                    this.l = bundle.getInt("playbackType", 1);
                    i = 1;
                }
                if (this.m != bundle.getInt("playbackStream", -1)) {
                    this.m = bundle.getInt("playbackStream", -1);
                    i = 1;
                }
                if (this.n != bundle.getInt("deviceType")) {
                    this.n = bundle.getInt("deviceType");
                    i = 1;
                }
                int i4 = 3;
                if (this.o != bundle.getInt("volumeHandling", 0)) {
                    this.o = bundle.getInt("volumeHandling", 0);
                    i = 3;
                }
                if (this.p != bundle.getInt("volume")) {
                    this.p = bundle.getInt("volume");
                    i = 3;
                }
                if (this.q != bundle.getInt("volumeMax")) {
                    this.q = bundle.getInt("volumeMax");
                } else {
                    i4 = i;
                }
                if (this.r != bundle.getInt("presentationDisplayId", -1)) {
                    this.r = bundle.getInt("presentationDisplayId", -1);
                    i4 |= 5;
                }
                if (!Objects.equals(this.s, bundle.getBundle("extras"))) {
                    this.s = bundle.getBundle("extras");
                    i4 |= 1;
                }
                if (!Objects.equals(this.t, (IntentSender) bundle.getParcelable("settingsIntent"))) {
                    this.t = (IntentSender) bundle.getParcelable("settingsIntent");
                    i4 |= 1;
                }
                if (this.j != bundle.getBoolean("canDisconnect", false)) {
                    this.j = bundle.getBoolean("canDisconnect", false);
                    i4 |= 5;
                }
                ArrayList<String> arrayListC = w64Var.c();
                ArrayList arrayList2 = new ArrayList();
                boolean z = arrayListC.size() != this.v.size();
                if (!arrayListC.isEmpty()) {
                    tm2 tm2VarC = e84.c();
                    for (String str : arrayListC) {
                        tm2VarC.getClass();
                        String str2 = (String) tm2VarC.k.get(new m25(((ComponentName) this.a.d.m).flattenToShortString(), str));
                        Iterator it = tm2VarC.i.iterator();
                        do {
                            if (!it.hasNext()) {
                                c84Var = null;
                                break;
                            }
                            c84Var = (c84) it.next();
                        } while (!c84Var.c.equals(str2));
                        if (c84Var != null) {
                            arrayList2.add(c84Var);
                            if (!z && !this.v.contains(c84Var)) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    return i4;
                }
                this.v = arrayList2;
                return i4 | 1;
            }
        }
        return 0;
    }

    public final void j(int i) {
        e84.b();
        tm2 tm2VarC = e84.c();
        int iMin = Math.min(this.q, Math.max(0, i));
        t74 t74VarG = tm2VarC.g(this);
        if (t74VarG != null) {
            t74VarG.f(iMin);
        }
    }

    public final void k(int i) {
        t74 t74VarG;
        e84.b();
        if (i == 0 || (t74VarG = e84.c().g(this)) == null) {
            return;
        }
        t74VarG.i(i);
    }

    public final void l(boolean z) {
        e84.b();
        e84.c().k(this, 3, z);
    }

    public final boolean m(String str) {
        e84.b();
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            if (((IntentFilter) it.next()).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", isSystemRoute=");
        sb.append(this.h);
        sb.append(", connectionState=");
        sb.append(this.i);
        sb.append(", canDisconnect=");
        sb.append(this.j);
        sb.append(", playbackType=");
        sb.append(this.l);
        sb.append(", playbackStream=");
        sb.append(this.m);
        sb.append(", deviceType=");
        sb.append(this.n);
        sb.append(", volumeHandling=");
        sb.append(this.o);
        sb.append(", volume=");
        sb.append(this.p);
        sb.append(", volumeMax=");
        sb.append(this.q);
        sb.append(", presentationDisplayId=");
        sb.append(this.r);
        sb.append(", extras=");
        sb.append(this.s);
        sb.append(", settingsIntent=");
        sb.append(this.t);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.m).getPackageName());
        if (e()) {
            sb.append(", members=[");
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.v.get(i) != this) {
                    sb.append(((c84) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
