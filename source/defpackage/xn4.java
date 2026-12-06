package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xn4 {
    public static final Logger e;
    public final String a;
    public volatile ServerSocket b;
    public Thread c;
    public final pj0 d = new pj0((byte) 5);

    static {
        Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
        Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
        Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
        e = Logger.getLogger(xn4.class.getName());
    }

    public xn4(String str) {
        this.a = str;
    }

    public static String a(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e2) {
            e.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e2);
            return null;
        }
    }

    public static un4 b(int i, String str, String str2) {
        byte[] bytes;
        pn4 pn4Var = new pn4(str);
        if (str2 == null) {
            return new un4(i, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        String str3 = "US-ASCII";
        String str4 = pn4Var.b;
        try {
            if (!Charset.forName(str4 == null ? "US-ASCII" : str4).newEncoder().canEncode(str2) && str4 == null) {
                pn4Var = new pn4(str + "; charset=UTF-8");
            }
            String str5 = pn4Var.b;
            if (str5 != null) {
                str3 = str5;
            }
            bytes = str2.getBytes(str3);
        } catch (UnsupportedEncodingException e2) {
            e.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e2);
            bytes = new byte[0];
        }
        return new un4(i, pn4Var.a, new ByteArrayInputStream(bytes), bytes.length);
    }

    public static final void c(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e2) {
                e.log(Level.SEVERE, "Could not close", (Throwable) e2);
            }
        }
    }

    public static boolean g(un4 un4Var) {
        String str = un4Var.m;
        if (str != null) {
            return str.toLowerCase().contains("text/") || str.toLowerCase().contains("/json");
        }
        return false;
    }

    public abstract un4 d(rn4 rn4Var);

    public final void e() throws IOException {
        this.b = new ServerSocket();
        this.b.setReuseAddress(true);
        wn4 wn4Var = new wn4(this);
        Thread thread = new Thread(wn4Var);
        this.c = thread;
        thread.setDaemon(true);
        this.c.setName("NanoHttpd Main Listener");
        this.c.start();
        while (!wn4Var.m && ((IOException) wn4Var.n) == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = (IOException) wn4Var.n;
        if (iOException != null) {
            throw iOException;
        }
    }

    public void f() {
        try {
            c(this.b);
            for (on4 on4Var : new ArrayList((List) this.d.n)) {
                c(on4Var.i);
                c(on4Var.m);
            }
            Thread thread = this.c;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e2) {
            e.log(Level.SEVERE, "Could not stop all connections", (Throwable) e2);
        }
    }
}
