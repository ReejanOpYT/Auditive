package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class on4 implements Runnable {
    public final InputStream i;
    public final Socket m;
    public final /* synthetic */ xn4 n;

    public on4(xn4 xn4Var, InputStream inputStream, Socket socket) {
        this.n = xn4Var;
        this.i = inputStream;
        this.m = socket;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        InputStream inputStream = this.i;
        xn4 xn4Var = this.n;
        Socket socket = this.m;
        OutputStream outputStream = null;
        try {
            try {
                OutputStream outputStream2 = socket.getOutputStream();
                try {
                    rn4 rn4Var = new rn4(xn4Var, new o11((byte) 5), this.i, outputStream2, socket.getInetAddress());
                    while (!socket.isClosed()) {
                        rn4Var.c();
                    }
                    xn4.c(outputStream2);
                } catch (Exception e) {
                    e = e;
                    outputStream = outputStream2;
                    if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                        xn4.e.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                    }
                    xn4.c(outputStream);
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    xn4.c(outputStream);
                    xn4.c(inputStream);
                    xn4.c(socket);
                    ((List) xn4Var.d.n).remove(this);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            xn4.c(inputStream);
            xn4.c(socket);
            ((List) xn4Var.d.n).remove(this);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
