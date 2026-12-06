package io.ktor.client.engine.cio;

import defpackage.sf2;
import defpackage.u07;
import defpackage.zw2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CIOEngineConfig extends zw2 {
    private final EndpointConfig endpoint = new EndpointConfig();
    private final u07 https = new u07();
    private int maxConnectionsCount = 1000;
    private long requestTimeout = 15000;

    public final EndpointConfig getEndpoint() {
        return this.endpoint;
    }

    public final u07 getHttps() {
        return this.https;
    }

    public final int getMaxConnectionsCount() {
        return this.maxConnectionsCount;
    }

    public final long getRequestTimeout() {
        return this.requestTimeout;
    }

    public final u07 https(sf2 sf2Var) {
        sf2Var.getClass();
        u07 u07Var = this.https;
        sf2Var.invoke(u07Var);
        return u07Var;
    }

    public final void setMaxConnectionsCount(int i) {
        this.maxConnectionsCount = i;
    }

    public final void setRequestTimeout(long j) {
        this.requestTimeout = j;
    }
}
