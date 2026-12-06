package io.ktor.client.engine.cio;

import defpackage.ly2;
import defpackage.pz2;
import defpackage.qt3;
import defpackage.qz2;
import defpackage.tz2;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ExceptionsKt {
    public static final Throwable mapToKtor(Throwable th, ly2 ly2Var) {
        Throwable cause;
        Object obj;
        th.getClass();
        ly2Var.getClass();
        Throwable cause2 = th.getCause();
        Throwable th2 = null;
        if (cause2 != null) {
            while (true) {
                if ((cause2 != null ? cause2.getCause() : null) == null) {
                    break;
                }
                cause2 = cause2.getCause();
            }
            th2 = cause2;
        }
        if (th2 instanceof SocketTimeoutException) {
            Throwable cause3 = th.getCause();
            qt3 qt3Var = tz2.a;
            StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
            sb.append(ly2Var.a);
            sb.append(", socket_timeout=");
            qz2 qz2Var = (qz2) ly2Var.a(pz2.a);
            if (qz2Var == null || (obj = qz2Var.c) == null) {
                obj = "unknown";
            }
            sb.append(obj);
            sb.append("] ms");
            cause = new SocketTimeoutException(sb.toString());
            cause.initCause(cause3);
        } else {
            cause = th.getCause();
        }
        return cause == null ? th : cause;
    }
}
