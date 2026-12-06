package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 implements qq6 {
    public static final rv0 a = new rv0();

    @Override // defpackage.qq6
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.qq6
    public final boolean b() {
        boolean z = qv0.d;
        return qv0.d;
    }

    @Override // defpackage.qq6
    public final String c(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.qq6
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            h75 h75Var = h75.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) g98.h(list).toArray(new String[0]));
        }
    }
}
