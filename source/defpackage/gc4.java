package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gc4 {
    public final uk6 a;
    public final uk6 b;
    public final iu6 c;
    public final rp5 d;

    public gc4() {
        uk6 uk6VarE = m35.e(2, 4, null);
        this.a = uk6VarE;
        this.b = uk6VarE;
        iu6 iu6VarF = ua3.f(null);
        this.c = iu6VarF;
        this.d = vf1.l(iu6VarF);
    }

    public final void a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        if (wv6.f0(str) || wv6.f0(str2)) {
            return;
        }
        ic4 ic4Var = new ic4(wv6.I0(str).toString(), wv6.I0(str2).toString(), str3 != null ? wv6.I0(str3).toString() : null);
        this.c.j(null, ic4Var);
        this.a.f(ic4Var);
    }
}
