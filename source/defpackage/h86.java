package defpackage;

import java.io.Closeable;
import java.nio.channels.SocketChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h86 implements Closeable, fh1 {
    public static final /* synthetic */ long n = ur.a.objectFieldOffset(h86.class.getDeclaredField("_interestedOps"));
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final y83 m = new y83();
    private volatile /* synthetic */ int _interestedOps = 0;

    @Override // defpackage.fh1
    public void a() {
        close();
    }

    public abstract SocketChannel j();

    public final int n() {
        return this._interestedOps;
    }

    public final void r(b86 b86Var, boolean z) {
        byte b = b86Var.i;
        while (true) {
            int i = this._interestedOps;
            h86 h86Var = this;
            if (ur.a.compareAndSwapInt(h86Var, n, i, z ? i | b : (~b) & i)) {
                return;
            } else {
                this = h86Var;
            }
        }
    }
}
