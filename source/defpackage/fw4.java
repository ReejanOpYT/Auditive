package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import org.jsoup.helper.HttpConnection;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fw4 implements sd0 {
    public final sv5 i;
    public final Object m;
    public final Object[] n;
    public final hw4 o;
    public final ey0 p;
    public volatile boolean q;
    public yp5 r;
    public Throwable s;
    public boolean t;

    public fw4(sv5 sv5Var, Object obj, Object[] objArr, hw4 hw4Var, ey0 ey0Var) {
        this.i = sv5Var;
        this.m = obj;
        this.n = objArr;
        this.o = hw4Var;
        this.p = ey0Var;
    }

    public final yp5 a() {
        yz2 yz2Var;
        zz2 zz2VarC;
        sv5 sv5Var = this.i;
        ec1[] ec1VarArr = sv5Var.j;
        Object[] objArr = this.n;
        int length = objArr.length;
        if (length != ec1VarArr.length) {
            ed0.j(gn4.n(ec1VarArr.length, ")", gn4.s(length, "Argument count (", ") doesn't match expected count (")));
            return null;
        }
        pv5 pv5Var = new pv5(sv5Var.c, sv5Var.b, sv5Var.d, sv5Var.e, sv5Var.f, sv5Var.g, sv5Var.h, sv5Var.i);
        if (sv5Var.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            ec1VarArr[i].P(pv5Var, objArr[i]);
        }
        zz2 zz2Var = pv5Var.b;
        yz2 yz2Var2 = pv5Var.d;
        if (yz2Var2 != null) {
            zz2VarC = yz2Var2.c();
        } else {
            String str = pv5Var.c;
            str.getClass();
            try {
                yz2Var = new yz2();
                yz2Var.e(zz2Var, str);
            } catch (IllegalArgumentException unused) {
                yz2Var = null;
            }
            zz2 zz2VarC2 = yz2Var != null ? yz2Var.c() : null;
            if (zz2VarC2 == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(zz2Var);
                hs6.k(sb, ", Relative: ", pv5Var.c);
                return null;
            }
            zz2VarC = zz2VarC2;
        }
        mv5 ov5Var = pv5Var.k;
        if (ov5Var == null) {
            m71 m71Var = pv5Var.j;
            if (m71Var != null) {
                ov5Var = new lc2((ArrayList) m71Var.m, (ArrayList) m71Var.n);
            } else {
                q84 q84Var = pv5Var.i;
                if (q84Var != null) {
                    ArrayList arrayList2 = (ArrayList) q84Var.o;
                    if (arrayList2.isEmpty()) {
                        ed0.l("Multipart body must have at least one part.");
                        return null;
                    }
                    ov5Var = new jh4((zb0) q84Var.m, (j94) q84Var.n, ml7.w(arrayList2));
                } else if (pv5Var.h) {
                    ml7.c(0L, 0L, 0L);
                    ov5Var = new lv5(null, 0, new byte[0]);
                }
            }
        }
        j94 j94Var = pv5Var.g;
        o11 o11Var = pv5Var.f;
        if (j94Var != null) {
            if (ov5Var != null) {
                ov5Var = new ov5(ov5Var, j94Var);
            } else {
                o11Var.f(HttpConnection.CONTENT_TYPE, j94Var.a);
            }
        }
        xn0 xn0Var = pv5Var.e;
        xn0Var.m = zz2VarC;
        xn0Var.i = o11Var.j().d();
        xn0Var.C(pv5Var.a, ov5Var);
        xn0Var.L(nb3.class, new nb3(this.m, sv5Var.a, arrayList));
        return new yp5(this.o, xn0Var.m());
    }

    public final yp5 b() throws IOException {
        yp5 yp5Var = this.r;
        if (yp5Var != null) {
            return yp5Var;
        }
        Throwable th = this.s;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            yp5 yp5VarA = a();
            this.r = yp5VarA;
            return yp5VarA;
        } catch (IOException | Error | RuntimeException e) {
            ua3.r0(e);
            this.s = e;
            throw e;
        }
    }

    public final sw5 c(rw5 rw5Var) throws IOException {
        vw5 vw5Var = rw5Var.r;
        qw5 qw5VarJ = rw5Var.j();
        qw5VarJ.g = new ew4(vw5Var.h(), vw5Var.e());
        rw5 rw5VarA = qw5VarJ.a();
        int i = rw5VarA.o;
        if (i < 200 || i >= 300) {
            try {
                vw5Var.j().D(new t80());
                vw5Var.h();
                vw5Var.e();
                if (rw5VarA.h()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                sw5 sw5Var = new sw5(rw5VarA, null);
                vw5Var.close();
                return sw5Var;
            } catch (Throwable th) {
                vw5Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            vw5Var.close();
            if (rw5VarA.h()) {
                return new sw5(rw5VarA, null);
            }
            ed0.j("rawResponse must be successful response");
            return null;
        }
        dw4 dw4Var = new dw4(vw5Var);
        try {
            Object objG = this.p.g(dw4Var);
            if (rw5VarA.h()) {
                return new sw5(rw5VarA, objG);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = dw4Var.n;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.sd0
    public final void cancel() {
        yp5 yp5Var;
        this.q = true;
        synchronized (this) {
            yp5Var = this.r;
        }
        if (yp5Var != null) {
            yp5Var.cancel();
        }
    }

    @Override // defpackage.sd0
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final sd0 mo156clone() {
        return new fw4(this.i, this.m, this.n, this.o, this.p);
    }

    @Override // defpackage.sd0
    public final void j(xd0 xd0Var) {
        yp5 yp5Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.t) {
                    throw new IllegalStateException("Already executed.");
                }
                this.t = true;
                yp5Var = this.r;
                th = this.s;
                if (yp5Var == null && th == null) {
                    try {
                        yp5 yp5VarA = a();
                        this.r = yp5VarA;
                        yp5Var = yp5VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        ua3.r0(th);
                        this.s = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            xd0Var.a(this, th);
            return;
        }
        if (this.q) {
            yp5Var.cancel();
        }
        yp5Var.c(new pb4(this, xd0Var));
    }

    @Override // defpackage.sd0
    public final synchronized vn request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().m;
    }

    @Override // defpackage.sd0
    public final boolean w() {
        boolean z = true;
        if (this.q) {
            return true;
        }
        synchronized (this) {
            try {
                yp5 yp5Var = this.r;
                if (yp5Var == null || !yp5Var.x) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Object clone() {
        return new fw4(this.i, this.m, this.n, this.o, this.p);
    }
}
