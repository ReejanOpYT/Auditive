package defpackage;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hw4 implements Cloneable {
    public static final List N = ml7.k(om5.HTTP_2, om5.HTTP_1_1);
    public static final List O = ml7.k(gv0.e, gv0.f);
    public final SSLSocketFactory A;
    public final X509TrustManager B;
    public final List C;
    public final List D;
    public final HostnameVerifier E;
    public final nh0 F;
    public final u14 G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final short L;
    public final p44 M;
    public final sg1 i;
    public final az5 m;
    public final List n;
    public final List o;
    public final hs6 p;
    public final boolean q;
    public final nn2 r;
    public final boolean s;
    public final boolean t;
    public final qy2 u;
    public final tc0 v;
    public final fc8 w;
    public final ProxySelector x;
    public final nn2 y;
    public final SocketFactory z;

    /* JADX WARN: Type inference failed for: r1v8, types: [int, short] */
    public hw4(gw4 gw4Var) throws NoSuchAlgorithmException, KeyStoreException {
        SSLSocketFactory sSLSocketFactoryM;
        X509TrustManager x509TrustManagerN;
        u14 u14VarB;
        this.i = gw4Var.a;
        this.m = gw4Var.b;
        this.n = ml7.w(gw4Var.c);
        this.o = ml7.w(gw4Var.d);
        this.p = gw4Var.e;
        this.q = gw4Var.f;
        this.r = gw4Var.g;
        this.s = gw4Var.h;
        this.t = gw4Var.i;
        this.u = gw4Var.j;
        this.v = gw4Var.k;
        this.w = gw4Var.l;
        ProxySelector proxySelector = gw4Var.m;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.x = proxySelector == null ? su4.a : proxySelector;
        this.y = gw4Var.n;
        this.z = gw4Var.o;
        List list = gw4Var.r;
        this.C = list;
        this.D = gw4Var.s;
        this.E = gw4Var.t;
        this.H = gw4Var.w;
        this.I = gw4Var.x;
        this.J = gw4Var.y;
        this.K = gw4Var.z;
        this.L = gw4Var.A;
        p44 p44Var = gw4Var.B;
        this.M = p44Var == null ? new p44((byte) 17) : p44Var;
        if (list != null && list.isEmpty()) {
            this.A = null;
            this.G = null;
            this.B = null;
            this.F = nh0.c;
            sSLSocketFactoryM = null;
            u14VarB = null;
            x509TrustManagerN = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.A = null;
                this.G = null;
                this.B = null;
                this.F = nh0.c;
                sSLSocketFactoryM = null;
                u14VarB = null;
                x509TrustManagerN = null;
                break;
            }
            if (((gv0) it.next()).a) {
                sSLSocketFactoryM = gw4Var.p;
                if (sSLSocketFactoryM == null) {
                    h75 h75Var = h75.a;
                    x509TrustManagerN = h75.a.n();
                    this.B = x509TrustManagerN;
                    sSLSocketFactoryM = h75.a.m(x509TrustManagerN);
                    this.A = sSLSocketFactoryM;
                    u14VarB = h75.a.b(x509TrustManagerN);
                    this.G = u14VarB;
                    nh0 nh0Var = gw4Var.u;
                    nh0Var.getClass();
                    this.F = ua3.m(nh0Var.b, u14VarB) ? nh0Var : new nh0(nh0Var.a, u14VarB);
                    break;
                }
                this.A = sSLSocketFactoryM;
                u14VarB = gw4Var.v;
                u14VarB.getClass();
                this.G = u14VarB;
                x509TrustManagerN = gw4Var.q;
                x509TrustManagerN.getClass();
                this.B = x509TrustManagerN;
                nh0 nh0Var2 = gw4Var.u;
                nh0Var2.getClass();
                this.F = ua3.m(nh0Var2.b, u14VarB) ? nh0Var2 : new nh0(nh0Var2.a, u14VarB);
                break;
            }
        }
        List list2 = this.o;
        List list3 = this.n;
        list3.getClass();
        if (list3.contains(null)) {
            cr4.g(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            cr4.g(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.C;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((gv0) it2.next()).a) {
                    if (sSLSocketFactoryM == null) {
                        ed0.l("sslSocketFactory == null");
                        throw null;
                    }
                    if (u14VarB == null) {
                        ed0.l("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManagerN != null) {
                        return;
                    }
                    ed0.l("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactoryM != null) {
            ed0.l("Check failed.");
            throw null;
        }
        if (u14VarB != null) {
            ed0.l("Check failed.");
            throw null;
        }
        if (x509TrustManagerN != null) {
            ed0.l("Check failed.");
            throw null;
        }
        if (ua3.m(this.F, nh0.c)) {
            return;
        }
        ed0.l("Check failed.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v28, types: [int, short] */
    public final gw4 a() {
        gw4 gw4Var = new gw4();
        gw4Var.a = this.i;
        gw4Var.b = this.m;
        tn0.W(this.n, gw4Var.c);
        tn0.W(this.o, gw4Var.d);
        gw4Var.e = this.p;
        gw4Var.f = this.q;
        gw4Var.g = this.r;
        gw4Var.h = this.s;
        gw4Var.i = this.t;
        gw4Var.j = this.u;
        gw4Var.k = this.v;
        gw4Var.l = this.w;
        gw4Var.m = this.x;
        gw4Var.n = this.y;
        gw4Var.o = this.z;
        gw4Var.p = this.A;
        gw4Var.q = this.B;
        gw4Var.r = this.C;
        gw4Var.s = this.D;
        gw4Var.t = this.E;
        gw4Var.u = this.F;
        gw4Var.v = this.G;
        gw4Var.w = this.H;
        gw4Var.x = this.I;
        gw4Var.y = this.J;
        gw4Var.z = this.K;
        gw4Var.A = this.L;
        gw4Var.B = this.M;
        return gw4Var;
    }

    public final Object clone() {
        return super.clone();
    }
}
