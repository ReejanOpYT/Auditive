package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u58 extends x74 {
    public static final rt3 f = new rt3("MRDiscoveryCallback", null);
    public final bp7 e;
    public final Map c = Collections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = Collections.synchronizedSet(new LinkedHashSet());
    public final s58 a = new s58(this);

    public u58(Context context) {
        this.e = new bp7(context);
    }

    @Override // defpackage.x74
    public final void d(e84 e84Var, c84 c84Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(c84Var, true);
    }

    @Override // defpackage.x74
    public final void e(e84 e84Var, c84 c84Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(c84Var, true);
    }

    @Override // defpackage.x74
    public final void h(e84 e84Var, c84 c84Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(c84Var, false);
    }

    public final void o(c84 c84Var, boolean z) {
        boolean z2;
        Set setI;
        boolean zRemove;
        rt3 rt3Var = f;
        rt3Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), c84Var);
        Map map = this.c;
        synchronized (map) {
            try {
                String strValueOf = String.valueOf(map.keySet());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 45);
                sb.append("appIdToRouteInfo has these appId route keys: ");
                sb.append(strValueOf);
                rt3Var.b(sb.toString(), new Object[0]);
                z2 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    q58 q58Var = (q58) entry.getValue();
                    if (c84Var.h(q58Var.b)) {
                        if (z) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32);
                            sb2.append("Adding/updating route for appId ");
                            sb2.append(str);
                            rt3Var.b(sb2.toString(), new Object[0]);
                            zRemove = q58Var.a.add(c84Var);
                            if (!zRemove) {
                                String strValueOf2 = String.valueOf(c84Var);
                                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 32 + String.valueOf(str).length());
                                sb3.append("Route ");
                                sb3.append(strValueOf2);
                                sb3.append(" already exists for appId ");
                                sb3.append(str);
                                Log.w(rt3Var.a, rt3Var.c(sb3.toString(), new Object[0]));
                            }
                        } else {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 25);
                            sb4.append("Removing route for appId ");
                            sb4.append(str);
                            rt3Var.b(sb4.toString(), new Object[0]);
                            zRemove = q58Var.a.remove(c84Var);
                            if (!zRemove) {
                                String strValueOf3 = String.valueOf(c84Var);
                                StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 34 + String.valueOf(str).length());
                                sb5.append("Route ");
                                sb5.append(strValueOf3);
                                sb5.append(" already removed from appId ");
                                sb5.append(str);
                                Log.w(rt3Var.a, rt3Var.c(sb5.toString(), new Object[0]));
                            }
                        }
                        z2 = zRemove;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            f.b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                try {
                    HashMap map2 = new HashMap();
                    Map map3 = this.c;
                    synchronized (map3) {
                        try {
                            for (String str2 : map3.keySet()) {
                                q58 q58Var2 = (q58) map3.get(ej6.y(str2));
                                if (q58Var2 == null) {
                                    int i = t78.p;
                                    setI = b88.w;
                                } else {
                                    LinkedHashSet linkedHashSet = q58Var2.a;
                                    int i2 = t78.p;
                                    Object[] array = linkedHashSet.toArray();
                                    setI = t78.i(array.length, array);
                                }
                                if (!setI.isEmpty()) {
                                    map2.put(str2, setI);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    a88.a(map2.entrySet());
                    Iterator it = this.b.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void p() {
        int size = this.d.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 33);
        sb.append("Starting RouteDiscovery with ");
        sb.append(size);
        sb.append(" IDs");
        byte b = 0;
        rt3 rt3Var = f;
        rt3Var.b(sb.toString(), new Object[0]);
        rt3Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            q();
        } else {
            new lt5(Looper.getMainLooper(), (byte) 3).post(new t58(this, b));
        }
    }

    public final void q() {
        bp7 bp7Var = this.e;
        e84 e84VarD = (e84) bp7Var.n;
        if (e84VarD == null) {
            e84VarD = e84.d((Context) bp7Var.m);
            bp7Var.n = e84VarD;
        }
        e84VarD.h(this);
        LinkedHashSet<String> linkedHashSet = this.d;
        synchronized (linkedHashSet) {
            try {
                for (String str : linkedHashSet) {
                    String strD = l5.d(str);
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (!arrayList.contains(strD)) {
                        arrayList.add(strD);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    w74 w74Var = new w74(bundle, arrayList);
                    Map map = this.c;
                    if (((q58) map.get(str)) == null) {
                        map.put(str, new q58(w74Var));
                    }
                    rt3 rt3Var = f;
                    String strD2 = l5.d(str);
                    StringBuilder sb = new StringBuilder(strD2.length() + 49);
                    sb.append("Adding mediaRouter callback for control category ");
                    sb.append(strD2);
                    rt3Var.b(sb.toString(), new Object[0]);
                    e84 e84VarD2 = (e84) bp7Var.n;
                    if (e84VarD2 == null) {
                        e84VarD2 = e84.d((Context) bp7Var.m);
                        bp7Var.n = e84VarD2;
                    }
                    e84VarD2.a(w74Var, this, 4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Map map2 = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
    }
}
