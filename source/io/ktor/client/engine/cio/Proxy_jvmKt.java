package io.ktor.client.engine.cio;

import defpackage.on0;
import io.ktor.http.Url;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Proxy_jvmKt {
    public static final Proxy lookupGlobalProxy(Url url) {
        URI uri;
        url.getClass();
        try {
            uri = new URI(url.toString());
        } catch (URISyntaxException unused) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
        listSelect.getClass();
        if (listSelect.isEmpty()) {
            return null;
        }
        Proxy proxy = (Proxy) on0.k0(listSelect);
        if (listSelect.size() == 1 && proxy.type() == Proxy.Type.DIRECT) {
            return null;
        }
        return proxy;
    }
}
