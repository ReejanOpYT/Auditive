package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qi7 extends t20 {
    public final byte[] p;
    public final DatagramPacket q;
    public Uri r;
    public DatagramSocket s;
    public MulticastSocket t;
    public InetAddress u;
    public boolean v;
    public int w;

    public qi7() {
        super(true);
        byte[] bArr = new byte[2000];
        this.p = bArr;
        this.q = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.u31
    public final void close() {
        this.r = null;
        MulticastSocket multicastSocket = this.t;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.u;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.t = null;
        }
        DatagramSocket datagramSocket = this.s;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.s = null;
        }
        this.u = null;
        this.w = 0;
        if (this.v) {
            this.v = false;
            c();
        }
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) throws pi7 {
        DatagramSocket datagramSocket;
        Uri uri = y31Var.a;
        this.r = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.r.getPort();
        e();
        try {
            this.u = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.u, port);
            if (this.u.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.t = multicastSocket;
                multicastSocket.joinGroup(this.u);
                datagramSocket = this.t;
                this.s = datagramSocket;
            } else {
                DatagramSocket datagramSocket2 = new DatagramSocket(inetSocketAddress);
                this.s = datagramSocket2;
                datagramSocket = datagramSocket2;
            }
            datagramSocket.setSoTimeout(8000);
            this.v = true;
            h(y31Var);
            return -1L;
        } catch (IOException e) {
            throw new pi7(e, 2001);
        } catch (SecurityException e2) {
            throw new pi7(e2, 2006);
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws pi7 {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.w;
        DatagramPacket datagramPacket = this.q;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.s;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.w = length;
                b(length);
            } catch (SocketTimeoutException e) {
                throw new pi7(e, 2002);
            } catch (IOException e2) {
                throw new pi7(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.w;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.p, length2 - i4, bArr, i, iMin);
        this.w -= iMin;
        return iMin;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.r;
    }
}
