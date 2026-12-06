package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wn4 implements Runnable {
    public final /* synthetic */ byte i;
    public boolean m;
    public Object n;
    public final Object o;

    public wn4(an3 an3Var, om3 om3Var) {
        this.i = (byte) 1;
        om3Var.getClass();
        this.n = an3Var;
        this.o = om3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.i) {
            case 0:
                try {
                    ((xn4) this.o).b.bind(new InetSocketAddress(((xn4) this.o).a, 0));
                    this.m = true;
                    do {
                        try {
                            Socket socketAccept = ((xn4) this.o).b.accept();
                            socketAccept.setSoTimeout(5000);
                            InputStream inputStream = socketAccept.getInputStream();
                            xn4 xn4Var = (xn4) this.o;
                            xn4Var.d.D(new on4(xn4Var, inputStream, socketAccept));
                        } catch (IOException e) {
                            xn4.e.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((xn4) this.o).b.isClosed());
                } catch (IOException e2) {
                    this.n = e2;
                    return;
                }
                break;
            default:
                if (!this.m) {
                    ((an3) this.n).z((om3) this.o);
                    this.m = true;
                }
                break;
        }
    }

    public wn4(xn4 xn4Var) {
        this.i = (byte) 0;
        this.o = xn4Var;
        this.m = false;
    }
}
