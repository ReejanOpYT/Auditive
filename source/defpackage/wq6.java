package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.SocketChannel;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wq6 extends uq6 implements pq6 {
    public final c96 u;
    public final xq6 v;
    public final SocketChannel w;

    public wq6(SocketChannel socketChannel, c96 c96Var, xq6 xq6Var) {
        c96Var.getClass();
        this.u = c96Var;
        this.v = xq6Var;
        this.w = socketChannel;
        if (socketChannel.isBlocking()) {
            ed0.j("Channel need to be configured as non-blocking.");
            throw null;
        }
    }

    @Override // defpackage.uq6
    public final mp5 B(oa0 oa0Var) {
        SocketChannel socketChannel = this.w;
        socketChannel.getClass();
        c96 c96Var = this.u;
        c96Var.getClass();
        n91 n91Var = wg1.a;
        e81 e81Var = e81.n;
        qz0 qz0Var = new qz0("cio-to-nio-writer");
        e81Var.getClass();
        return j90.V(this, kh7.G(e81Var, qz0Var), oa0Var, new nc0(this, this.v, oa0Var, c96Var, socketChannel, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(SocketAddress socketAddress, dy0 dy0Var) throws IOException {
        vq6 vq6Var;
        String hostAddress;
        InetAddress address;
        InetAddress address2;
        String hostAddress2;
        InetAddress address3;
        if (dy0Var instanceof vq6) {
            vq6Var = (vq6) dy0Var;
            int i = vq6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq6Var.n = i - Integer.MIN_VALUE;
            } else {
                vq6Var = new vq6(this, dy0Var);
            }
        } else {
            vq6Var = new vq6(this, dy0Var);
        }
        Object obj = vq6Var.i;
        int i2 = vq6Var.n;
        c96 c96Var = this.u;
        SocketChannel socketChannel = this.w;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            if (socketChannel.connect(socketAddress)) {
                return this;
            }
            b86 b86Var = b86.CONNECT;
            r(b86Var, true);
            vq6Var.n = 1;
            if (((h6) c96Var).C(this, b86Var, vq6Var) != vz0Var) {
            }
            return vz0Var;
        }
        if (i2 != 1 && i2 != 2) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        while (true) {
            if (socketChannel.finishConnect()) {
                boolean z = yb3.a;
                SocketAddress localAddress = z ? socketChannel.getLocalAddress() : socketChannel.socket().getLocalSocketAddress();
                SocketAddress remoteAddress = z ? socketChannel.getRemoteAddress() : socketChannel.socket().getRemoteSocketAddress();
                if (localAddress == null || remoteAddress == null) {
                    break;
                }
                InetSocketAddress inetSocketAddress = localAddress instanceof InetSocketAddress ? (InetSocketAddress) localAddress : null;
                InetSocketAddress inetSocketAddress2 = remoteAddress instanceof InetSocketAddress ? (InetSocketAddress) remoteAddress : null;
                if (inetSocketAddress != null || inetSocketAddress2 != null) {
                    String str = VideoStream.RESOLUTION_UNKNOWN;
                    if (inetSocketAddress == null || (address3 = inetSocketAddress.getAddress()) == null || (hostAddress = address3.getHostAddress()) == null) {
                        hostAddress = VideoStream.RESOLUTION_UNKNOWN;
                    }
                    if (inetSocketAddress2 != null && (address2 = inetSocketAddress2.getAddress()) != null && (hostAddress2 = address2.getHostAddress()) != null) {
                        str = hostAddress2;
                    }
                    boolean zIsAnyLocalAddress = (inetSocketAddress2 == null || (address = inetSocketAddress2.getAddress()) == null) ? false : address.isAnyLocalAddress();
                    if (ua3.m(inetSocketAddress != null ? Integer.valueOf(inetSocketAddress.getPort()) : null, inetSocketAddress2 != null ? Integer.valueOf(inetSocketAddress2.getPort()) : null) && (zIsAnyLocalAddress || hostAddress.equals(str))) {
                        if (z) {
                            socketChannel.close();
                        } else {
                            socketChannel.socket().close();
                        }
                    }
                }
                r(b86.CONNECT, false);
                return this;
            }
            b86 b86Var2 = b86.CONNECT;
            r(b86Var2, true);
            vq6Var.n = 2;
            if (((h6) c96Var).C(this, b86Var2, vq6Var) == vz0Var) {
                return vz0Var;
            }
        }
        ed0.l("localAddress and remoteAddress should not be null.");
        return null;
    }

    @Override // defpackage.h86
    public final SocketChannel j() {
        return this.w;
    }

    @Override // defpackage.uq6
    public final Throwable w() {
        c96 c96Var = this.u;
        try {
            this.w.close();
            close();
            ((h6) c96Var).w(this);
            return null;
        } catch (Throwable th) {
            ((h6) c96Var).w(this);
            return th;
        }
    }

    @Override // defpackage.uq6
    public final pv7 x(oa0 oa0Var) {
        SocketChannel socketChannel = this.w;
        socketChannel.getClass();
        c96 c96Var = this.u;
        c96Var.getClass();
        n91 n91Var = wg1.a;
        e81 e81Var = e81.n;
        qz0 qz0Var = new qz0("cio-from-nio-reader");
        e81Var.getClass();
        return oe.T(this, kh7.G(e81Var, qz0Var), oa0Var, new lc0(this, this.v, oa0Var, socketChannel, c96Var, null));
    }
}
