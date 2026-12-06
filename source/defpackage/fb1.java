package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fb1 implements qq6 {
    public final eb1 a;
    public qq6 b;

    public fb1(eb1 eb1Var) {
        this.a = eb1Var;
    }

    @Override // defpackage.qq6
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.qq6
    public final boolean b() {
        return true;
    }

    @Override // defpackage.qq6
    public final String c(SSLSocket sSLSocket) {
        qq6 qq6VarE = e(sSLSocket);
        if (qq6VarE != null) {
            return qq6VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.qq6
    public final void d(SSLSocket sSLSocket, String str, List list) {
        qq6 qq6VarE = e(sSLSocket);
        if (qq6VarE != null) {
            qq6VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized qq6 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.e(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
