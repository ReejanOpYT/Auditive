package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 implements eb1 {
    @Override // defpackage.eb1
    public final boolean a(SSLSocket sSLSocket) {
        return qv0.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.eb1
    public final qq6 e(SSLSocket sSLSocket) {
        return new sv0();
    }
}
