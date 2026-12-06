package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ds4 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ zk5 a;
    public final /* synthetic */ es4 b;

    public ds4(zk5 zk5Var, es4 es4Var) {
        this.a = zk5Var;
        this.b = es4Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        this.a.o(Boolean.valueOf(this.b.a()));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        this.a.o(Boolean.valueOf(networkCapabilities.hasCapability(12) && this.b.a()));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        this.a.o(Boolean.valueOf(this.b.a()));
    }
}
