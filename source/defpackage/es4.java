package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class es4 {
    public final ConnectivityManager a;
    public final rp5 b;

    public es4(Context context) {
        jc0 jc0VarB = oe.b(kh7.G(tl6.i(), wg1.a));
        Object systemService = context.getSystemService("connectivity");
        cy0 cy0Var = null;
        this.a = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.b = vf1.M(o90.t(new ae0(new x6(this, cy0Var, (byte) 16), mt1.i, -2, v80.i)), jc0VarB, yk6.a, Boolean.valueOf(a()));
    }

    public final boolean a() {
        Object dx5Var;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.a;
            boolean zHasCapability = false;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                zHasCapability = networkCapabilities.hasCapability(12);
            }
            dx5Var = Boolean.valueOf(zHasCapability);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Object obj = Boolean.FALSE;
        if (dx5Var instanceof dx5) {
            dx5Var = obj;
        }
        return ((Boolean) dx5Var).booleanValue();
    }
}
