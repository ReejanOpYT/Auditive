package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class pw2 implements uz0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater o;
    public static final pw p;
    public final nw2 i;
    public jy2 m;
    public uy2 n;
    private volatile /* synthetic */ int received;

    static {
        nh7 nh7VarD;
        ll0 ll0VarA = dt5.a(Object.class);
        try {
            nh7VarD = dt5.d(Object.class);
        } catch (Throwable unused) {
            nh7VarD = null;
        }
        p = new pw("CustomResponse", new jh7(ll0VarA, nh7VarD));
        o = AtomicIntegerFieldUpdater.newUpdater(pw2.class, "received");
    }

    public pw2(nw2 nw2Var) {
        nw2Var.getClass();
        this.i = nw2Var;
        this.received = 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        if (r8 == r5) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.jh7 r7, defpackage.dy0 r8) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw2.a(jh7, dy0):java.lang.Object");
    }

    public boolean b() {
        return false;
    }

    public final jy2 c() {
        jy2 jy2Var = this.m;
        if (jy2Var != null) {
            return jy2Var;
        }
        ua3.s0("request");
        throw null;
    }

    public final uy2 d() {
        uy2 uy2Var = this.n;
        if (uy2Var != null) {
            return uy2Var;
        }
        ua3.s0("response");
        throw null;
    }

    public final qw getAttributes() {
        return c().getAttributes();
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return d().getCoroutineContext();
    }

    public final String toString() {
        return "HttpClientCall[" + c().getUrl() + ", " + d().e() + ']';
    }
}
