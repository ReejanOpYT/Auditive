package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ep4 implements ym3, kp7, fp2, w16 {
    public final Context i;
    public qp4 m;
    public final Bundle n;
    public pm3 o;
    public final kp4 p;
    public final String q;
    public final Bundle r;
    public final an3 s = new an3(this, true);
    public final pb4 t = new pb4(new u44(this, new pi3(this, 24)));
    public boolean u;
    public pm3 v;
    public final x16 w;

    public ep4(Context context, qp4 qp4Var, Bundle bundle, pm3 pm3Var, kp4 kp4Var, String str, Bundle bundle2) {
        this.i = context;
        this.m = qp4Var;
        this.n = bundle;
        this.o = pm3Var;
        this.p = kp4Var;
        this.q = str;
        this.r = bundle2;
        lz6 lz6Var = new lz6(new vk(this, (byte) 6));
        this.v = pm3.m;
        this.w = (x16) lz6Var.getValue();
    }

    public final Bundle a() {
        Bundle bundle = this.n;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    @Override // defpackage.fp2
    public final hp7 c() {
        return this.w;
    }

    @Override // defpackage.fp2
    public final ll4 d() {
        ll4 ll4Var = new ll4(0);
        Context context = this.i;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = ll4Var.a;
        if (application != null) {
            linkedHashMap.put(gp7.d, application);
        }
        linkedHashMap.put(o90.t, this);
        linkedHashMap.put(o90.u, this);
        Bundle bundleA = a();
        if (bundleA != null) {
            linkedHashMap.put(o90.v, bundleA);
        }
        return ll4Var;
    }

    public final void e() {
        if (!this.u) {
            pb4 pb4Var = this.t;
            ((u44) pb4Var.m).a();
            this.u = true;
            if (this.p != null) {
                o90.u(this);
            }
            pb4Var.J(this.r);
        }
        int iOrdinal = this.o.ordinal();
        int iOrdinal2 = this.v.ordinal();
        an3 an3Var = this.s;
        if (iOrdinal < iOrdinal2) {
            an3Var.B(this.o);
        } else {
            an3Var.B(this.v);
        }
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof ep4)) {
            ep4 ep4Var = (ep4) obj;
            Bundle bundle = ep4Var.n;
            if (!this.q.equals(ep4Var.q) || !ua3.m(this.m, ep4Var.m) || !ua3.m(this.s, ep4Var.s) || ((pb4) this.t.n) != ((pb4) ep4Var.t.n)) {
                return false;
            }
            Bundle bundle2 = this.n;
            if (ua3.m(bundle2, bundle)) {
                return true;
            }
            if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                Set<String> set = setKeySet;
                if ((set instanceof Collection) && set.isEmpty()) {
                    return true;
                }
                for (String str : set) {
                    if (!ua3.m(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kp7
    public final jp7 f() {
        if (!this.u) {
            ed0.l("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (this.s.o == pm3.i) {
            ed0.l("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        kp4 kp4Var = this.p;
        if (kp4Var == null) {
            ed0.l("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        LinkedHashMap linkedHashMap = kp4Var.b;
        String str = this.q;
        jp7 jp7Var = (jp7) linkedHashMap.get(str);
        if (jp7Var != null) {
            return jp7Var;
        }
        jp7 jp7Var2 = new jp7();
        linkedHashMap.put(str, jp7Var2);
        return jp7Var2;
    }

    @Override // defpackage.w16
    public final pb4 g() {
        return (pb4) this.t.n;
    }

    @Override // defpackage.ym3
    public final ts0 h() {
        return this.s;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.m.hashCode() + (this.q.hashCode() * 31);
        Bundle bundle = this.n;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((pb4) this.t.n).hashCode() + ((this.s.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ep4.class.getSimpleName());
        sb.append("(" + this.q + ')');
        sb.append(" destination=");
        sb.append(this.m);
        return sb.toString();
    }
}
