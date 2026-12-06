package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class is4 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ is4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(Network network) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 1:
                ((q84) this.b).G(network, true);
                break;
            case 2:
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 0:
                pt3.e().b(js4.i, "Network capabilities changed: " + networkCapabilities, new Throwable[0]);
                js4 js4Var = (js4) this.b;
                js4Var.c(js4Var.f());
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.a) {
            case 2:
                ((u68) this.b).b(network, linkProperties);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                pt3.e().b(js4.i, "Network connection lost", new Throwable[0]);
                js4 js4Var = (js4) this.b;
                js4Var.c(js4Var.f());
                return;
            case 1:
                ((q84) this.b).G(network, false);
                return;
            default:
                u68 u68Var = (u68) this.b;
                synchronized (u68Var.h) {
                    try {
                        u68.l.b("the network is lost", new Object[0]);
                        if (u68Var.e.remove(network)) {
                            u68Var.d.remove(network);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                u68Var.c();
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.a) {
            case 2:
                u68 u68Var = (u68) this.b;
                synchronized (u68Var.h) {
                    u68.l.b("all networks are unavailable.", new Object[0]);
                    u68Var.d.clear();
                    u68Var.e.clear();
                    break;
                }
                u68Var.c();
                return;
            default:
                super.onUnavailable();
                return;
        }
    }
}
