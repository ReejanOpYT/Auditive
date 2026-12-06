package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ad2 implements ComponentCallbacks, View.OnCreateContextMenuListener, ym3, kp7, fp2, w16 {
    public static final Object c0 = new Object();
    public boolean A;
    public int B;
    public od2 C;
    public cd2 D;
    public ad2 F;
    public int G;
    public int H;
    public String I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean N;
    public ViewGroup O;
    public boolean P;
    public zc2 R;
    public boolean S;
    public boolean T;
    public String U;
    public an3 W;
    public x16 Y;
    public pb4 Z;
    public final ArrayList a0;
    public final xc2 b0;
    public Bundle m;
    public SparseArray n;
    public Bundle o;
    public Bundle q;
    public ad2 r;
    public int t;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int i = -1;
    public String p = UUID.randomUUID().toString();
    public String s = null;
    public Boolean u = null;
    public pd2 E = new pd2();
    public final boolean M = true;
    public boolean Q = true;
    public pm3 V = pm3.p;
    public final sl4 X = new sl4();

    public ad2() {
        new AtomicInteger();
        this.a0 = new ArrayList();
        this.b0 = new xc2(this);
        m();
    }

    public final Context A() {
        Context contextJ = j();
        if (contextJ != null) {
            return contextJ;
        }
        gc2.i(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void B(int i, int i2, int i3, int i4) {
        if (this.R == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        e().b = i;
        e().c = i2;
        e().d = i3;
        e().e = i4;
    }

    public final void C(Bundle bundle) {
        od2 od2Var = this.C;
        if (od2Var == null || !(od2Var.E || od2Var.F)) {
            this.q = bundle;
        } else {
            ed0.l("Fragment already added and state has been saved");
        }
    }

    public abstract y81 a();

    @Override // defpackage.fp2
    public final hp7 c() {
        Application application = null;
        if (this.C == null) {
            ed0.l("Can't access ViewModels from detached fragment");
            return null;
        }
        x16 x16Var = this.Y;
        if (x16Var != null) {
            return x16Var;
        }
        for (Context applicationContext = A().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && od2.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        x16 x16Var2 = new x16(application, this, this.q);
        this.Y = x16Var2;
        return x16Var2;
    }

    @Override // defpackage.fp2
    public final ll4 d() {
        Application application;
        Context applicationContext = A().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && od2.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ll4 ll4Var = new ll4(0);
        LinkedHashMap linkedHashMap = ll4Var.a;
        if (application != null) {
            linkedHashMap.put(gp7.d, application);
        }
        linkedHashMap.put(o90.t, this);
        linkedHashMap.put(o90.u, this);
        Bundle bundle = this.q;
        if (bundle != null) {
            linkedHashMap.put(o90.v, bundle);
        }
        return ll4Var;
    }

    public final zc2 e() {
        zc2 zc2Var = this.R;
        if (zc2Var != null) {
            return zc2Var;
        }
        zc2 zc2Var2 = new zc2();
        Object obj = c0;
        zc2Var2.f = obj;
        zc2Var2.g = obj;
        zc2Var2.h = obj;
        zc2Var2.i = null;
        this.R = zc2Var2;
        return zc2Var2;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.kp7
    public final jp7 f() {
        if (this.C == null) {
            ed0.l("Can't access ViewModels from detached fragment");
            return null;
        }
        if (k() == 1) {
            ed0.l("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.C.L.d;
        jp7 jp7Var = (jp7) map.get(this.p);
        if (jp7Var != null) {
            return jp7Var;
        }
        jp7 jp7Var2 = new jp7();
        map.put(this.p, jp7Var2);
        return jp7Var2;
    }

    @Override // defpackage.w16
    public final pb4 g() {
        return (pb4) this.Z.n;
    }

    @Override // defpackage.ym3
    public final ts0 h() {
        return this.W;
    }

    public final od2 i() {
        if (this.D != null) {
            return this.E;
        }
        gc2.i(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final Context j() {
        cd2 cd2Var = this.D;
        if (cd2Var == null) {
            return null;
        }
        return cd2Var.t;
    }

    public final int k() {
        pm3 pm3Var = this.V;
        return (pm3Var == pm3.m || this.F == null) ? pm3Var.ordinal() : Math.min(pm3Var.ordinal(), this.F.k());
    }

    public final od2 l() {
        od2 od2Var = this.C;
        if (od2Var != null) {
            return od2Var;
        }
        gc2.i(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final void m() {
        this.W = new an3(this, true);
        this.Z = new pb4(new u44(this, new pi3(this, (byte) 24)));
        this.Y = null;
        ArrayList arrayList = this.a0;
        xc2 xc2Var = this.b0;
        if (arrayList.contains(xc2Var)) {
            return;
        }
        if (this.i < 0) {
            arrayList.add(xc2Var);
            return;
        }
        ad2 ad2Var = xc2Var.a;
        ((u44) ad2Var.Z.m).a();
        o90.u(ad2Var);
    }

    public final void n() {
        m();
        this.U = this.p;
        this.p = UUID.randomUUID().toString();
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.B = 0;
        this.C = null;
        this.E = new pd2();
        this.D = null;
        this.G = 0;
        this.H = 0;
        this.I = null;
        this.J = false;
        this.K = false;
    }

    public final boolean o() {
        if (this.J) {
            return true;
        }
        od2 od2Var = this.C;
        if (od2Var != null) {
            ad2 ad2Var = this.F;
            od2Var.getClass();
            if (ad2Var == null ? false : ad2Var.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.N = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        cd2 cd2Var = this.D;
        rq2 rq2Var = cd2Var == null ? null : cd2Var.s;
        if (rq2Var != null) {
            rq2Var.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            gc2.i(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.N = true;
    }

    public final boolean p() {
        return this.B > 0;
    }

    public void q(int i, int i2, Intent intent) {
        if (od2.G(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void r(rq2 rq2Var) {
        this.N = true;
        cd2 cd2Var = this.D;
        if ((cd2Var == null ? null : cd2Var.s) != null) {
            this.N = true;
        }
    }

    public abstract void s(Bundle bundle);

    public abstract void t();

    public final String toString() {
        StringBuilder sb = new StringBuilder(Token.CASE);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.p);
        if (this.G != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.G));
        }
        if (this.I != null) {
            sb.append(" tag=");
            sb.append(this.I);
        }
        sb.append(")");
        return sb.toString();
    }

    public abstract void u();

    public LayoutInflater v(Bundle bundle) {
        cd2 cd2Var = this.D;
        if (cd2Var == null) {
            ed0.l("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        rq2 rq2Var = cd2Var.w;
        LayoutInflater layoutInflaterCloneInContext = rq2Var.getLayoutInflater().cloneInContext(rq2Var);
        layoutInflaterCloneInContext.setFactory2(this.E.f);
        return layoutInflaterCloneInContext;
    }

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y();

    public void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.E.L();
        this.A = true;
        f();
    }
}
