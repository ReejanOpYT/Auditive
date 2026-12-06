package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t48 extends j18 {
    public static final rt3 g = new rt3("AppVisibilityProxy", null);
    public static final boolean h = true;
    public final Set e;
    public byte f;

    public t48() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 1);
        this.e = Collections.synchronizedSet(new HashSet());
        this.f = h ? (byte) 1 : (byte) 0;
    }

    @Override // defpackage.j18
    public final boolean m(int i, Parcel parcel, Parcel parcel2) {
        byte b = 1;
        if (i == 1) {
            fv4 fv4Var = new fv4(this);
            parcel2.writeNoException();
            a68.c(parcel2, fv4Var);
            return true;
        }
        Set set = this.e;
        rt3 rt3Var = g;
        if (i == 2) {
            Log.i(rt3Var.a, rt3Var.c("onAppEnteredForeground", new Object[0]));
            this.f = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((s58) it.next()).a.p();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        Log.i(rt3Var.a, rt3Var.c("onAppEnteredBackground", new Object[0]));
        this.f = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            u58 u58Var = ((s58) it2.next()).a;
            u58.f.b("Stopping RouteDiscovery.", new Object[0]);
            u58Var.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                bp7 bp7Var = u58Var.e;
                e84 e84VarD = (e84) bp7Var.n;
                if (e84VarD == null) {
                    e84VarD = e84.d((Context) bp7Var.m);
                    bp7Var.n = e84VarD;
                }
                e84VarD.h(u58Var);
            } else {
                new lt5(Looper.getMainLooper(), (byte) 3).post(new t58(u58Var, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
