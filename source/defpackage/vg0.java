package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vg0 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ConnectivityManager m;

    public /* synthetic */ vg0(ConnectivityManager connectivityManager, byte b) {
        this.i = b;
        this.m = connectivityManager;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        boolean z = true;
        ConnectivityManager connectivityManager = this.m;
        Network network = (Network) obj;
        switch (b) {
            case 0:
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if ((networkCapabilities == null || !networkCapabilities.hasTransport(1)) && (networkCapabilities == null || !networkCapabilities.hasTransport(3))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                List<LinkAddress> linkAddresses = linkProperties != null ? linkProperties.getLinkAddresses() : null;
                if (linkAddresses == null) {
                    linkAddresses = pt1.i;
                }
                return new sr(linkAddresses, (byte) 1);
        }
    }
}
