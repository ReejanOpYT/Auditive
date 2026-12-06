package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pt5 extends v74 implements ServiceConnection {
    public static final /* synthetic */ int q = 0;
    public final ComponentName i;
    public final lt5 j;
    public final ArrayList k;
    public boolean l;
    public boolean m;
    public jt5 n;
    public boolean o;
    public s5 p;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public pt5(Context context, ComponentName componentName) {
        super(context, new p44((Object) componentName, (byte) 2));
        this.k = new ArrayList();
        this.i = componentName;
        this.j = new lt5();
    }

    @Override // defpackage.v74
    public final s74 a(String str, u74 u74Var) {
        if (str == null) {
            ed0.j("initialMemberRouteId cannot be null.");
            return null;
        }
        cc2 cc2Var = this.g;
        if (cc2Var != null) {
            List list = cc2Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((w64) list.get(i)).d().equals(str)) {
                    nt5 nt5Var = new nt5(this, str, u74Var);
                    this.k.add(nt5Var);
                    if (this.o) {
                        nt5Var.b(this.n);
                    }
                    l();
                    return nt5Var;
                }
            }
        }
        return null;
    }

    @Override // defpackage.v74
    public final t74 c(String str, u74 u74Var) {
        if (str != null) {
            return i(str, null, u74Var);
        }
        ed0.j("routeId cannot be null");
        return null;
    }

    @Override // defpackage.v74
    public final t74 d(String str, String str2) {
        if (str == null) {
            ed0.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return i(str, str2, u74.b);
        }
        ed0.j("routeGroupId cannot be null");
        return null;
    }

    @Override // defpackage.v74
    public final void e(y64 y64Var) {
        if (this.o) {
            jt5 jt5Var = this.n;
            int i = jt5Var.d;
            jt5Var.d = i + 1;
            jt5Var.b(10, i, 0, y64Var != null ? y64Var.a : null, null);
        }
        l();
    }

    public final void h() {
        if (this.m) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.i);
        try {
            this.m = this.a.bindService(intent, this, 4097);
        } catch (SecurityException unused) {
        }
    }

    public final ot5 i(String str, String str2, u74 u74Var) {
        cc2 cc2Var = this.g;
        if (cc2Var == null) {
            return null;
        }
        List list = cc2Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((w64) list.get(i)).d().equals(str)) {
                ot5 ot5Var = new ot5(this, str, str2, u74Var);
                this.k.add(ot5Var);
                if (this.o) {
                    ot5Var.b(this.n);
                }
                l();
                return ot5Var;
            }
        }
        return null;
    }

    public final void j() {
        if (this.n != null) {
            f(null);
            this.o = false;
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((kt5) arrayList.get(i)).c();
            }
            jt5 jt5Var = this.n;
            jt5Var.b(2, 0, 0, null, null);
            jt5Var.b.b.clear();
            jt5Var.a.getBinder().unlinkToDeath(jt5Var, 0);
            jt5Var.i.j.post(new it5(jt5Var, (byte) 0));
            this.n = null;
        }
    }

    public final void k() {
        if (this.m) {
            this.m = false;
            j();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void l() {
        if (!this.l || (this.e == null && this.k.isEmpty())) {
            k();
        } else {
            h();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.m) {
            j();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        jt5 jt5Var = new jt5(this, messenger);
                        int i = jt5Var.d;
                        jt5Var.d = i + 1;
                        jt5Var.g = i;
                        if (jt5Var.b(1, i, 4, null, null)) {
                            try {
                                jt5Var.a.getBinder().linkToDeath(jt5Var, 0);
                                this.n = jt5Var;
                                return;
                            } catch (RemoteException unused) {
                                jt5Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j();
    }

    public final String toString() {
        return "Service connection " + this.i.flattenToShortString();
    }
}
