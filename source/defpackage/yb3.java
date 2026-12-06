package defpackage;

import java.io.IOException;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.SocketChannel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb3 {
    public static final boolean a;

    static {
        boolean z;
        try {
            Class.forName("java.net.StandardSocketOptions");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
    }

    public static final void a(SocketChannel socketChannel, xq6 xq6Var) throws IOException {
        xq6Var.getClass();
        int i = xq6Var.c;
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        boolean z = a;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (z) {
                socketChannel.setOption((SocketOption<Integer>) StandardSocketOptions.SO_LINGER, Integer.valueOf(iIntValue));
            } else {
                socketChannel.socket().setSoLinger(true, iIntValue);
            }
        }
        if (z) {
            socketChannel.setOption((SocketOption<Boolean>) StandardSocketOptions.TCP_NODELAY, Boolean.valueOf(xq6Var.b));
        } else {
            socketChannel.socket().setTcpNoDelay(xq6Var.b);
        }
    }
}
