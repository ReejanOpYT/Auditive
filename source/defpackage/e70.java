package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e70 implements qq6 {
    public static final d70 a = new d70();

    @Override // defpackage.qq6
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.qq6
    public final boolean b() {
        boolean z = c70.d;
        return c70.d;
    }

    @Override // defpackage.qq6
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals(VideoStream.RESOLUTION_UNKNOWN)) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.qq6
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            h75 h75Var = h75.a;
            parameters.setApplicationProtocols((String[]) g98.h(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
