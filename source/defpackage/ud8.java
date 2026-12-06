package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud8 implements zp3 {
    public static final Object o = new Object();
    public static final o78 p = new o78((byte) 1);
    public static final boolean q;
    public static final tl6 r;
    public volatile Object i;
    public volatile od8 m;
    public volatile td8 n;

    static {
        boolean z;
        tl6 rd8Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        q = z;
        String property = System.getProperty("java.runtime.name", VideoStream.RESOLUTION_UNKNOWN);
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                rd8Var = new sd8();
            } catch (Error | Exception e) {
                try {
                    rd8Var = new qd8();
                } catch (Error | Exception e2) {
                    th3 = e2;
                    rd8Var = new rd8();
                }
                th = th3;
                th2 = e;
            }
        } else {
            try {
                rd8Var = new qd8();
            } catch (NoClassDefFoundError unused2) {
                rd8Var = new rd8();
            }
        }
        th = null;
        th2 = null;
        r = rd8Var;
        if (th != null) {
            o78 o78Var = p;
            Logger loggerB = o78Var.b();
            Level level = Level.SEVERE;
            loggerB.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            o78Var.b().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void b(td8 td8Var) {
        td8Var.a = null;
        while (true) {
            td8 td8Var2 = this.n;
            if (td8Var2 != td8.c) {
                td8 td8Var3 = null;
                while (td8Var2 != null) {
                    td8 td8Var4 = td8Var2.b;
                    if (td8Var2.a != null) {
                        td8Var3 = td8Var2;
                    } else if (td8Var3 != null) {
                        td8Var3.b = td8Var4;
                        if (td8Var3.a == null) {
                        }
                    } else if (!r.D(this, td8Var2, td8Var4)) {
                    }
                    td8Var2 = td8Var4;
                }
                return;
            }
            return;
        }
    }
}
