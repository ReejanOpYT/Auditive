package org.jsoup.helper;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
abstract class RequestExecutor {
    final HttpConnection.Response prevRes;
    final HttpConnection.Request req;

    public RequestExecutor(HttpConnection.Request request, HttpConnection.Response response) {
        this.req = request;
        this.prevRes = response;
    }

    public abstract HttpConnection.Response execute();

    public abstract InputStream responseBody();

    public abstract void safeClose();
}
