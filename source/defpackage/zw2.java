package defpackage;

import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zw2 {
    private nz0 dispatcher;
    private boolean pipelining;
    private Proxy proxy;
    private int threadsCount = 4;

    @qc1
    public static /* synthetic */ void getThreadsCount$annotations() {
    }

    public final nz0 getDispatcher() {
        return this.dispatcher;
    }

    public final boolean getPipelining() {
        return this.pipelining;
    }

    public final Proxy getProxy() {
        return this.proxy;
    }

    public final int getThreadsCount() {
        return this.threadsCount;
    }

    public final void setDispatcher(nz0 nz0Var) {
        this.dispatcher = nz0Var;
    }

    public final void setPipelining(boolean z) {
        this.pipelining = z;
    }

    public final void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public final void setThreadsCount(int i) {
        this.threadsCount = i;
    }
}
