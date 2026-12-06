package org.jsoup.helper;

import java.lang.reflect.Constructor;
import java.net.Proxy;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
class RequestDispatch {
    static Constructor<RequestExecutor> clientConstructor;

    static {
        try {
            clientConstructor = Class.forName("org.jsoup.helper.HttpClientExecutor").getConstructor(HttpConnection.Request.class, HttpConnection.Response.class);
        } catch (Exception unused) {
        }
    }

    public static RequestExecutor get(HttpConnection.Request request, HttpConnection.Response response) {
        Constructor<RequestExecutor> constructor;
        boolean z = Boolean.parseBoolean(System.getProperty(SharedConstants.UseHttpClient, "true"));
        if (request.sslSocketFactory() != null) {
            z = false;
        }
        Proxy proxy = request.proxy();
        if (!((proxy == null || proxy.type() != Proxy.Type.SOCKS) ? z : false) || (constructor = clientConstructor) == null) {
            return new UrlConnectionExecutor(request, response);
        }
        try {
            return constructor.newInstance(request, response);
        } catch (Exception unused) {
            return new UrlConnectionExecutor(request, response);
        }
    }
}
