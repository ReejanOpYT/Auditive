package io.ktor.client.engine.cio;

import com.metrolist.innertubex.sabr.SabrMediaStream;
import defpackage.qc1;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class EndpointConfig {
    private boolean allowHalfClose;
    private int maxConnectionsPerRoute = 100;
    private long keepAliveTime = SabrMediaStream.RETRY_MAX_DELAY_MS;
    private int pipelineMaxSize = 20;
    private long connectTimeout = SabrMediaStream.RETRY_MAX_DELAY_MS;
    private long socketTimeout = Long.MAX_VALUE;
    private int connectAttempts = 1;

    public final boolean getAllowHalfClose() {
        return this.allowHalfClose;
    }

    public final int getConnectAttempts() {
        return this.connectAttempts;
    }

    public final long getConnectTimeout() {
        return this.connectTimeout;
    }

    public final long getKeepAliveTime() {
        return this.keepAliveTime;
    }

    public final int getMaxConnectionsPerRoute() {
        return this.maxConnectionsPerRoute;
    }

    public final int getPipelineMaxSize() {
        return this.pipelineMaxSize;
    }

    public final long getSocketTimeout() {
        return this.socketTimeout;
    }

    @qc1
    public final void setAllowHalfClose(boolean z) {
        this.allowHalfClose = z;
    }

    public final void setConnectAttempts(int i) {
        this.connectAttempts = i;
    }

    public final void setConnectTimeout(long j) {
        this.connectTimeout = j;
    }

    public final void setKeepAliveTime(long j) {
        this.keepAliveTime = j;
    }

    public final void setMaxConnectionsPerRoute(int i) {
        this.maxConnectionsPerRoute = i;
    }

    public final void setPipelineMaxSize(int i) {
        this.pipelineMaxSize = i;
    }

    public final void setSocketTimeout(long j) {
        this.socketTimeout = j;
    }
}
