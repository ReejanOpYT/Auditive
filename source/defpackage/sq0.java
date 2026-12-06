package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.auditive.app.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sq0 extends Activity implements kp7, fp2, w16, ex4, v5, ym3, mf3 {
    private static final mq0 Companion = new mq0();
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public boolean B;
    public final lz6 C;
    public final lz6 D;
    public final an3 i;
    public final tx0 m;
    public final q84 n;
    public final pb4 o;
    public jp7 p;
    public final oq0 q;
    public final lz6 r;
    public final AtomicInteger s;
    public final qq0 t;
    public final CopyOnWriteArrayList u;
    public final CopyOnWriteArrayList v;
    public final CopyOnWriteArrayList w;
    public final CopyOnWriteArrayList x;
    public final CopyOnWriteArrayList y;
    public final CopyOnWriteArrayList z;

    public sq0() {
        final byte b = 1;
        an3 an3Var = new an3(this, true);
        this.i = an3Var;
        this.m = new tx0();
        final rq2 rq2Var = (rq2) this;
        final byte b2 = 0;
        this.n = new q84(new gq0(rq2Var, b2));
        u44 u44Var = new u44(this, new pi3(this, (byte) 24));
        pb4 pb4Var = new pb4(u44Var);
        this.o = pb4Var;
        this.q = new oq0(rq2Var);
        this.r = new lz6(new rq0(rq2Var, (byte) 2));
        this.s = new AtomicInteger();
        this.t = new qq0(rq2Var);
        this.u = new CopyOnWriteArrayList();
        this.v = new CopyOnWriteArrayList();
        this.w = new CopyOnWriteArrayList();
        this.x = new CopyOnWriteArrayList();
        this.y = new CopyOnWriteArrayList();
        this.z = new CopyOnWriteArrayList();
        an3Var.a(new vm3() { // from class: hq0
            @Override // defpackage.vm3
            public final void h(ym3 ym3Var, om3 om3Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                rq2 rq2Var2 = rq2Var;
                switch (b3) {
                    case 0:
                        if (om3Var == om3.ON_STOP && (window = rq2Var2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (om3Var == om3.ON_DESTROY) {
                            rq2Var2.m.b = null;
                            if (!rq2Var2.isChangingConfigurations()) {
                                rq2Var2.f().a();
                            }
                            oq0 oq0Var = rq2Var2.q;
                            rq2 rq2Var3 = oq0Var.o;
                            rq2Var3.getWindow().getDecorView().removeCallbacks(oq0Var);
                            rq2Var3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(oq0Var);
                        }
                        break;
                }
            }
        });
        an3Var.a(new vm3() { // from class: hq0
            @Override // defpackage.vm3
            public final void h(ym3 ym3Var, om3 om3Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                rq2 rq2Var2 = rq2Var;
                switch (b3) {
                    case 0:
                        if (om3Var == om3.ON_STOP && (window = rq2Var2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (om3Var == om3.ON_DESTROY) {
                            rq2Var2.m.b = null;
                            if (!rq2Var2.isChangingConfigurations()) {
                                rq2Var2.f().a();
                            }
                            oq0 oq0Var = rq2Var2.q;
                            rq2 rq2Var3 = oq0Var.o;
                            rq2Var3.getWindow().getDecorView().removeCallbacks(oq0Var);
                            rq2Var3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(oq0Var);
                        }
                        break;
                }
            }
        });
        an3Var.a(new sr5(rq2Var, b));
        u44Var.a();
        o90.u(this);
        ((pb4) pb4Var.n).M("android:support:activity-result", new iq0(rq2Var, b2));
        j(new jq0(rq2Var, b2));
        this.C = new lz6(new rq0(rq2Var, b2));
        this.D = new lz6(new rq0(rq2Var, (byte) 3));
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.q.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ex4
    public final dx4 b() {
        return (dx4) this.D.getValue();
    }

    @Override // defpackage.fp2
    public final ll4 d() {
        ll4 ll4Var = new ll4(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = ll4Var.a;
        if (application != null) {
            Application application2 = getApplication();
            application2.getClass();
            linkedHashMap.put(gp7.d, application2);
        }
        linkedHashMap.put(o90.t, this);
        linkedHashMap.put(o90.u, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(o90.v, extras);
        }
        return ll4Var;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        getWindow().getDecorView().getClass();
        WeakHashMap weakHashMap = vo7.a;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        getWindow().getDecorView().getClass();
        WeakHashMap weakHashMap = vo7.a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // defpackage.v5
    public final qq0 e() {
        return this.t;
    }

    @Override // defpackage.kp7
    public final jp7 f() {
        if (getApplication() == null) {
            ed0.l("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        jp7 jp7Var = this.p;
        if (jp7Var == null) {
            nq0 nq0Var = (nq0) getLastNonConfigurationInstance();
            if (nq0Var != null) {
                this.p = nq0Var.a;
            }
            jp7Var = this.p;
            if (jp7Var == null) {
                jp7Var = new jp7();
                this.p = jp7Var;
            }
        }
        jp7Var.getClass();
        return jp7Var;
    }

    @Override // defpackage.w16
    public final pb4 g() {
        return (pb4) this.o.n;
    }

    @Override // defpackage.ym3
    public final ts0 h() {
        return this.i;
    }

    public final void j(gx4 gx4Var) {
        tx0 tx0Var = this.m;
        tx0Var.getClass();
        sq0 sq0Var = tx0Var.b;
        if (sq0Var != null) {
            gx4Var.a(sq0Var);
        }
        tx0Var.a.add(gx4Var);
    }

    public final void k() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final void l(Bundle bundle) {
        super.onCreate(bundle);
        int i = gv5.i;
        ev5.b(this);
    }

    public final void m(Bundle bundle) {
        bundle.getClass();
        this.i.B(pm3.n);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.t.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        b().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            ((lw0) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.o.J(bundle);
        tx0 tx0Var = this.m;
        tx0Var.getClass();
        tx0Var.b = this;
        Iterator it = tx0Var.a.iterator();
        while (it.hasNext()) {
            ((gx4) it.next()).a(this);
        }
        l(bundle);
        int i = gv5.i;
        ev5.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.n.n).iterator();
        while (it.hasNext()) {
            ((id2) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.n.n).iterator();
            while (it.hasNext()) {
                if (((id2) it.next()).a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.A = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.A = false;
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                ((lw0) it.next()).accept(new eh4(z));
            }
        } catch (Throwable th) {
            this.A = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.w.iterator();
        while (it.hasNext()) {
            ((lw0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.n.n).iterator();
        while (it.hasNext()) {
            ((id2) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.B = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.B = false;
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                ((lw0) it.next()).accept(new r65(z));
            }
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.n.n).iterator();
        while (it.hasNext()) {
            ((id2) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.t.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        nq0 nq0Var;
        jp7 jp7Var = this.p;
        if (jp7Var == null && (nq0Var = (nq0) getLastNonConfigurationInstance()) != null) {
            jp7Var = nq0Var.a;
        }
        if (jp7Var == null) {
            return null;
        }
        nq0 nq0Var2 = new nq0();
        nq0Var2.a = jp7Var;
        return nq0Var2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        an3 an3Var = this.i;
        if (an3Var != null) {
            an3Var.getClass();
            an3Var.B(pm3.n);
        }
        m(bundle);
        this.o.K(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            ((lw0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (pb7.a()) {
                jl6.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            pf2 pf2Var = (pf2) this.r.getValue();
            synchronized (pf2Var.a) {
                try {
                    pf2Var.b = true;
                    Iterator it = pf2Var.c.iterator();
                    while (it.hasNext()) {
                        ((qf2) it.next()).b();
                    }
                    pf2Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.q.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.q.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.q.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.A) {
            return;
        }
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((lw0) it.next()).accept(new eh4(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.B) {
            return;
        }
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((lw0) it.next()).accept(new r65(z));
        }
    }
}
